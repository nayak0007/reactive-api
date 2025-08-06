package com.example.reactiveapi.config;

import com.example.reactiveapi.model.Product;
import com.example.reactiveapi.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
@EnableReactiveMongoAuditing
public class MongoConfig {

    /**
     * Initialize the MongoDB database with sample data
     */
    @Bean
    public CommandLineRunner initDatabase(ProductRepository productRepository) {
        return args -> {
            // First, delete all existing products
            productRepository.deleteAll()
                .thenMany(
                    // Then insert sample products
                    productRepository.save(Product.builder()
                        .name("Laptop")
                        .description("High-performance laptop with 16GB RAM and 512GB SSD")
                        .price(new BigDecimal("1299.99"))
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build())
                )
                .then(
                    productRepository.save(Product.builder()
                        .name("Smartphone")
                        .description("Latest smartphone with 128GB storage and 12MP camera")
                        .price(new BigDecimal("899.99"))
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build())
                )
                .then(
                    productRepository.save(Product.builder()
                        .name("Headphones")
                        .description("Wireless noise-cancelling headphones with 20-hour battery life")
                        .price(new BigDecimal("249.99"))
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build())
                )
                .then(
                    productRepository.save(Product.builder()
                        .name("Tablet")
                        .description("10-inch tablet with retina display and 64GB storage")
                        .price(new BigDecimal("499.99"))
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build())
                )
                .then(
                    productRepository.save(Product.builder()
                        .name("Smartwatch")
                        .description("Fitness tracking smartwatch with heart rate monitor")
                        .price(new BigDecimal("199.99"))
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build())
                )
                .subscribe();
        };
    }
}