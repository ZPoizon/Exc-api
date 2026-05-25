package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
    info = @Info(
        title = "API de Clientes",
        description = "API RESTful para gerenciamento de clientes",
        version = "1.0"
    )
)
@SpringBootApplication
public class ExcApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExcApiApplication.class, args);
    }
}