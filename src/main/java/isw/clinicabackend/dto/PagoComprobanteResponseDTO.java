package isw.clinicabackend.dto;

import isw.clinicabackend.model.Pago;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PagoComprobanteResponseDTO {
    private PagoItem pago;
    private ComprobantePagoResponseDTO comprobante;
    private DeudaResponseDTO deuda;

    @Data
    @Builder
    public static class PagoItem {
        private String numero;
        private LocalDateTime fecha;
        private BigDecimal monto;
        private String medioPago;
        private String numeroDeuda;
    }

    public static PagoItem fromPago(Pago pago) {
        return PagoItem.builder()
                .numero(pago.getNumero())
                .fecha(pago.getFecha())
                .monto(pago.getMonto())
                .medioPago(pago.getMedioPago())
                .numeroDeuda(pago.getNumeroDeuda())
                .build();
    }
}
