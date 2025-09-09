package com.example.reactiveapi.service;

import com.example.reactiveapi.model.Product;
import com.example.reactiveapi.model.ProductRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    Flux<Product> findAll();

    Mono<Product> findById(Long id);

    Mono<Product> save(ProductRequest productRequest);

    Mono<Product> update(Long id, ProductRequest productRequest);

    Mono<Void> deleteById(Long id);

    Flux<Product> findByCategory(String category);

    Flux<Product> findByNameContaining(String name);

    Flux<Product> findByPriceRange(Double minPrice, Double maxPrice);

    Flux<Product> findProductsWithLowStock(Integer threshold);

    Mono<Boolean> existsByName(String name);

    Mono<Long> countByCategory(String category);
}
