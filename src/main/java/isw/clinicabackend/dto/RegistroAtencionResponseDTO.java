package isw.clinicabackend.dto;

import isw.clinicabackend.model.RegistroAtencion;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class RegistroAtencionResponseDTO {
    private String numero;
    private LocalDate fecha;
    private String diagnostico;
    private String tratamiento;
    private Integer numeroHistoria;
    private String numeroCita;

    public static RegistroAtencionResponseDTO fromEntity(RegistroAtencion registro) {
        return RegistroAtencionResponseDTO.builder()
                .numero(registro.getNumero())
                .fecha(registro.getFecha())
                .diagnostico(registro.getDiagnostico())
                .tratamiento(registro.getTratamiento())
                .numeroHistoria(registro.getNumeroHistoria())
                .numeroCita(registro.getNumeroCita())
                .build();
    }

    public static List<RegistroAtencionResponseDTO> fromEntities(List<RegistroAtencion> registros) {
        return registros.stream().map(RegistroAtencionResponseDTO::fromEntity).toList();
    }
}
