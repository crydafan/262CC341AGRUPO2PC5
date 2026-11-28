package isw.clinicabackend.service;

import isw.clinicabackend.dto.CitaResponseDTO;

import java.util.List;

public interface CitaConsultaService {
    List<CitaResponseDTO> listarCitas();

    CitaResponseDTO obtenerCita(String numero);

    List<CitaResponseDTO> listarCitasPorPaciente(String dniPaciente);
}
