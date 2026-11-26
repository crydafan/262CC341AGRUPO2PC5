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
@Table(name = "serie")
public class Serie {
    @Id
    @Column(name = "codigo", length = 4, nullable = false)
    private String codigo;

    @Column(name = "descripcion", length = 60, nullable = false)
    private String descripcion;

    @Column(name = "tipo_comprobante", length = 10, nullable = false)
    private String tipoComprobante;

    @Column(name = "numero_actual", nullable = false)
    private Integer numeroActual;

    @Column(name = "estado", length = 10, nullable = false)
    private String estado;
}
