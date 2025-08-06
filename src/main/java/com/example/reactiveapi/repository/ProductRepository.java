package com.example.reactiveapi.repository;

import com.example.reactiveapi.model.Product;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {

    // Find products by name containing the search term (case-insensitive)
    @Query("{ 'name': { $regex: ?0, $options: 'i' } }")
    Flux<Product> findByNameContainingIgnoreCase(String name);
    
    // Find products with price less than or equal to the specified value
    Flux<Product> findByPriceLessThanEqual(BigDecimal price);
}