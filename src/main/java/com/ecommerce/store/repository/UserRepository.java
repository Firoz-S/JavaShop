package com.ecommerce.store.repository;

import com.ecommerce.store.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    long countByRole(com.ecommerce.store.model.Role role);
}
