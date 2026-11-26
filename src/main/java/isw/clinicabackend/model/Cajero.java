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
@Table(name = "cajero")
public class Cajero {
    @Id
    @Column(name = "codigo", length = 6, nullable = false)
    private String codigo;

    @Column(name = "usuario", length = 20, nullable = false, unique = true)
    private String usuario;
}
