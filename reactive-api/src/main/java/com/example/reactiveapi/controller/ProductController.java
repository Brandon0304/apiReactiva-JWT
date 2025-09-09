package com.example.reactiveapi.controller;

import com.example.reactiveapi.model.ProductRequest;
import com.example.reactiveapi.model.ProductResponse;
import com.example.reactiveapi.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Flux<ProductResponse> getAllProducts() {
        return productService.findAll()
                .map(ProductResponse::from);
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<ProductResponse>> getProductById(@PathVariable Long id) {
        return productService.findById(id)
                .map(ProductResponse::from)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mono<ResponseEntity<ProductResponse>> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        return productService.save(productRequest)
                .map(ProductResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response))
                .onErrorResume(RuntimeException.class,
                        ex -> Mono.just(ResponseEntity.badRequest().build()));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<ProductResponse>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest productRequest) {

        return productService.update(id, productRequest)
                .map(ProductResponse::from)
                .map(ResponseEntity::ok)
                .onErrorResume(RuntimeException.class,
                        ex -> Mono.just(ResponseEntity.notFound().build()));
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteProduct(@PathVariable Long id) {
        return productService.deleteById(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .onErrorResume(RuntimeException.class,
                        ex -> Mono.just(ResponseEntity.notFound().build()));
    }

    @GetMapping("/category/{category}")
    public Flux<ProductResponse> getProductsByCategory(@PathVariable String category) {
        return productService.findByCategory(category)
                .map(ProductResponse::from);
    }

    @GetMapping("/search")
    public Flux<ProductResponse> searchProductsByName(@RequestParam String name) {
        return productService.findByNameContaining(name)
                .map(ProductResponse::from);
    }

    @GetMapping("/price-range")
    public Flux<ProductResponse> getProductsByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {

        return productService.findByPriceRange(minPrice, maxPrice)
                .map(ProductResponse::from);
    }

    @GetMapping("/low-stock")
    public Flux<ProductResponse> getProductsWithLowStock(@RequestParam Integer threshold) {
        return productService.findProductsWithLowStock(threshold)
                .map(ProductResponse::from);
    }

    @GetMapping("/exists/{name}")
    public Mono<ResponseEntity<Boolean>> checkProductExists(@PathVariable String name) {
        return productService.existsByName(name)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/count/category/{category}")
    public Mono<ResponseEntity<Long>> countProductsByCategory(@PathVariable String category) {
        return productService.countByCategory(category)
                .map(ResponseEntity::ok);
    }
}