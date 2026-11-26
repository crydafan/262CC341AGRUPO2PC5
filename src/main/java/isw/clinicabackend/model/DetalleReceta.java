package isw.clinicabackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "detalle_receta")
public class DetalleReceta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "numero_receta", length = 12, nullable = false)
    private String numeroReceta;

    @Column(name = "codigo_medicamento", length = 6, nullable = false)
    private String codigoMedicamento;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "dosis", length = 60)
    private String dosis;
}
