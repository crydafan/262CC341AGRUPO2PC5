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
@Table(name = "orden_entrega_medicamento")
public class OrdenEntregaMedicamento {
    @Id
    @Column(name = "numero", length = 12, nullable = false)
    private String numero;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "numero_receta", length = 12, nullable = false, unique = true)
    private String numeroReceta;

    @Column(name = "codigo_tecnico", length = 6, nullable = false)
    private String codigoTecnico;
}
