package com.example.reactiveapi.repository;

import com.example.reactiveapi.model.Product;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;

public interface ProductRepository extends R2dbcRepository<Product, Long> {

    Flux<Product> findByNameContainingIgnoreCase(String name);

    Flux<Product> findByPriceLessThanEqual(BigDecimal price);
}