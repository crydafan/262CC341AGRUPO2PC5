package isw.clinicabackend.service;

import isw.clinicabackend.config.ClinicaConfigSingleton;
import isw.clinicabackend.dto.RecetaRequestDTO;
import isw.clinicabackend.dto.RecetaResponseDTO;
import isw.clinicabackend.dto.RegistroAtencionRequestDTO;
import isw.clinicabackend.dto.RegistroAtencionResponseDTO;
import isw.clinicabackend.model.Cita;
import isw.clinicabackend.model.DetalleReceta;
import isw.clinicabackend.model.HistoriaClinica;
import isw.clinicabackend.model.Receta;
import isw.clinicabackend.model.RegistroAtencion;
import isw.clinicabackend.repository.CitaRepository;
import isw.clinicabackend.repository.DetalleRecetaRepository;
import isw.clinicabackend.repository.HistoriaClinicaRepository;
import isw.clinicabackend.repository.RecetaRepository;
import isw.clinicabackend.repository.RegistroAtencionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class AtencionMedicaService {

    private final RegistroAtencionRepository registroAtencionRepository;
    private final CitaRepository citaRepository;
    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final RecetaRepository recetaRepository;
    private final DetalleRecetaRepository detalleRecetaRepository;

    public AtencionMedicaService(RegistroAtencionRepository registroAtencionRepository,
                                 CitaRepository citaRepository,
                                 HistoriaClinicaRepository historiaClinicaRepository,
                                 RecetaRepository recetaRepository,
                                 DetalleRecetaRepository detalleRecetaRepository) {
        this.registroAtencionRepository = registroAtencionRepository;
        this.citaRepository = citaRepository;
        this.historiaClinicaRepository = historiaClinicaRepository;
        this.recetaRepository = recetaRepository;
        this.detalleRecetaRepository = detalleRecetaRepository;
    }

    public List<RegistroAtencionResponseDTO> listarRegistros() {
        return RegistroAtencionResponseDTO.fromEntities(registroAtencionRepository.findAll());
    }

    public RegistroAtencionResponseDTO obtenerRegistro(String numero) {
        RegistroAtencion registro = registroAtencionRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Registro de atención no encontrado: " + numero));
        return RegistroAtencionResponseDTO.fromEntity(registro);
    }

    @Transactional
    public RegistroAtencionResponseDTO registrarAtencion(RegistroAtencionRequestDTO request) {
        Cita cita = citaRepository.findById(request.getNumeroCita())
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada: " + request.getNumeroCita()));
        HistoriaClinica historia = historiaClinicaRepository.findByDniPaciente(cita.getDniPaciente())
                .orElseThrow(() -> new IllegalArgumentException("Historia clínica no encontrada para DNI: " + cita.getDniPaciente()));

        cita.setEstado("ATENDIDA");
        citaRepository.save(cita);

        RegistroAtencion registro = RegistroAtencion.builder()
                .numero(ClinicaConfigSingleton.getInstance().generarNumero("A"))
                .fecha(LocalDate.now())
                .diagnostico(request.getDiagnostico())
                .tratamiento(request.getTratamiento())
                .numeroHistoria(historia.getNumero())
                .numeroCita(cita.getNumero())
                .build();
        return RegistroAtencionResponseDTO.fromEntity(registroAtencionRepository.save(registro));
    }

    @Transactional
    public RecetaResponseDTO emitirReceta(RecetaRequestDTO request) {
        if (!citaRepository.existsById(request.getNumeroCita())) {
            throw new IllegalArgumentException("Cita no encontrada: " + request.getNumeroCita());
        }
        String numeroReceta = ClinicaConfigSingleton.getInstance().generarNumero("R");
        Receta receta = recetaRepository.save(Receta.builder()
                .numero(numeroReceta)
                .fecha(LocalDate.now())
                .indicaciones(request.getIndicaciones())
                .numeroCita(request.getNumeroCita())
                .build());

        List<DetalleReceta> detalles = request.getItems().stream()
                .map(item -> detalleRecetaRepository.save(DetalleReceta.builder()
                        .numeroReceta(numeroReceta)
                        .codigoMedicamento(item.getCodigoMedicamento())
                        .cantidad(item.getCantidad())
                        .dosis(item.getDosis())
                        .build()))
                .toList();

        return RecetaResponseDTO.fromEntities(receta, detalles);
    }

    public RecetaResponseDTO obtenerRecetaPorCita(String numeroCita) {
        Receta receta = recetaRepository.findByNumeroCita(numeroCita)
                .orElseThrow(() -> new IllegalArgumentException("Receta no encontrada para cita: " + numeroCita));
        List<DetalleReceta> detalles = detalleRecetaRepository.findByNumeroReceta(receta.getNumero());
        return RecetaResponseDTO.fromEntities(receta, detalles);
    }

    @Transactional
    public RegistroAtencionResponseDTO eliminarRegistro(String numero) {
        RegistroAtencion registro = registroAtencionRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Registro de atención no encontrado: " + numero));
        RegistroAtencionResponseDTO respuesta = RegistroAtencionResponseDTO.fromEntity(registro);
        registroAtencionRepository.deleteById(numero);
        return respuesta;
    }

    @Transactional
    public RecetaResponseDTO eliminarReceta(String numero) {
        Receta receta = recetaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Receta no encontrada: " + numero));
        List<DetalleReceta> detalles = detalleRecetaRepository.findByNumeroReceta(numero);
        RecetaResponseDTO respuesta = RecetaResponseDTO.fromEntities(receta, detalles);
        detalleRecetaRepository.deleteAll(detalles);
        recetaRepository.deleteById(numero);
        return respuesta;
    }
}
