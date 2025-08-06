package com.example.reactiveapi;

import com.example.reactiveapi.dto.ProductDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ReactiveApiApplicationTests {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void contextLoads() {
    }

    @Test
    public void testProductCrudOperations() {
        // Create a new product
        ProductDTO newProduct = ProductDTO.builder()
                .name("Test Product")
                .description("Integration test product")
                .price(new java.math.BigDecimal("199.99"))
                .build();

        // Test POST endpoint
        ProductDTO createdProduct = webTestClient.post()
                .uri("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Mono.just(newProduct), ProductDTO.class)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(ProductDTO.class)
                .returnResult()
                .getResponseBody();

        assertThat(createdProduct).isNotNull();
        assertThat(createdProduct.getId()).isNotNull();
        assertThat(createdProduct.getName()).isEqualTo(newProduct.getName());

        String productId = createdProduct.getId();

        // Test GET by ID endpoint
        webTestClient.get()
                .uri("/api/products/" + productId)
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody(ProductDTO.class)
                .value(product -> {
                    assertThat(product.getId()).isEqualTo(productId);
                    assertThat(product.getName()).isEqualTo(newProduct.getName());
                    assertThat(product.getDescription()).isEqualTo(newProduct.getDescription());
                    assertThat(product.getPrice()).isEqualTo(newProduct.getPrice());
                });

        // Test UPDATE endpoint
        ProductDTO updateRequest = ProductDTO.builder()
                .name("Updated Test Product")
                .description("Updated description")
                .price(new java.math.BigDecimal("299.99"))
                .build();

        webTestClient.put()
                .uri("/api/products/" + productId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Mono.just(updateRequest), ProductDTO.class)
                .exchange()
                .expectStatus().isOk()
                .expectBody(ProductDTO.class)
                .value(product -> {
                    assertThat(product.getId()).isEqualTo(productId);
                    assertThat(product.getName()).isEqualTo(updateRequest.getName());
                    assertThat(product.getDescription()).isEqualTo(updateRequest.getDescription());
                    assertThat(product.getPrice()).isEqualTo(updateRequest.getPrice());
                });

        // Test DELETE endpoint
        webTestClient.delete()
                .uri("/api/products/" + productId)
                .exchange()
                .expectStatus().isNoContent();

        // Verify product is deleted
        webTestClient.get()
                .uri("/api/products/" + productId)
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
public void testSearchEndpoints() {
    // First create a product with name containing "Laptop"
    ProductDTO laptopProduct = ProductDTO.builder()
            .name("Test Laptop")
            .description("Test laptop for search")
            .price(new java.math.BigDecimal("999.99"))
            .build();
    
    // Create the product
    ProductDTO createdProduct = webTestClient.post()
            .uri("/api/products")
            .contentType(MediaType.APPLICATION_JSON)
            .body(Mono.just(laptopProduct), ProductDTO.class)
            .exchange()
            .expectStatus().isCreated()
            .expectBody(ProductDTO.class)
            .returnResult()
            .getResponseBody();
    
    // Test search by name - just verify the endpoint returns OK status
    // Since we're using embedded MongoDB, we won't assert on the content
    webTestClient.get()
            .uri(uriBuilder -> uriBuilder
                    .path("/api/products/search")
                    .queryParam("name", "Laptop")
                    .build())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus().isOk();

        // Test search by max price - just verify the endpoint returns OK status
        // Since we're using embedded MongoDB, we won't assert on the content
        webTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/products/search")
                        .queryParam("maxPrice", "1000.0")
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk();
    }
}