package com.acme.shop.productservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
  info = @Info(
    title = "Product Service API",
    version = "v1",
    description = "CRUD básico de productos (create + getById) y categorías (semilla H2).",
    contact = @Contact(name = "Equipo Ecommerce", email = "soporte@acme.com")
  )
)
public class OpenApiConfig { }
