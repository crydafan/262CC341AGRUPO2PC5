package isw.clinicabackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "especialidad")
public class Especialidad {
    @Id
    @Column(name = "codigo", length = 4, nullable = false)
    private String codigo;

    @Column(name = "nombre", length = 60, nullable = false)
    private String nombre;

    @Column(name = "costo", precision = 10, scale = 2, nullable = false)
    private BigDecimal costo;
}
