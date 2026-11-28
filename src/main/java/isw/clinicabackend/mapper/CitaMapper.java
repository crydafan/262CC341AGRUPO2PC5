package isw.clinicabackend.mapper;

import isw.clinicabackend.config.ClinicaConfigSingleton;
import isw.clinicabackend.dto.CitaResponseDTO;
import isw.clinicabackend.model.Cita;
import isw.clinicabackend.model.DeudaPorPagar;
import org.springframework.stereotype.Component;

/**
 * Mapper dedicado para transformar Cita a CitaResponseDTO.
 */
@Component
public class CitaMapper {

    public CitaResponseDTO toResponseDTO(Cita cita, DeudaPorPagar deuda) {
        ClinicaConfigSingleton config = ClinicaConfigSingleton.getInstance();
        return CitaResponseDTO.builder()
                .numero(cita.getNumero())
                .fechaHora(cita.getFechaHora())
                .estado(cita.getEstado())
                .dniPaciente(cita.getDniPaciente())
                .codigoMedico(cita.getCodigoMedico())
                .codigoEspecialidad(cita.getCodigoEspecialidad())
                .numeroDeuda(deuda != null ? deuda.getNumero() : null)
                .montoDeuda(deuda != null ? deuda.getMonto() : null)
                .sucursal(config.getSucursal())
                .build();
    }
}
