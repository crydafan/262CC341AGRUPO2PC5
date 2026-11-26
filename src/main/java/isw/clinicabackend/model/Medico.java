package isw.clinicabackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "medico")
public class Medico {
    @Id
    @Column(name = "codigo", length = 6, nullable = false)
    private String codigo;

    @Column(name = "cmp", length = 10, nullable = false, unique = true)
    private String cmp;

    @Column(name = "codigo_especialidad", length = 4, nullable = false)
    private String codigoEspecialidad;
}
