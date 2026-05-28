package com.ecommerce.store.repository;

import com.ecommerce.store.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByCategoryId(String categoryId);
    List<Product> findTop8ByCategoryIdAndIdNot(String categoryId, String productId);
    boolean existsByName(String name);
    Optional<Product> findByName(String name);

    @Query("{'$or':[{'name': {'$regex': ?0, '$options': 'i'}}, {'description': {'$regex': ?0, '$options': 'i'}}, {'brand': {'$regex': ?0, '$options': 'i'}}]}")
    List<Product> search(String query);
}
