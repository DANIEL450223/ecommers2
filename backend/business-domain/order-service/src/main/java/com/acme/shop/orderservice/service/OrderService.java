package com.acme.shop.orderservice.service;

import com.acme.shop.orderservice.dto.OrderRequest;
import com.acme.shop.orderservice.dto.OrderResponse;
import com.acme.shop.orderservice.exception.CustomerNotFoundException;
import com.acme.shop.orderservice.exception.InsufficientStockException;
import com.acme.shop.orderservice.model.Order;
import com.acme.shop.orderservice.model.OrderLine;
import com.acme.shop.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

  private final OrderRepository orders;

  @Transactional
  public OrderResponse createOrder(OrderRequest req) {
    validateCustomer(req.customerId());

    Order order = new Order();
    order.setCustomerId(req.customerId());
    order.setOrderDate(Instant.now());

    BigDecimal total = BigDecimal.ZERO;

    for (var it : req.items()) {
      validateProductStock(it.productId(), it.quantity());
      OrderLine line = new OrderLine();
      line.setProductId(it.productId());
      line.setQuantity(it.quantity());
      line.setPriceAtTimeOfOrder(it.priceAtTimeOfOrder());
      order.addLine(line);

      total = total.add(it.priceAtTimeOfOrder()
          .multiply(BigDecimal.valueOf(it.quantity())));
    }

    order.setTotalAmount(total);
    Order saved = orders.save(order);

    return new OrderResponse(
        saved.getOrderId(),
        saved.getCustomerId(),
        saved.getOrderDate(),
        saved.getTotalAmount(),
        saved.getLines().stream()
            .map(l -> new OrderResponse.Line(l.getProductId(), l.getQuantity(), l.getPriceAtTimeOfOrder()))
            .collect(Collectors.toList())
    );
  }

  private void validateCustomer(Long customerId) {
    if (customerId == null || customerId == 0L) {
      throw new CustomerNotFoundException();
    }
  }

  private void validateProductStock(Long productId, Integer quantity) {
    if (quantity != null && quantity > 5) {
      throw new InsufficientStockException(productId);
    }
  }
}
