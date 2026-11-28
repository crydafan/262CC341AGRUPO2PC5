package isw.clinicabackend.service;

import isw.clinicabackend.dto.CitaRequestDTO;
import isw.clinicabackend.dto.CitaResponseDTO;
import isw.clinicabackend.dto.CitaUpdateDTO;

public interface CitaGestionService {
    CitaResponseDTO registrarCita(CitaRequestDTO request);

    CitaResponseDTO actualizarCita(String numero, CitaUpdateDTO update);

    CitaResponseDTO eliminarCita(String numero);
}
