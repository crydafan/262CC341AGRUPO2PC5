package isw.clinicabackend.service;

import isw.clinicabackend.config.ClinicaConfigSingleton;
import isw.clinicabackend.dto.DeudaResponseDTO;
import isw.clinicabackend.dto.OrdenAtencionRequestDTO;
import isw.clinicabackend.dto.OrdenAtencionResponseDTO;
import isw.clinicabackend.mapper.DeudaMapper;
import isw.clinicabackend.model.DeudaPorPagar;
import isw.clinicabackend.model.HistoriaClinica;
import isw.clinicabackend.model.OrdenAtencion;
import isw.clinicabackend.repository.DeudaRepository;
import isw.clinicabackend.repository.HistoriaClinicaRepository;
import isw.clinicabackend.repository.OrdenAtencionRepository;
import isw.clinicabackend.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmergenciaService {

    private final OrdenAtencionRepository ordenAtencionRepository;
    private final PacienteRepository pacienteRepository;
    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final DeudaRepository deudaRepository;
    private final DeudaMapper deudaMapper;

    public EmergenciaService(OrdenAtencionRepository ordenAtencionRepository,
                             PacienteRepository pacienteRepository,
                             HistoriaClinicaRepository historiaClinicaRepository,
                             DeudaRepository deudaRepository,
                             DeudaMapper deudaMapper) {
        this.ordenAtencionRepository = ordenAtencionRepository;
        this.pacienteRepository = pacienteRepository;
        this.historiaClinicaRepository = historiaClinicaRepository;
        this.deudaRepository = deudaRepository;
        this.deudaMapper = deudaMapper;
    }

    public List<OrdenAtencionResponseDTO> listarOrdenes() {
        return OrdenAtencionResponseDTO.fromEntities(ordenAtencionRepository.findAll());
    }

    public OrdenAtencionResponseDTO obtenerOrden(String numero) {
        OrdenAtencion orden = ordenAtencionRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Orden de atención no encontrada: " + numero));
        return OrdenAtencionResponseDTO.fromEntity(orden);
    }

    public List<OrdenAtencionResponseDTO> listarPorPaciente(String dni) {
        return OrdenAtencionResponseDTO.fromEntities(ordenAtencionRepository.findByDniPaciente(dni));
    }

    @Transactional
    public OrdenAtencionResponseDTO registrarOrden(OrdenAtencionRequestDTO request) {
        if (!pacienteRepository.existsById(request.getDniPaciente())) {
            throw new IllegalArgumentException("Paciente no registrado: " + request.getDniPaciente());
        }
        historiaClinicaRepository.findByDniPaciente(request.getDniPaciente())
                .orElseGet(() -> historiaClinicaRepository.save(
                        HistoriaClinica.builder()
                                .dniPaciente(request.getDniPaciente())
                                .fechaApertura(LocalDate.now())
                                .observaciones("Apertura automática por emergencia")
                                .build()
                ));

        OrdenAtencion orden = OrdenAtencion.builder()
                .numero(ClinicaConfigSingleton.getInstance().generarNumero("O"))
                .fechaHora(LocalDateTime.now())
                .motivo(request.getMotivo())
                .estado("REGISTRADA")
                .dniPaciente(request.getDniPaciente())
                .codigoMedico(request.getCodigoMedico())
                .codigoEnfermera(request.getCodigoEnfermera())
                .build();
        return OrdenAtencionResponseDTO.fromEntity(ordenAtencionRepository.save(orden));
    }

    @Transactional
    public OrdenAtencionResponseDTO actualizarEstadoOrden(String numero, String estado) {
        OrdenAtencion orden = ordenAtencionRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Orden de atención no encontrada: " + numero));
        orden.setEstado(estado.toUpperCase());
        return OrdenAtencionResponseDTO.fromEntity(ordenAtencionRepository.save(orden));
    }

    @Transactional
    public DeudaResponseDTO generarDeudaEmergencia(String numeroOrden, BigDecimal monto) {
        OrdenAtencion orden = ordenAtencionRepository.findById(numeroOrden)
                .orElseThrow(() -> new IllegalArgumentException("Orden de atención no encontrada: " + numeroOrden));
        DeudaPorPagar deuda = DeudaPorPagar.builder()
                .numero(ClinicaConfigSingleton.getInstance().generarNumero("D"))
                .concepto("EMERGENCIA")
                .monto(monto)
                .fechaGeneracion(LocalDateTime.now())
                .estado("PENDIENTE")
                .dniPaciente(orden.getDniPaciente())
                .build();
        return deudaMapper.toResponseDTO(deudaRepository.save(deuda));
    }

    @Transactional
    public OrdenAtencionResponseDTO eliminarOrden(String numero) {
        OrdenAtencion orden = ordenAtencionRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Orden de atención no encontrada: " + numero));
        OrdenAtencionResponseDTO respuesta = OrdenAtencionResponseDTO.fromEntity(orden);
        ordenAtencionRepository.deleteById(numero);
        return respuesta;
    }
}
