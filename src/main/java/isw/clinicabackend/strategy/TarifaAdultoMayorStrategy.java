package isw.clinicabackend.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class TarifaAdultoMayorStrategy implements CalculoCostoStrategy {

    private static final BigDecimal FACTOR_DESCUENTO = new BigDecimal("0.80");

    @Override
    public boolean soporta(String tipoTarifa) {
        return "ADULTO_MAYOR".equalsIgnoreCase(tipoTarifa);
    }

    @Override
    public BigDecimal calcularCosto(BigDecimal costoBase) {
        return costoBase.multiply(FACTOR_DESCUENTO).setScale(2, RoundingMode.HALF_UP);
    }
}
