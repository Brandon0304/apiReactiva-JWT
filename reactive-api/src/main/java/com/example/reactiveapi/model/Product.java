package com.example.reactiveapi.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("products")
public record Product(
        @Id
        Long id,

        String name,

        String description,

        BigDecimal price,

        Integer stock,

        String category,

        @Column("created_at")
        LocalDateTime createdAt,

        @Column("updated_at")
        LocalDateTime updatedAt
) {
    // Constructor para crear nuevos productos (sin ID)
    public static Product create(String name, String description, BigDecimal price, Integer stock, String category) {
        return new Product(null, name, description, price, stock, category, LocalDateTime.now(), LocalDateTime.now());
    }

    // Constructor para actualizar productos
    public Product withUpdatedFields(String name, String description, BigDecimal price, Integer stock, String category) {
        return new Product(this.id, name, description, price, stock, category, this.createdAt, LocalDateTime.now());
    }
}
