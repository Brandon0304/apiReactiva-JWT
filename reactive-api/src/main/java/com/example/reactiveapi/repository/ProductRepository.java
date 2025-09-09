package com.example.reactiveapi.repository;

import com.example.reactiveapi.model.Product;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface ProductRepository extends R2dbcRepository<Product, Long> {

    // Buscar por categoría
    Flux<Product> findByCategory(String category);

    // Buscar por nombre que contenga
    @Query("SELECT * FROM products WHERE LOWER(name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Flux<Product> findByNameContainingIgnoreCase(String name);

    // Buscar por rango de precios
    @Query("SELECT * FROM products WHERE price BETWEEN :minPrice AND :maxPrice")
    Flux<Product> findByPriceBetween(Double minPrice, Double maxPrice);

    // Buscar productos con stock bajo
    @Query("SELECT * FROM products WHERE stock <= :threshold")
    Flux<Product> findProductsWithLowStock(Integer threshold);

    // Verificar si existe por nombre
    Mono<Boolean> existsByName(String name);

    // Contar por categoría
    Mono<Long> countByCategory(String category);
}
