package isw.clinicabackend.service;

import isw.clinicabackend.config.ClinicaConfigSingleton;
import isw.clinicabackend.dto.CitaRequestDTO;
import isw.clinicabackend.dto.CitaResponseDTO;
import isw.clinicabackend.dto.CitaUpdateDTO;
import isw.clinicabackend.mapper.CitaMapper;
import isw.clinicabackend.model.Cita;
import isw.clinicabackend.model.DeudaPorPagar;
import isw.clinicabackend.model.Especialidad;
import isw.clinicabackend.model.HistoriaClinica;
import isw.clinicabackend.observer.CitaObserver;
import isw.clinicabackend.repository.CitaRepository;
import isw.clinicabackend.repository.DeudaRepository;
import isw.clinicabackend.repository.EspecialidadRepository;
import isw.clinicabackend.repository.HistoriaClinicaRepository;
import isw.clinicabackend.repository.MedicoRepository;
import isw.clinicabackend.repository.PacienteRepository;
import isw.clinicabackend.strategy.CalculoCostoStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
public class CitaServiceImpl implements CitaConsultaService, CitaGestionService {

    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final MedicoRepository medicoRepository;
    private final EspecialidadRepository especialidadRepository;
    private final DeudaRepository deudaRepository;
    private final CitaMapper citaMapper;
    private final List<CalculoCostoStrategy> estrategiasCosto;
    private final List<CitaObserver> observadores;

    public CitaServiceImpl(CitaRepository citaRepository,
                           PacienteRepository pacienteRepository,
                           HistoriaClinicaRepository historiaClinicaRepository,
                           MedicoRepository medicoRepository,
                           EspecialidadRepository especialidadRepository,
                           DeudaRepository deudaRepository,
                           CitaMapper citaMapper,
                           List<CalculoCostoStrategy> estrategiasCosto,
                           List<CitaObserver> observadores) {
        this.citaRepository = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.historiaClinicaRepository = historiaClinicaRepository;
        this.medicoRepository = medicoRepository;
        this.especialidadRepository = especialidadRepository;
        this.deudaRepository = deudaRepository;
        this.citaMapper = citaMapper;
        this.estrategiasCosto = estrategiasCosto;
        this.observadores = observadores;
    }

    @Override
    public List<CitaResponseDTO> listarCitas() {
        return citaRepository.findAll().stream()
                .map(c -> citaMapper.toResponseDTO(c, null))
                .toList();
    }

    @Override
    public CitaResponseDTO obtenerCita(String numero) {
        Cita cita = citaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada: " + numero));
        return citaMapper.toResponseDTO(cita, null);
    }

    @Override
    public List<CitaResponseDTO> listarCitasPorPaciente(String dniPaciente) {
        return citaRepository.findByDniPaciente(dniPaciente).stream()
                .map(c -> citaMapper.toResponseDTO(c, null))
                .toList();
    }

    @Override
    @Transactional
    public CitaResponseDTO registrarCita(CitaRequestDTO request) {
        if (!pacienteRepository.existsById(request.getDniPaciente())) {
            throw new IllegalArgumentException("Paciente no registrado con DNI: " + request.getDniPaciente());
        }
        if (!medicoRepository.existsById(request.getCodigoMedico())) {
            throw new IllegalArgumentException("Médico no encontrado: " + request.getCodigoMedico());
        }
        Especialidad especialidad = especialidadRepository.findById(request.getCodigoEspecialidad())
                .orElseThrow(() -> new IllegalArgumentException("Especialidad no encontrada: " + request.getCodigoEspecialidad()));

        historiaClinicaRepository.findByDniPaciente(request.getDniPaciente())
                .orElseGet(() -> historiaClinicaRepository.save(
                        HistoriaClinica.builder()
                                .dniPaciente(request.getDniPaciente())
                                .fechaApertura(LocalDate.now())
                                .observaciones("Apertura automática al registrar cita")
                                .build()
                ));

        CalculoCostoStrategy estrategia = estrategiasCosto.stream()
                .filter(s -> s.soporta(request.getTipoTarifa()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de tarifa no soportado: " + request.getTipoTarifa()));
        BigDecimal montoCalculado = estrategia.calcularCosto(especialidad.getCosto());

        String numeroCita = ClinicaConfigSingleton.getInstance().generarNumero("C");
        Cita cita = Cita.builder()
                .numero(numeroCita)
                .fechaHora(request.getFechaHora())
                .estado("PROGRAMADA")
                .dniPaciente(request.getDniPaciente())
                .codigoMedico(request.getCodigoMedico())
                .codigoEspecialidad(request.getCodigoEspecialidad())
                .build();
        Cita guardada = citaRepository.save(cita);

        for (CitaObserver observer : observadores) {
            observer.onCitaRegistrada(guardada, montoCalculado);
        }

        DeudaPorPagar deudaGenerada = deudaRepository.findByDniPacienteAndEstado(guardada.getDniPaciente(), "PENDIENTE")
                .stream()
                .max(Comparator.comparing(DeudaPorPagar::getFechaGeneracion))
                .orElse(null);

        return citaMapper.toResponseDTO(guardada, deudaGenerada);
    }

    @Override
    @Transactional
    public CitaResponseDTO actualizarCita(String numero, CitaUpdateDTO update) {
        Cita cita = citaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada: " + numero));
        if (update.getEstado() != null && !update.getEstado().isBlank()) {
            cita.setEstado(update.getEstado().toUpperCase());
        }
        if (update.getFechaHora() != null) {
            cita.setFechaHora(update.getFechaHora());
        }
        Cita actualizada = citaRepository.save(cita);
        return citaMapper.toResponseDTO(actualizada, null);
    }

    @Override
    @Transactional
    public CitaResponseDTO eliminarCita(String numero) {
        Cita cita = citaRepository.findById(numero)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada: " + numero));
        CitaResponseDTO respuesta = citaMapper.toResponseDTO(cita, null);
        citaRepository.deleteById(numero);
        return respuesta;
    }
}
