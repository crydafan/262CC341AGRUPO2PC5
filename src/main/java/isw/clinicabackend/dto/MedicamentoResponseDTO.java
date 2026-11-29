package isw.clinicabackend.dto;

import isw.clinicabackend.model.Medicamento;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class MedicamentoResponseDTO {
    private String codigo;
    private String nombre;
    private BigDecimal precio;
    private Integer stock;

    public static MedicamentoResponseDTO fromEntity(Medicamento med) {
        return MedicamentoResponseDTO.builder()
                .codigo(med.getCodigo())
                .nombre(med.getNombre())
                .precio(med.getPrecio())
                .stock(med.getStock())
                .build();
    }

    public static List<MedicamentoResponseDTO> fromEntities(List<Medicamento> meds) {
        return meds.stream().map(MedicamentoResponseDTO::fromEntity).toList();
    }
}
