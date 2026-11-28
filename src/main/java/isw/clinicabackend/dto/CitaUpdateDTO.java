package isw.clinicabackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO de entrada para actualizar estado o fecha de una Cita.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CitaUpdateDTO {
    private String estado;
    private LocalDateTime fechaHora;
}
