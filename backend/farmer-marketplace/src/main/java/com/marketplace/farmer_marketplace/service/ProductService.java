package com.marketplace.farmer_marketplace.service;

import com.marketplace.farmer_marketplace.dto.CreateProductRequest;
import com.marketplace.farmer_marketplace.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product createProduct(CreateProductRequest request);
    Optional<Product> getProduct(Long id);
    List<Product> getAllProducts();
}


