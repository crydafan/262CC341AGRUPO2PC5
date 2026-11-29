package isw.clinicabackend.service;

import isw.clinicabackend.dto.CitaRequestDTO;
import isw.clinicabackend.dto.CitaResponseDTO;
import isw.clinicabackend.dto.CitaUpdateDTO;
import isw.clinicabackend.mapper.CitaMapper;
import isw.clinicabackend.model.Cita;
import isw.clinicabackend.observer.CitaObserver;
import isw.clinicabackend.repository.CitaRepository;
import isw.clinicabackend.repository.DeudaRepository;
import isw.clinicabackend.repository.EspecialidadRepository;
import isw.clinicabackend.repository.HistoriaClinicaRepository;
import isw.clinicabackend.repository.MedicoRepository;
import isw.clinicabackend.repository.PacienteRepository;
import isw.clinicabackend.strategy.CalculoCostoStrategy;
import org.springframework.stereotype.Service;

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
        return citaRepository.findAll().stream().map(c -> citaMapper.toResponseDTO(c, null)).toList();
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
                .map(c -> citaMapper.toResponseDTO(c, null)).toList();
    }

    @Override
    public CitaResponseDTO registrarCita(CitaRequestDTO request) {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public CitaResponseDTO actualizarCita(String numero, CitaUpdateDTO update) {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public CitaResponseDTO eliminarCita(String numero) {
        throw new UnsupportedOperationException("Pendiente");
    }
}
