package isw.clinicabackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida de DeudaPorPagar.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeudaResponseDTO {
    private String numero;
    private String concepto;
    private BigDecimal monto;
    private LocalDateTime fechaGeneracion;
    private String estado;
    private String dniPaciente;
}
