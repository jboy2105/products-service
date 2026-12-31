package com.scotiabank.products_service.domain.port.out;

import com.scotiabank.products_service.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepositoryPort {
    Mono<Product> save(Product product);
    Mono<Product> findById(Integer id);
    Flux<Product> findAll();
    Mono<Void> deleteById(Integer id);
}