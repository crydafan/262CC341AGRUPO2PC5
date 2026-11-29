package isw.clinicabackend.dto;

import isw.clinicabackend.model.Caja;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class CajaResponseDTO {
    private Integer numero;
    private LocalDateTime fechaApertura;
    private LocalDateTime fechaCierre;
    private BigDecimal montoInicial;
    private BigDecimal montoFinal;
    private String estado;
    private String codigoCajero;

    public static CajaResponseDTO fromEntity(Caja caja) {
        return CajaResponseDTO.builder()
                .numero(caja.getNumero())
                .fechaApertura(caja.getFechaApertura())
                .fechaCierre(caja.getFechaCierre())
                .montoInicial(caja.getMontoInicial())
                .montoFinal(caja.getMontoFinal())
                .estado(caja.getEstado())
                .codigoCajero(caja.getCodigoCajero())
                .build();
    }

    public static List<CajaResponseDTO> fromEntities(List<Caja> cajas) {
        return cajas.stream().map(CajaResponseDTO::fromEntity).toList();
    }
}
