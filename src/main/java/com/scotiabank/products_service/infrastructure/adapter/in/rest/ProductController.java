package com.scotiabank.products_service.infrastructure.adapter.in.rest;

import com.scotiabank.products_service.domain.model.Product;
import com.scotiabank.products_service.domain.port.in.ProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductUseCase productUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Product> create(@RequestBody Product product) {
        return productUseCase.create(product);
    }

    @GetMapping("/{id}")
    public Mono<Product> findById(@PathVariable Integer id) {
        return productUseCase.findById(id);
    }

    @GetMapping
    public Flux<Product> findAll() {
        return productUseCase.findAll();
    }

    @PutMapping("/{id}")
    public Mono<Product> update(@PathVariable Integer id, @RequestBody Product product) {
        return productUseCase.update(id, product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteById(@PathVariable Integer id) {
        return productUseCase.deleteById(id);
    }
}