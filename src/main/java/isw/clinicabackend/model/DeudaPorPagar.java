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
import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "deuda_por_pagar")
public class DeudaPorPagar {
    @Id
    @Column(name = "numero", length = 12, nullable = false)
    private String numero;

    @Column(name = "concepto", length = 12, nullable = false)
    private String concepto;

    @Column(name = "monto", precision = 10, scale = 2, nullable = false)
    private BigDecimal monto;

    @Column(name = "fecha_generacion", nullable = false)
    private LocalDateTime fechaGeneracion;

    @Column(name = "estado", length = 10, nullable = false)
    private String estado;

    @Column(name = "dni_paciente", length = 8, nullable = false)
    private String dniPaciente;
}
