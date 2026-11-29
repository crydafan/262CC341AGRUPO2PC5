package isw.clinicabackend.dto;

import isw.clinicabackend.model.Caja;
import isw.clinicabackend.model.MovimientoCaja;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class CuadreCajaResponseDTO {
    private CajaResponseDTO caja;
    private List<MovimientoItem> movimientos;

    @Data
    @Builder
    public static class MovimientoItem {
        private Integer numero;
        private String tipo;
        private BigDecimal monto;
        private LocalDateTime fecha;
        private Integer idComprobante;
    }

    public static CuadreCajaResponseDTO fromEntities(Caja caja, List<MovimientoCaja> movimientos) {
        List<MovimientoItem> items = movimientos.stream()
                .map(m -> MovimientoItem.builder()
                        .numero(m.getNumero())
                        .tipo(m.getTipo())
                        .monto(m.getMonto())
                        .fecha(m.getFecha())
                        .idComprobante(m.getIdComprobante())
                        .build())
                .toList();
        return CuadreCajaResponseDTO.builder()
                .caja(CajaResponseDTO.fromEntity(caja))
                .movimientos(items)
                .build();
    }
}
