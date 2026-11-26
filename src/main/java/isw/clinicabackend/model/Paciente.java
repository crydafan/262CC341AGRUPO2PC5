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
@Table(name = "paciente")
public class Paciente {
    @Id
    @Column(name = "dni", length = 8, nullable = false)
    private String dni;

    @Column(name = "apellidos", length = 60, nullable = false)
    private String apellidos;

    @Column(name = "nombres", length = 60, nullable = false)
    private String nombres;

    @Column(name = "fecha_nac")
    private LocalDate fechaNac;

    @Column(name = "sexo", length = 1)
    private String sexo;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "direccion", length = 120)
    private String direccion;
}
