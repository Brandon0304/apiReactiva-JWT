package com.example.reactiveapi.service;

import com.example.reactiveapi.model.Product;
import com.example.reactiveapi.model.ProductRequest;
import com.example.reactiveapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Flux<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Mono<Product> findById(Long id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found with id: " + id)));
    }

    @Override
    public Mono<Product> save(ProductRequest productRequest) {
        return productRepository.existsByName(productRequest.name())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new RuntimeException("Product with name '" + productRequest.name() + "' already exists"));
                    }
                    return productRepository.save(productRequest.toProduct());
                });
    }

    @Override
    public Mono<Product> update(Long id, ProductRequest productRequest) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found with id: " + id)))
                .flatMap(existingProduct -> {
                    Product updatedProduct = existingProduct.withUpdatedFields(
                            productRequest.name(),
                            productRequest.description(),
                            productRequest.price(),
                            productRequest.stock(),
                            productRequest.category()
                    );
                    return productRepository.save(updatedProduct);
                });
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return productRepository.existsById(id)
                .flatMap(exists -> {
                    if (!exists) {
                        return Mono.error(new RuntimeException("Product not found with id: " + id));
                    }
                    return productRepository.deleteById(id);
                });
    }

    @Override
    public Flux<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public Flux<Product> findByNameContaining(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Flux<Product> findByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    @Override
    public Flux<Product> findProductsWithLowStock(Integer threshold) {
        return productRepository.findProductsWithLowStock(threshold);
    }

    @Override
    public Mono<Boolean> existsByName(String name) {
        return productRepository.existsByName(name);
    }

    @Override
    public Mono<Long> countByCategory(String category) {
        return productRepository.countByCategory(category);
    }
}