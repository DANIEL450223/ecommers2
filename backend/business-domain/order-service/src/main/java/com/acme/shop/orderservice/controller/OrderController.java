package com.acme.shop.orderservice.controller;

import com.acme.shop.orderservice.dto.OrderRequest;
import com.acme.shop.orderservice.dto.OrderResponse;
import com.acme.shop.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

  private final OrderService service;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public OrderResponse create(@Validated @RequestBody OrderRequest req) {
    return service.createOrder(req);
  }
}
