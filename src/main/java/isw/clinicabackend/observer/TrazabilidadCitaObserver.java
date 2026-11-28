package isw.clinicabackend.observer;

import isw.clinicabackend.model.Cita;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TrazabilidadCitaObserver implements CitaObserver {

    private static final Logger logger = LoggerFactory.getLogger(TrazabilidadCitaObserver.class);

    @Override
    public void onCitaRegistrada(Cita cita, BigDecimal montoCalculado) {
        logger.info("[TRAZABILIDAD] Cita {} registrada para paciente {} con monto {} PEN",
                cita.getNumero(), cita.getDniPaciente(), montoCalculado);
    }
}
