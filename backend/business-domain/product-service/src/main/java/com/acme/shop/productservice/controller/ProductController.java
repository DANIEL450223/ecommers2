package com.acme.shop.productservice.controller;

import com.acme.shop.productservice.dto.ProductRequest;
import com.acme.shop.productservice.dto.ProductResponse;
import com.acme.shop.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

  private final ProductService service;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ProductResponse create(@Validated @RequestBody ProductRequest req) {
    return service.createProduct(req);
  }

  @GetMapping("/{id}")
  public ProductResponse findById(@PathVariable Long id) {
    return service.getProductById(id);
  }
}
