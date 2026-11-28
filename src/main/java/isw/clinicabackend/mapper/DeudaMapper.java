package isw.clinicabackend.mapper;

import isw.clinicabackend.dto.DeudaResponseDTO;
import isw.clinicabackend.model.DeudaPorPagar;
import org.springframework.stereotype.Component;

/**
 * Mapper dedicado para transformar DeudaPorPagar a DeudaResponseDTO.
 */
@Component
public class DeudaMapper {

    public DeudaResponseDTO toResponseDTO(DeudaPorPagar deuda) {
        return DeudaResponseDTO.builder()
                .numero(deuda.getNumero())
                .concepto(deuda.getConcepto())
                .monto(deuda.getMonto())
                .fechaGeneracion(deuda.getFechaGeneracion())
                .estado(deuda.getEstado())
                .dniPaciente(deuda.getDniPaciente())
                .build();
    }
}
