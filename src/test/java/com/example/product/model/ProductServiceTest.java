package com.example.product.model;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService productService;

    @BeforeEach
    void setup() {
        when(repository.findAll()).thenReturn(List.of(new Product()));
        when(repository.findById(any())).thenReturn(new Product());
        when(repository.save(any())).thenReturn(new Product());
    }

    @Test
    void findAll_ReturnsNonEmptyList_WhenProductsExist() {
        List<Product> products = productService.findAll();
        assertThat(products).isNotNull();
        assertThat(products).isNotEmpty();
    }

    @Test
    void findAll_ReturnsEmptyList_WhenNoProductsExist() {
        when(repository.findAll()).thenReturn(List.of());
        List<Product> products = productService.findAll();
        assertThat(products).isNotNull();
        assertThat(products).isEmpty();
    }

    @Test
    void findById_ReturnsProduct_WhenIdExists() {
        Product product = productService.findById(1L);
        assertThat(product).isNotNull();
    }

    @Test
    void findById_ReturnsNull_WhenIdDoesNotExist() {
        when(repository.findById(1L)).thenReturn(null);
        Product product = productService.findById(1L);
        assertThat(product).isNull();
    }

    @Test
    void save_ProductWithValidData_ReturnsSavedProduct() {
        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(10.99);
        Product savedProduct = productService.save(product);
        assertThat(savedProduct).isNotNull();
        assertThat(savedProduct.getName()).isEqualTo("Test Product");
        assertThat(savedProduct.getPrice()).isEqualTo(10.99);
    }

    @Test
    void save_ProductWithInvalidName_ThrowsIllegalArgumentException() {
        Product product = new Product();
        product.setName(null);
        assertThatThrownBy(() -> productService.save(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Product name is required");
    }

    @Test
    void save_ProductWithNegativePrice_ThrowsIllegalArgumentException() {
        Product product = new Product();
        product.setPrice(-10.99);
        assertThatThrownBy(() -> productService.save(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Product price cannot be negative");
    }

    @Test
    void delete_ProductIdIsPositive_ExecutesDelete() {
        productService.delete(1L);
    }

    @Test
    void delete_ProductIdIsNegative_ThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> productService.delete(-1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Product id cannot be negative");
    }
}