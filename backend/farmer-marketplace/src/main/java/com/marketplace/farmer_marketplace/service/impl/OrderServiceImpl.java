package com.marketplace.farmer_marketplace.service.impl;

import com.marketplace.farmer_marketplace.dto.CreateOrderRequest;
import com.marketplace.farmer_marketplace.entity.Order;
import com.marketplace.farmer_marketplace.entity.OrderStatus;
import com.marketplace.farmer_marketplace.entity.Product;
import com.marketplace.farmer_marketplace.entity.User;
import com.marketplace.farmer_marketplace.repository.OrderRepository;
import com.marketplace.farmer_marketplace.service.OrderService;
import com.marketplace.farmer_marketplace.service.ProductService;
import com.marketplace.farmer_marketplace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Override
    public Order createOrder(CreateOrderRequest request) {
        Optional<User> buyer = userService.getUser(request.getBuyerId());
        Optional<Product> product = productService.getProduct(request.getProductId());

        if (buyer.isEmpty()) {
            throw new IllegalArgumentException("Buyer with ID " + request.getBuyerId() + " not found");
        }
        if (product.isEmpty()) {
            throw new IllegalArgumentException("Product with ID " + request.getProductId() + " not found");
        }

        Order order = new Order();
        order.setBuyer(buyer.get());
        order.setProduct(product.get());
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(product.get().getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        order.setStatus(OrderStatus.CREATED);
        return orderRepository.save(order);
    }

    @Override
    public Optional<Order> getOrder(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}


