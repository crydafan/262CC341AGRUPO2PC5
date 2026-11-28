package isw.clinicabackend.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AperturaCajaRequestDTO {
    private String codigoCajero;
    private BigDecimal montoInicial;
}
