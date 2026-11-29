package isw.clinicabackend.dto;

import isw.clinicabackend.model.Cajero;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CajeroResponseDTO {
    private String codigo;
    private String usuario;

    public static CajeroResponseDTO fromEntity(Cajero cajero) {
        return CajeroResponseDTO.builder()
                .codigo(cajero.getCodigo())
                .usuario(cajero.getUsuario())
                .build();
    }

    public static List<CajeroResponseDTO> fromEntities(List<Cajero> cajeros) {
        return cajeros.stream().map(CajeroResponseDTO::fromEntity).toList();
    }
}
