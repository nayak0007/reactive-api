package com.example.reactiveapi.service;

import com.example.reactiveapi.dto.ProductDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    // Get all products
    Flux<ProductDTO> getAllProducts();
    
    // Get product by ID
    Mono<ProductDTO> getProductById(String id);
    
    // Create a new product
    Mono<ProductDTO> createProduct(ProductDTO productDTO);
    
    // Update an existing product
    Mono<ProductDTO> updateProduct(String id, ProductDTO productDTO);
    
    // Delete a product
    Mono<Void> deleteProduct(String id);
    
    // Search products by name
    Flux<ProductDTO> searchProductsByName(String name);
    
    // Find products with price less than or equal to the specified value
    Flux<ProductDTO> findProductsByMaxPrice(Double maxPrice);
}