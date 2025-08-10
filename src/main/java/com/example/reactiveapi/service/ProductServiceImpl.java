package com.example.reactiveapi.service;

import com.example.reactiveapi.dto.ProductDTO;
import com.example.reactiveapi.model.Product;
import com.example.reactiveapi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Flux<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .map(this::mapToDTO);
    }

    @Override
    public Mono<ProductDTO> getProductById(Long id) {
        return productRepository.findById(id)
                .map(this::mapToDTO);
    }

    @Override
    public Mono<ProductDTO> createProduct(ProductDTO productDTO) {
        Product product = mapToEntity(productDTO);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        return productRepository.save(product)
                .map(this::mapToDTO);
    }

    @Override
    public Mono<ProductDTO> updateProduct(Long id, ProductDTO productDTO) {
        return productRepository.findById(id)
                .flatMap(existingProduct -> {
                    existingProduct.setName(productDTO.getName());
                    existingProduct.setDescription(productDTO.getDescription());
                    existingProduct.setPrice(productDTO.getPrice());
                    existingProduct.setUpdatedAt(LocalDateTime.now());

                    return productRepository.save(existingProduct);
                })
                .map(this::mapToDTO);
    }

    @Override
    public Mono<Void> deleteProduct(Long id) {
        return productRepository.deleteById(id);
    }

    @Override
    public Flux<ProductDTO> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name)
                .map(this::mapToDTO);
    }

    @Override
    public Flux<ProductDTO> findProductsByMaxPrice(Double maxPrice) {
        return productRepository.findByPriceLessThanEqual(new BigDecimal(maxPrice))
                .map(this::mapToDTO);
    }

    private ProductDTO mapToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId() != null ? product.getId().toString() : null)
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }

    private Product mapToEntity(ProductDTO productDTO) {
        return Product.builder()
                .id(productDTO.getId() != null ? Long.parseLong(productDTO.getId()) : null)
                .name(productDTO.getName())
                .description(productDTO.getDescription())
                .price(productDTO.getPrice())
                .build();
    }
}