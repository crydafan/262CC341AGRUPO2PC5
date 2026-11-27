package isw.clinicabackend.strategy;

import java.math.BigDecimal;

public interface CalculoCostoStrategy {
    boolean soporta(String tipoTarifa);

    BigDecimal calcularCosto(BigDecimal costoBase);
}
