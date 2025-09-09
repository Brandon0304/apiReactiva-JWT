package com.example.productapi.service;

import com.example.productapi.entity.Product;
import com.example.productapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Obtener todos los productos activos
    public List<Product> obtenerTodos() {
        return productRepository.findByActivoTrue();
    }

    // Obtener producto por ID
    public Optional<Product> obtenerPorId(Long id) {
        return productRepository.findById(id);
    }

    // Crear producto
    public Product crear(Product product) {
        return productRepository.save(product);
    }

    // Actualizar producto
    public Optional<Product> actualizar(Long id, Product productActualizado) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setNombre(productActualizado.getNombre());
                    product.setDescripcion(productActualizado.getDescripcion());
                    product.setPrecio(productActualizado.getPrecio());
                    product.setStock(productActualizado.getStock());
                    product.setCategoria(productActualizado.getCategoria());
                    return productRepository.save(product);
                });
    }

    // Eliminar producto (soft delete)
    public boolean eliminar(Long id) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setActivo(false);
                    productRepository.save(product);
                    return true;
                })
                .orElse(false);
    }

    // Buscar por categoría
    public List<Product> buscarPorCategoria(String categoria) {
        return productRepository.findByCategoriaAndActivoTrue(categoria);
    }

    // Buscar por nombre
    public List<Product> buscarPorNombre(String nombre) {
        return productRepository.findByNombreContainingIgnoreCaseAndActivoTrue(nombre);
    }

    // Productos con stock bajo
    public List<Product> productosConStockBajo(Integer stockMinimo) {
        return productRepository.findProductosConStockBajo(stockMinimo);
    }
}