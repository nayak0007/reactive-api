package com.example.reactiveapi.service;

import com.example.reactiveapi.dto.ProductDTO;
import com.example.reactiveapi.model.Product;
import com.example.reactiveapi.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private ProductDTO productDTO;

    @BeforeEach
    public void setUp() {
        LocalDateTime now = LocalDateTime.now();
        
        product = Product.builder()
                .id(Long.valueOf("1"))
                .name("Test Product")
                .description("Test Description")
                .price(new java.math.BigDecimal("100.0"))
                .createdAt(now)
                .updatedAt(now)
                .build();

        productDTO = ProductDTO.builder()
                .id("1")
                .name("Test Product")
                .description("Test Description")
                .price(new java.math.BigDecimal("100.0"))
                .build();
    }

    @Test
    public void testGetAllProducts() {
        when(productRepository.findAll()).thenReturn(Flux.just(product));

        Flux<ProductDTO> result = productService.getAllProducts();

        StepVerifier.create(result)
                .expectNext(productDTO)
                .verifyComplete();

        verify(productRepository, times(1)).findAll();
    }

    @Test
    public void testGetProductById() {
        when(productRepository.findById("1")).thenReturn(Mono.just(product));

        Mono<ProductDTO> result = productService.getProductById(Long.valueOf("1"));

        StepVerifier.create(result)
                .expectNext(productDTO)
                .verifyComplete();

        verify(productRepository, times(1)).findById("1");
    }

    @Test
    public void testCreateProduct() {
        when(productRepository.save(any(Product.class))).thenReturn(Mono.just(product));

        Mono<ProductDTO> result = productService.createProduct(productDTO);

        StepVerifier.create(result)
                .expectNext(productDTO)
                .verifyComplete();

        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    public void testUpdateProduct() {
        when(productRepository.findById("1")).thenReturn(Mono.just(product));
        when(productRepository.save(any(Product.class))).thenReturn(Mono.just(product));

        Mono<ProductDTO> result = productService.updateProduct("1", productDTO);

        StepVerifier.create(result)
                .expectNext(productDTO)
                .verifyComplete();

        verify(productRepository, times(1)).findById("1");
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    public void testUpdateProduct_NotFound() {
        when(productRepository.findById("99")).thenReturn(Mono.empty());

        Mono<ProductDTO> result = productService.updateProduct("99", productDTO);

        StepVerifier.create(result)
                .verifyComplete();

        verify(productRepository, times(1)).findById("99");
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    public void testDeleteProduct() {
        when(productRepository.deleteById("1")).thenReturn(Mono.empty());

        Mono<Void> result = productService.deleteProduct("1");

        StepVerifier.create(result)
                .verifyComplete();

        verify(productRepository, times(1)).deleteById("1");
    }

    @Test
    public void testSearchProductsByName() {
        when(productRepository.findByNameContainingIgnoreCase("Test")).thenReturn(Flux.just(product));

        Flux<ProductDTO> result = productService.searchProductsByName("Test");

        StepVerifier.create(result)
                .expectNext(productDTO)
                .verifyComplete();

        verify(productRepository, times(1)).findByNameContainingIgnoreCase("Test");
    }

    @Test
    public void testFindProductsByMaxPrice() {
        when(productRepository.findByPriceLessThanEqual(new java.math.BigDecimal("150.0"))).thenReturn(Flux.just(product));

        Flux<ProductDTO> result = productService.findProductsByMaxPrice(150.0);

        StepVerifier.create(result)
                .expectNext(productDTO)
                .verifyComplete();

        verify(productRepository, times(1)).findByPriceLessThanEqual(new java.math.BigDecimal("150.0"));
    }
}