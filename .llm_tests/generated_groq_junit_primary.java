package com.example.product.model;

import com.example.product.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductTest {

    @Mock
    private Product product;

    @InjectMocks
    private Product productInstance;

    @BeforeEach
    void setup() {
        productInstance = new Product();
    }

    @Test
    void testProductConstructor() {
        Product product = new Product(1L, "Test Product", "Test Description", 10.99);
        assertEquals(1L, product.getId());
        assertEquals("Test Product", product.getName());
        assertEquals("Test Description", product.getDescription());
        assertEquals(10.99, product.getPrice());
    }

    @Test
    void testProductConstructorWithNullName() {
        assertThrows(NullPointerException.class, () -> new Product(1L, null, "Test Description", 10.99));
    }

    @Test
    void testProductConstructorWithEmptyDescription() {
        Product product = new Product(1L, "Test Product", "", 10.99);
        assertEquals(1L, product.getId());
        assertEquals("Test Product", product.getName());
        assertEquals("", product.getDescription());
        assertEquals(10.99, product.getPrice());
    }

    @Test
    void testGetId() {
        productInstance.setId(1L);
        assertEquals(1L, productInstance.getId());
    }

    @Test
    void testGetIdWithNullId() {
        productInstance.setId(null);
        assertEquals(null, productInstance.getId());
    }

    @Test
    void testGetName() {
        productInstance.setName("Test Product");
        assertEquals("Test Product", productInstance.getName());
    }

    @Test
    void testGetNameWithNullName() {
        productInstance.setName(null);
        assertEquals(null, productInstance.getName());
    }

    @Test
    void testGetDescription() {
        productInstance.setDescription("Test Description");
        assertEquals("Test Description", productInstance.getDescription());
    }

    @Test
    void testGetDescriptionWithNullDescription() {
        productInstance.setDescription(null);
        assertEquals(null, productInstance.getDescription());
    }

    @Test
    void testGetPrice() {
        productInstance.setPrice(10.99);
        assertEquals(10.99, productInstance.getPrice());
    }

    @Test
    void testGetPriceWithNegativePrice() {
        productInstance.setPrice(-10.99);
        assertEquals(-10.99, productInstance.getPrice());
    }
}