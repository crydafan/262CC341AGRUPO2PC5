package isw.clinicabackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class RecetaRequestDTO {
    private String numeroCita;
    private String indicaciones;
    private List<ItemRecetaDTO> items;

    @Data
    public static class ItemRecetaDTO {
        private String codigoMedicamento;
        private Integer cantidad;
        private String dosis;
    }
}
