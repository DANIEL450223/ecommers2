package com.acme.shop.orderservice.dto;

import java.math.BigDecimal;
import java.util.List;
import jakarta.validation.constraints.*;

public record OrderRequest(
  @NotNull Long customerId,
  @NotNull @Size(min = 1) List<OrderLineItem> items
) {
  public record OrderLineItem(
    @NotNull Long productId,
    @NotNull @Min(1) Integer quantity,
    @NotNull @DecimalMin("0.00") BigDecimal priceAtTimeOfOrder
  ) {}
}
