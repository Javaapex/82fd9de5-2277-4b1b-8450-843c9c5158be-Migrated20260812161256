package com.example.product.model;

import com.example.product.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductRepositoryTest {

    @Mock
    private ConcurrentMap<Long, Product> products;

    @Mock
    private AtomicLong sequence;

    @InjectMocks
    private ProductRepository productRepository;

    @BeforeEach
    public void setup() {
        when(sequence.incrementAndGet()).thenReturn(1L);
    }

    @Test
    public void testGetInstance() {
        ProductRepository instance = ProductRepository.getInstance();
        assertThat(instance).isSameAs(productRepository);
    }

    @Test
    public void testFindAll() {
        Product product1 = new Product(1L, "Laptop", "Business laptop", 899.99);
        Product product2 = new Product(2L, "Keyboard", "Mechanical keyboard", 79.99);
        Product product3 = new Product(3L, "Mouse", "Wireless mouse", 39.99);

        when(products.values()).thenReturn(List.of(product1, product2, product3));

        List<Product> result = productRepository.findAll();
        assertThat(result).hasSize(3);
        assertThat(result.get(0)).isEqualTo(product1);
        assertThat(result.get(1)).isEqualTo(product2);
        assertThat(result.get(2)).isEqualTo(product3);
    }

    @Test
    public void testFindById() {
        Product product = new Product(1L, "Laptop", "Business laptop", 899.99);
        when(products.get(1L)).thenReturn(product);

        Product result = productRepository.findById(1L);
        assertThat(result).isEqualTo(product);
    }

    @Test
    public void testSave() {
        Product product = new Product(null, "Laptop", "Business laptop", 899.99);

        Product result = productRepository.save(product);
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Laptop");
        assertThat(result.getDescription()).isEqualTo("Business laptop");
        assertThat(result.getPrice()).isEqualTo(899.99);
    }

    @Test
    public void testSaveExistingId() {
        Product product = new Product(1L, "Laptop", "Business laptop", 899.99);

        Product result = productRepository.save(product);
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Laptop");
        assertThat(result.getDescription()).isEqualTo("Business laptop");
        assertThat(result.getPrice()).isEqualTo(899.99);
    }

    @Test
    public void testDelete() {
        Product product = new Product(1L, "Laptop", "Business laptop", 899.99);
        when(products.get(1L)).thenReturn(product);

        productRepository.delete(1L);
        assertThat(products.get(1L)).isNull();
    }

    @Test
    public void testDeleteNonExistingId() {
        productRepository.delete(1L);
        assertThat(products.get(1L)).isNull();
    }

    @Test
    public void testSaveNullProduct() {
        assertThrows(NullPointerException.class, () -> productRepository.save(null));
    }
}