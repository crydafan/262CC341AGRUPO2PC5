package isw.clinicabackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "registro_atencion")
public class RegistroAtencion {
    @Id
    @Column(name = "numero", length = 12, nullable = false)
    private String numero;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "diagnostico", length = 200)
    private String diagnostico;

    @Column(name = "tratamiento", length = 200)
    private String tratamiento;

    @Column(name = "numero_historia", nullable = false)
    private Integer numeroHistoria;

    @Column(name = "numero_cita", length = 12, nullable = false, unique = true)
    private String numeroCita;
}
