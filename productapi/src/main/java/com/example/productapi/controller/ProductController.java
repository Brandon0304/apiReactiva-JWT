package com.example.productapi.controller;

import com.example.productapi.entity.Product;
import com.example.productapi.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    // GET /api/productos - Obtener todos los productos
    @GetMapping
    public ResponseEntity<List<Product>> obtenerTodos() {
        List<Product> productos = productService.obtenerTodos();
        return ResponseEntity.ok(productos);
    }

    // GET /api/productos/{id} - Obtener producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> obtenerPorId(@PathVariable Long id) {
        return productService.obtenerPorId(id)
                .map(product -> ResponseEntity.ok(product))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/productos - Crear nuevo producto
    @PostMapping
    public ResponseEntity<Product> crear(@Valid @RequestBody Product product) {
        Product nuevoProducto = productService.crear(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    // PUT /api/productos/{id} - Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<Product> actualizar(@PathVariable Long id,
                                               @Valid @RequestBody Product product) {
        return productService.actualizar(id, product)
                .map(productoActualizado -> ResponseEntity.ok(productoActualizado))
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/productos/{id} - Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (productService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET /api/productos/categoria/{categoria} - Buscar por categoría
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Product>> buscarPorCategoria(@PathVariable String categoria) {
        List<Product> productos = productService.buscarPorCategoria(categoria);
        return ResponseEntity.ok(productos);
    }

    // GET /api/productos/buscar?nombre=... - Buscar por nombre
    @GetMapping("/buscar")
    public ResponseEntity<List<Product>> buscarPorNombre(@RequestParam String nombre) {
        List<Product> productos = productService.buscarPorNombre(nombre);
        return ResponseEntity.ok(productos);
    }

    // GET /api/productos/stock-bajo?minimo=5 - Productos con stock bajo
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<Product>> productosConStockBajo(@RequestParam(defaultValue = "5") Integer minimo) {
        List<Product> productos = productService.productosConStockBajo(minimo);
        return ResponseEntity.ok(productos);
    }
}
