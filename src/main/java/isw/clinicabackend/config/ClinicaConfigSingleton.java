package isw.clinicabackend.config;

import lombok.Getter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public final class ClinicaConfigSingleton {

    private static volatile ClinicaConfigSingleton instance;

    private final String nombreClinica = "Clínicas Privadas del Perú";
    private final String sucursal = "Cono Norte";
    private final String moneda = "PEN";
    private final AtomicInteger secuencia = new AtomicInteger(10);

    private ClinicaConfigSingleton() {
    }

    public static ClinicaConfigSingleton getInstance() {
        if (instance == null) {
            synchronized (ClinicaConfigSingleton.class) {
                if (instance == null) {
                    instance = new ClinicaConfigSingleton();
                }
            }
        }
        return instance;
    }

    public String generarNumero(String prefijo) {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMdd"));
        int seq = secuencia.incrementAndGet() % 10000;
        return String.format("%s%s%04d", prefijo, fecha, seq);
    }
}
