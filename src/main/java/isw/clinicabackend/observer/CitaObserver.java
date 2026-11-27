package isw.clinicabackend.observer;

import isw.clinicabackend.model.Cita;

import java.math.BigDecimal;

public interface CitaObserver {
    void onCitaRegistrada(Cita cita, BigDecimal montoCalculado);
}
