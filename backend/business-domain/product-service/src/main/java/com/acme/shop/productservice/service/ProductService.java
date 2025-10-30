package com.acme.shop.productservice.service;

import com.acme.shop.productservice.dto.ProductRequest;
import com.acme.shop.productservice.dto.ProductResponse;
import com.acme.shop.productservice.exception.ProductNotFoundException;
import com.acme.shop.productservice.model.Product;
import com.acme.shop.productservice.model.ProductCategory;
import com.acme.shop.productservice.repository.ProductCategoryRepository;
import com.acme.shop.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository productRepository;
  private final ProductCategoryRepository categoryRepository;

  @Transactional
  public ProductResponse createProduct(ProductRequest req) {
    ProductCategory cat = categoryRepository.findById(req.categoryId())
        .orElseThrow(() -> new IllegalArgumentException("Category not found: " + req.categoryId()));

    Product entity = Product.builder()
        .name(req.name())
        .price(req.price())
        .stock(req.stock())
        .category(cat)
        .build();

    return toResponse(productRepository.save(entity));
  }

  @Transactional(readOnly = true)
  public ProductResponse getProductById(Long id) {
    Product entity = productRepository.findById(id)
        .orElseThrow(() -> new ProductNotFoundException(id));
    return toResponse(entity);
  }

  private ProductResponse toResponse(Product p) {
    return new ProductResponse(
        p.getId(),
        p.getName(),
        p.getPrice(),
        p.getStock(),
        p.getCategory().getId(),
        p.getCategory().getName()
    );
  }
}
