package com.example.ELMS.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Employee Leave Management System",
                version = "1.0",
                description = "Backend APIs for ELMS"
        )
)
public class SwaggerConfig {
}
