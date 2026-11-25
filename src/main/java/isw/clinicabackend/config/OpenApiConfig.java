package isw.clinicabackend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI clinicaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Clínica Privada API")
                        .description("Servicios REST para la gestión de citas, atención médica, emergencia, caja y farmacia")
                        .version("1.0.0"));
    }
}
