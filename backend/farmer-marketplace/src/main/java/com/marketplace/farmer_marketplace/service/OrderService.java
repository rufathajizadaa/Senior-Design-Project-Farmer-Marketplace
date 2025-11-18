package com.marketplace.farmer_marketplace.service;

import com.marketplace.farmer_marketplace.dto.CreateOrderRequest;
import com.marketplace.farmer_marketplace.entity.Order;

import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order createOrder(CreateOrderRequest request);
    Optional<Order> getOrder(Long id);
    List<Order> getAllOrders();
}


