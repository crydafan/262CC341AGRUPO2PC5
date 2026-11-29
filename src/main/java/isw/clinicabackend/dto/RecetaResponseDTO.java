package isw.clinicabackend.dto;

import isw.clinicabackend.model.DetalleReceta;
import isw.clinicabackend.model.Receta;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class RecetaResponseDTO {
    private String numero;
    private LocalDate fecha;
    private String indicaciones;
    private String numeroCita;
    private List<DetalleItem> detalles;

    @Data
    @Builder
    public static class DetalleItem {
        private Integer id;
        private String codigoMedicamento;
        private Integer cantidad;
        private String dosis;
    }

    public static RecetaResponseDTO fromEntities(Receta receta, List<DetalleReceta> detalles) {
        List<DetalleItem> items = detalles.stream()
                .map(d -> DetalleItem.builder()
                        .id(d.getId())
                        .codigoMedicamento(d.getCodigoMedicamento())
                        .cantidad(d.getCantidad())
                        .dosis(d.getDosis())
                        .build())
                .toList();
        return RecetaResponseDTO.builder()
                .numero(receta.getNumero())
                .fecha(receta.getFecha())
                .indicaciones(receta.getIndicaciones())
                .numeroCita(receta.getNumeroCita())
                .detalles(items)
                .build();
    }
}
