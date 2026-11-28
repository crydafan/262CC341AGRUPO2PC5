package isw.clinicabackend.dto;

import lombok.Data;

@Data
public class RegistroAtencionRequestDTO {
    private String numeroCita;
    private String diagnostico;
    private String tratamiento;
}
