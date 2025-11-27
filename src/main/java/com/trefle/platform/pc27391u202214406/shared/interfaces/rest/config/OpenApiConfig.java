package com.trefle.platform.pc27391u202214406.shared.interfaces.rest.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI configuration for Trefle Plant API.
 *
 * @author Alejandro
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Trefle Plant API",
                version = "v1",
                description = "API documentation for the plant diagnosis platform."
        )
)
public class OpenApiConfig {
}
