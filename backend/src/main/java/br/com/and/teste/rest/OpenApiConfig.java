package br.com.and.teste.rest;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Teste API",
                version = "1.0.0",
                description = "API para gestão de Pessoas e cálculo de Peso Ideal.",
                contact = @Contact(name = "Equipe Teste"),
                license = @License(name = "MIT", url = "https://opensource.org/licenses/MIT")
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local")
        },
        tags = {
                @Tag(name = "Pessoas", description = "Operações de CRUD de Pessoas"),
                @Tag(name = "Cálculos", description = "Operações de cálculo relacionadas a Pessoas")
        }
)
@Configuration
public class OpenApiConfig {
}
