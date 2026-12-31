package com.scotiabank.products_service.application.service;

import com.scotiabank.products_service.domain.model.Product;
import com.scotiabank.products_service.domain.port.in.ProductUseCase;
import com.scotiabank.products_service.domain.port.out.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductService implements ProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    @Override
    public Mono<Product> create(Product product) {
        product.setRegDate(LocalDateTime.now());
        if (product.getState() == null) {
            product.setState(true);
        }
        return productRepositoryPort.save(product);
    }

    @Override
    public Mono<Product> findById(Integer id) {
        return productRepositoryPort.findById(id);
    }

    @Override
    public Flux<Product> findAll() {
        return productRepositoryPort.findAll();
    }

    @Override
    public Mono<Product> update(Integer id, Product product) {
        return productRepositoryPort.findById(id)
                .flatMap(existing -> {
                    existing.setCode(product.getCode());
                    existing.setName(product.getName());
                    existing.setDescription(product.getDescription());
                    existing.setPrice(product.getPrice());
                    existing.setCategory(product.getCategory());
                    existing.setState(product.getState() != null ? product.getState() : existing.getState());
                    existing.setModDate(LocalDateTime.now());
                    return productRepositoryPort.save(existing);
                });
    }

    @Override
    public Mono<Void> deleteById(Integer id) {
        return productRepositoryPort.deleteById(id);
    }
}