package isw.clinicabackend.dto;

import lombok.Data;

@Data
public class EntregaMedicamentoRequestDTO {
    private String numeroReceta;
    private String codigoTecnico;
}
