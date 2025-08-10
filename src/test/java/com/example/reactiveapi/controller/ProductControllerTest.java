package com.example.reactiveapi.controller;

import com.example.reactiveapi.dto.ProductDTO;
import com.example.reactiveapi.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@WebFluxTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private ProductService productService;

    private List<ProductDTO> productList;

    @BeforeEach
    public void setUp() {
        productList = Arrays.asList(
                ProductDTO.builder().id("1").name("Laptop").description("High-end laptop").price(new java.math.BigDecimal("1200.0")).build(),
                ProductDTO.builder().id("2").name("Smartphone").description("Latest smartphone").price(new java.math.BigDecimal("800.0")).build()
        );
    }

    @Test
    public void testGetAllProducts() {
        when(productService.getAllProducts()).thenReturn(Flux.fromIterable(productList));

        webTestClient.get()
                .uri("/api/products")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(ProductDTO.class)
                .hasSize(2)
                .contains(productList.toArray(new ProductDTO[0]));
    }

    @Test
    public void testGetProductById() {
        ProductDTO product = productList.get(0);
        when(productService.getProductById(1L)).thenReturn(Mono.just(product));

        webTestClient.get()
                .uri("/api/products/1")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody(ProductDTO.class)
                .isEqualTo(product);
    }

    @Test
    public void testGetProductById_NotFound() {
        when(productService.getProductById(Long.valueOf("99"))).thenReturn(Mono.empty());

        webTestClient.get()
                .uri("/api/products/99")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    public void testCreateProduct() {
        ProductDTO newProduct = ProductDTO.builder().name("New Product").description("Description").price(new java.math.BigDecimal("100.0")).build();
        ProductDTO savedProduct = ProductDTO.builder().id("3").name("New Product").description("Description").price(new java.math.BigDecimal("100.0")).build();

        when(productService.createProduct(any(ProductDTO.class))).thenReturn(Mono.just(savedProduct));

        webTestClient.post()
                .uri("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(newProduct)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(ProductDTO.class)
                .isEqualTo(savedProduct);
    }

    @Test
    public void testUpdateProduct() {
        ProductDTO updateProduct = ProductDTO.builder().name("Updated Laptop").description("Updated description").price(new java.math.BigDecimal("1300.0")).build();
        ProductDTO updatedProduct = ProductDTO.builder().id("1").name("Updated Laptop").description("Updated description").price(new java.math.BigDecimal("1300.0")).build();

        when(productService.updateProduct(Long.valueOf(anyString()), any(ProductDTO.class))).thenReturn(Mono.just(updatedProduct));

        webTestClient.put()
                .uri("/api/products/1")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(updateProduct)
                .exchange()
                .expectStatus().isOk()
                .expectBody(ProductDTO.class)
                .isEqualTo(updatedProduct);
    }

    @Test
    public void testDeleteProduct() {
        when(productService.deleteProduct(Long.valueOf("1"))).thenReturn(Mono.empty());

        webTestClient.delete()
                .uri("/api/products/1")
                .exchange()
                .expectStatus().isNoContent();

        Mockito.verify(productService).deleteProduct(Long.valueOf("1"));
    }

    @Test
    public void testSearchProductsByName() {
        ProductDTO laptop = productList.get(0);
        when(productService.searchProductsByName("Laptop")).thenReturn(Flux.just(laptop));

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/products/search")
                        .queryParam("name", "Laptop")
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(ProductDTO.class)
                .hasSize(1)
                .contains(laptop);
    }

    @Test
    public void testFindProductsByMaxPrice() {
        ProductDTO smartphone = productList.get(1);
        when(productService.findProductsByMaxPrice(900.0)).thenReturn(Flux.just(smartphone));

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/products/search")
                        .queryParam("maxPrice", "900.0")
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(ProductDTO.class)
                .hasSize(1)
                .contains(smartphone);
    }
}