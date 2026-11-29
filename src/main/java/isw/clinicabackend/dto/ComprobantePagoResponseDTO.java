package isw.clinicabackend.dto;

import isw.clinicabackend.model.ComprobantePago;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ComprobantePagoResponseDTO {
    private Integer id;
    private Integer numero;
    private String codigoSerie;
    private LocalDateTime fecha;
    private BigDecimal monto;
    private String tipo;
    private String estado;
    private String motivoAnulacion;
    private String numeroDeuda;
    private String codigoCajero;

    public static ComprobantePagoResponseDTO fromEntity(ComprobantePago comp) {
        return ComprobantePagoResponseDTO.builder()
                .id(comp.getId())
                .numero(comp.getNumero())
                .codigoSerie(comp.getCodigoSerie())
                .fecha(comp.getFecha())
                .monto(comp.getMonto())
                .tipo(comp.getTipo())
                .estado(comp.getEstado())
                .motivoAnulacion(comp.getMotivoAnulacion())
                .numeroDeuda(comp.getNumeroDeuda())
                .codigoCajero(comp.getCodigoCajero())
                .build();
    }
}
