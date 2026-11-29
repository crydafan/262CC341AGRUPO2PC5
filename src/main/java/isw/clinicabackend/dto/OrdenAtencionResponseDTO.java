package isw.clinicabackend.dto;

import isw.clinicabackend.model.OrdenAtencion;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrdenAtencionResponseDTO {
    private String numero;
    private LocalDateTime fechaHora;
    private String motivo;
    private String estado;
    private String dniPaciente;
    private String codigoMedico;
    private String codigoEnfermera;

    public static OrdenAtencionResponseDTO fromEntity(OrdenAtencion orden) {
        return OrdenAtencionResponseDTO.builder()
                .numero(orden.getNumero())
                .fechaHora(orden.getFechaHora())
                .motivo(orden.getMotivo())
                .estado(orden.getEstado())
                .dniPaciente(orden.getDniPaciente())
                .codigoMedico(orden.getCodigoMedico())
                .codigoEnfermera(orden.getCodigoEnfermera())
                .build();
    }

    public static List<OrdenAtencionResponseDTO> fromEntities(List<OrdenAtencion> ordenes) {
        return ordenes.stream().map(OrdenAtencionResponseDTO::fromEntity).toList();
    }
}
