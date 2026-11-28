package isw.clinicabackend.service;

import isw.clinicabackend.dto.DeudaResponseDTO;

import java.util.List;

public interface DeudaService {

    List<DeudaResponseDTO> listarDeudas();

    DeudaResponseDTO obtenerDeuda(String numero);

    List<DeudaResponseDTO> listarDeudasPorPaciente(String dniPaciente);

    DeudaResponseDTO actualizarEstadoDeuda(String numero, String nuevoEstado);

    DeudaResponseDTO eliminarDeuda(String numero);
}
