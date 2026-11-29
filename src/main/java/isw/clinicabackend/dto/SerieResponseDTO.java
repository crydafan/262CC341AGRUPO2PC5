package isw.clinicabackend.dto;

import isw.clinicabackend.model.Serie;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SerieResponseDTO {
    private String codigo;
    private String descripcion;
    private String tipoComprobante;
    private Integer numeroActual;
    private String estado;

    public static SerieResponseDTO fromEntity(Serie serie) {
        return SerieResponseDTO.builder()
                .codigo(serie.getCodigo())
                .descripcion(serie.getDescripcion())
                .tipoComprobante(serie.getTipoComprobante())
                .numeroActual(serie.getNumeroActual())
                .estado(serie.getEstado())
                .build();
    }

    public static List<SerieResponseDTO> fromEntities(List<Serie> series) {
        return series.stream().map(SerieResponseDTO::fromEntity).toList();
    }
}
