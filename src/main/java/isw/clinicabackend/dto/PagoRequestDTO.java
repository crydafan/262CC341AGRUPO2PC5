package isw.clinicabackend.dto;

import lombok.Data;

@Data
public class PagoRequestDTO {
    private String numeroDeuda;
    private String medioPago; // EFECTIVO, TARJETA, BILLETERA
    private String codigoSerie; // B001, F001
    private String codigoCajero;
}
