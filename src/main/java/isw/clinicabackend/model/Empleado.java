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
@Table(name = "empleado")
public class Empleado {
    @Id
    @Column(name = "codigo", length = 6, nullable = false)
    private String codigo;

    @Column(name = "apellidos", length = 60, nullable = false)
    private String apellidos;

    @Column(name = "nombres", length = 60, nullable = false)
    private String nombres;

    @Column(name = "tipo", length = 20, nullable = false)
    private String tipo;

    @Column(name = "estado", length = 10, nullable = false)
    private String estado;
}
