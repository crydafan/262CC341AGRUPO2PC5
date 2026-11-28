package isw.clinicabackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CitaRequestDTO {
    private String dniPaciente;
    private String codigoMedico;
    private String codigoEspecialidad;
    private LocalDateTime fechaHora;
    private String tipoTarifa;
}
