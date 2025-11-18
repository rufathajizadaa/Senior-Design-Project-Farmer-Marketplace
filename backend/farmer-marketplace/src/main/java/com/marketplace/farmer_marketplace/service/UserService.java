package com.marketplace.farmer_marketplace.service;

import com.marketplace.farmer_marketplace.dto.CreateUserRequest;
import com.marketplace.farmer_marketplace.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(CreateUserRequest request);
    Optional<User> getUser(Long id);
    List<User> getAllUsers();
}


