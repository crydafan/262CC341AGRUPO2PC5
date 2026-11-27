package isw.clinicabackend.observer;

import isw.clinicabackend.config.ClinicaConfigSingleton;
import isw.clinicabackend.model.Cita;
import isw.clinicabackend.model.DeudaPorPagar;
import isw.clinicabackend.repository.DeudaRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Observador concreto encargado de generar automáticamente la deuda por pagar
 * cuando se registra una nueva cita.
 */
@Component
public class GeneradorDeudaObserver implements CitaObserver {

    private final DeudaRepository deudaRepository;

    public GeneradorDeudaObserver(DeudaRepository deudaRepository) {
        this.deudaRepository = deudaRepository;
    }

    @Override
    public void onCitaRegistrada(Cita cita, BigDecimal montoCalculado) {
        String numeroDeuda = ClinicaConfigSingleton.getInstance().generarNumero("D");
        DeudaPorPagar deuda = DeudaPorPagar.builder()
                .numero(numeroDeuda)
                .concepto("CITA")
                .monto(montoCalculado)
                .fechaGeneracion(LocalDateTime.now())
                .estado("PENDIENTE")
                .dniPaciente(cita.getDniPaciente())
                .build();
        deudaRepository.save(deuda);
    }
}
