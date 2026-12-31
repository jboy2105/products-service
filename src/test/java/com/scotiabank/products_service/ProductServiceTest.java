package com.scotiabank.products_service.application.service;

import com.scotiabank.products_service.domain.model.Product;
import com.scotiabank.products_service.domain.port.out.ProductRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepositoryPort productRepositoryPort;

    @InjectMocks
    private ProductService productService;

    private Product sampleProduct;

    @BeforeEach
    void setUp() {
        sampleProduct = Product.builder()
                .id(1)
                .code("ACC0001")
                .name("Cuenta de Ahorro Digital")
                .description("Cuenta sin mantenimiento")
                .price(BigDecimal.ZERO)
                .category("Cuenta")
                .regDate(LocalDateTime.now())
                .state(true)
                .build();
    }

    @Test
    void create_ShouldSaveAndReturnProduct() {
        when(productRepositoryPort.save(any(Product.class)))
                .thenReturn(Mono.just(sampleProduct));

        StepVerifier.create(productService.create(sampleProduct))
                .expectNextMatches(p -> p.getCode().equals("ACC0001") && Boolean.TRUE.equals(p.getState()))
                .verifyComplete();

        verify(productRepositoryPort, times(1)).save(any(Product.class));
    }

    @Test
    void findById_ShouldReturnProduct() {
        when(productRepositoryPort.findById(1))
                .thenReturn(Mono.just(sampleProduct));

        StepVerifier.create(productService.findById(1))
                .expectNextMatches(p -> p.getId().equals(1) && p.getName().equals("Cuenta de Ahorro Digital"))
                .verifyComplete();

        verify(productRepositoryPort, times(1)).findById(1);
    }

    @Test
    void findAll_ShouldReturnAllProducts() {
        when(productRepositoryPort.findAll())
                .thenReturn(Flux.just(sampleProduct));

        StepVerifier.create(productService.findAll())
                .expectNextCount(1)
                .verifyComplete();

        verify(productRepositoryPort, times(1)).findAll();
    }

    @Test
    void update_ShouldUpdateAndReturnProduct() {
        Product updatedData = Product.builder()
                .code("ACC0001")
                .name("Cuenta Actualizada")
                .description("Nueva descripcion")
                .price(BigDecimal.TEN)
                .category("Cuenta")
                .state(true)
                .build();

        when(productRepositoryPort.findById(1)).thenReturn(Mono.just(sampleProduct));
        when(productRepositoryPort.save(any(Product.class))).thenReturn(Mono.just(sampleProduct));

        StepVerifier.create(productService.update(1, updatedData))
                .expectNextMatches(p -> p.getName().equals("Cuenta Actualizada") && p.getModDate() != null)
                .verifyComplete();

        verify(productRepositoryPort, times(1)).findById(1);
        verify(productRepositoryPort, times(1)).save(any(Product.class));
    }

    @Test
    void deleteById_ShouldComplete() {
        when(productRepositoryPort.deleteById(1)).thenReturn(Mono.empty());

        StepVerifier.create(productService.deleteById(1))
                .verifyComplete();

        verify(productRepositoryPort, times(1)).deleteById(1);
    }
}