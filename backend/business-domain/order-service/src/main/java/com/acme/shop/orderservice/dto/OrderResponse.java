package com.acme.shop.orderservice.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(
  Long orderId,
  Long customerId,
  Instant orderDate,
  BigDecimal totalAmount,
  List<Line> lines
) {
  public record Line(Long productId, Integer quantity, BigDecimal priceAtTimeOfOrder) {}
}
