package com.acme.shop.orderservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
  info = @Info(
    title = "Order Service API",
    version = "v1",
    description = "Creación de pedidos con validaciones simuladas de cliente y stock.",
    contact = @Contact(name = "Equipo Ecommerce", email = "soporte@acme.com")
  )
)
public class OpenApiConfig { }
