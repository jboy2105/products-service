package com.scotiabank.products_service.domain.port.in;

import com.scotiabank.products_service.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductUseCase {
    Mono<Product> create(Product product);
    Mono<Product> findById(Integer id);
    Flux<Product> findAll();
    Mono<Product> update(Integer id, Product product);
    Mono<Void> deleteById(Integer id);
}