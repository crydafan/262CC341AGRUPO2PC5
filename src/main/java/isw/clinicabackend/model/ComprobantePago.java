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

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "comprobante_pago")
public class ComprobantePago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "numero", nullable = false)
    private Integer numero;

    @Column(name = "codigo_serie", length = 4, nullable = false)
    private String codigoSerie;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "monto", precision = 10, scale = 2, nullable = false)
    private BigDecimal monto;

    @Column(name = "tipo", length = 10, nullable = false)
    private String tipo;

    @Column(name = "estado", length = 10, nullable = false)
    private String estado;

    @Column(name = "motivo_anulacion", length = 120)
    private String motivoAnulacion;

    @Column(name = "numero_deuda", length = 12, nullable = false)
    private String numeroDeuda;

    @Column(name = "codigo_cajero", length = 6, nullable = false)
    private String codigoCajero;
}
