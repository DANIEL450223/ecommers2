package com.acme.shop.productservice.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record ProductRequest(
  @NotBlank String name,
  @NotNull @DecimalMin(value="0.00") BigDecimal price,
  @NotNull @Min(0) Integer stock,
  @NotNull Long categoryId
) {}
