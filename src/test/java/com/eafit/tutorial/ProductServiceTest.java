package com.eafit.tutorial;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.eafit.tutorial.model.Product;
import com.eafit.tutorial.repository.ProductRepository;
import com.eafit.tutorial.service.impl.ProductServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductRepository repository;

    @InjectMocks
    ProductServiceImpl productService;

    @Test
    void shouldCreateProductSuccessfully() {
        // Given
        Product product = createValidProduct();
        when(repository.save(any())).thenReturn(product);

        // When
        Product result = productService.createProduct(product);

        // Then
        assertThat(result.getName()).isEqualTo("Test Product");
        verify(repository).save(product);
    }

    // Helper para crear un producto válido de prueba
    private Product createValidProduct() {
        Product p = new Product();
        p.setName("Test Product");
        p.setPrice(BigDecimal.valueOf(100));
        p.setCategory("Electrónicos");
        return p;
    }
}
