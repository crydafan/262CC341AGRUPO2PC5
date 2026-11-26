package isw.clinicabackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cita")
public class Cita {
    @Id
    @Column(name = "numero", length = 12, nullable = false)
    private String numero;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column(name = "estado", length = 15, nullable = false)
    private String estado;

    @Column(name = "dni_paciente", length = 8, nullable = false)
    private String dniPaciente;

    @Column(name = "codigo_medico", length = 6, nullable = false)
    private String codigoMedico;

    @Column(name = "codigo_especialidad", length = 4, nullable = false)
    private String codigoEspecialidad;
}
