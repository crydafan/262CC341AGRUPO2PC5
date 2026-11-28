package isw.clinicabackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida de Cita con la deuda generada asociada.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CitaResponseDTO {
    private String numero;
    private LocalDateTime fechaHora;
    private String estado;
    private String dniPaciente;
    private String codigoMedico;
    private String codigoEspecialidad;
    private String numeroDeuda;
    private BigDecimal montoDeuda;
    private String sucursal;
}
