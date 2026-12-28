package com.example.cinelista.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
    title = "CineLista API",
    version = "1.0",
    description = "Catálogo de demostración para Estrenos y Estadísticas. Estas consultas no acceden a la lista personal."
))
public class OpenApiConfig {
}
