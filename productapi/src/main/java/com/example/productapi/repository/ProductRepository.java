package com.example.productapi.repository;

import com.example.productapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Buscar productos activos
    List<Product> findByActivoTrue();

    // Buscar por categoría
    List<Product> findByCategoriaAndActivoTrue(String categoria);

    // Buscar por nombre (like)
    List<Product> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);

    // Buscar productos con stock bajo
    @Query("SELECT p FROM Product p WHERE p.stock <= :stockMinimo AND p.activo = true")
    List<Product> findProductosConStockBajo(@Param("stockMinimo") Integer stockMinimo);

    // Buscar por rango de precios
    @Query("SELECT p FROM Product p WHERE p.precio BETWEEN :precioMin AND :precioMax AND p.activo = true")
    List<Product> findByRangoPrecios(@Param("precioMin") java.math.BigDecimal precioMin,
                                      @Param("precioMax") java.math.BigDecimal precioMax);
}