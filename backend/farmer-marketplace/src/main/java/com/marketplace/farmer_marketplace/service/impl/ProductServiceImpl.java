package com.marketplace.farmer_marketplace.service.impl;

import com.marketplace.farmer_marketplace.dto.CreateProductRequest;
import com.marketplace.farmer_marketplace.entity.Product;
import com.marketplace.farmer_marketplace.entity.User;
import com.marketplace.farmer_marketplace.repository.ProductRepository;
import com.marketplace.farmer_marketplace.service.ProductService;
import com.marketplace.farmer_marketplace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserService userService;

    @Override
    public Product createProduct(CreateProductRequest request) {
        Optional<User> farmer = userService.getUser(request.getFarmerId());
        if (farmer.isEmpty()) {
            throw new IllegalArgumentException("Farmer with ID " + request.getFarmerId() + " not found");
        }

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setFarmer(farmer.get());
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> getProduct(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}


