package com.testing.learning.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI usersApiInfo(){
        return new OpenAPI().info(new Info()
                .title("Aprendiendo Spring Boot")
                .version("v1")
                .description("API REST para practicar CRUD de usuarios con Spring Boot y JPA"));
    }
}
