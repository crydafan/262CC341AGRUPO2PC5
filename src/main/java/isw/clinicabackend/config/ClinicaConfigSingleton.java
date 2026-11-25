package isw.clinicabackend.config;

import lombok.Getter;

@Getter
public final class ClinicaConfigSingleton {

    private static volatile ClinicaConfigSingleton instance;

    private final String nombreClinica = "Clínicas Privadas del Perú";
    private final String sucursal = "Cono Norte";
    private final String moneda = "PEN";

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
}
