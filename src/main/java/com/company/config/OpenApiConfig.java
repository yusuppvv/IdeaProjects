package com.company.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
    info = @Info(
        title = "Mening Web API’im",
        version = "1.0",
        description = "Bu mening Spring Boot loyiham uchun yaratilgan Swagger hujjati"
    )
)
@Configuration
public class OpenApiConfig {
}
