package com.acme.shop.orderservice.exception;

public class CustomerNotFoundException extends RuntimeException {
  public CustomerNotFoundException() {
    super("Customer not found");
  }
}
