package isw.clinicabackend.dto;

import lombok.Data;

@Data
public class OrdenAtencionRequestDTO {
    private String dniPaciente;
    private String codigoMedico;
    private String codigoEnfermera;
    private String motivo;
}
