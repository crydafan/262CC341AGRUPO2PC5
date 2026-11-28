package isw.clinicabackend.dto;

import lombok.Data;

@Data
public class SerieRequestDTO {
    private String codigo;
    private String descripcion;
    private String tipoComprobante; // BOLETA, FACTURA
}
