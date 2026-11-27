package isw.clinicabackend.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Estrategia estándar: cobra el 100% del costo de la especialidad.
 */
@Component
public class TarifaEstandarStrategy implements CalculoCostoStrategy {

    @Override
    public boolean soporta(String tipoTarifa) {
        return tipoTarifa == null || tipoTarifa.isBlank() || "ESTANDAR".equalsIgnoreCase(tipoTarifa);
    }

    @Override
    public BigDecimal calcularCosto(BigDecimal costoBase) {
        return costoBase.setScale(2, RoundingMode.HALF_UP);
    }
}
