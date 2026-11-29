package isw.clinicabackend.dto;

import isw.clinicabackend.model.OrdenEntregaMedicamento;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrdenEntregaResponseDTO {
    private String numero;
    private LocalDateTime fecha;
    private String numeroReceta;
    private String codigoTecnico;
    private DeudaResponseDTO deudaGenerada;

    public static OrdenEntregaResponseDTO fromEntity(OrdenEntregaMedicamento orden, DeudaResponseDTO deuda) {
        return OrdenEntregaResponseDTO.builder()
                .numero(orden.getNumero())
                .fecha(orden.getFecha())
                .numeroReceta(orden.getNumeroReceta())
                .codigoTecnico(orden.getCodigoTecnico())
                .deudaGenerada(deuda)
                .build();
    }

    public static List<OrdenEntregaResponseDTO> fromEntities(List<OrdenEntregaMedicamento> ordenes) {
        return ordenes.stream().map(o -> fromEntity(o, null)).toList();
    }
}
