package com.example.product.model;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: ProductService.java
 * Package: com.example.product.model
 */


import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;

import java.util.List;

public class ProductService {

    private final ProductRepository repository =
            ProductRepository.getInstance();

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id);
    }

    public Product save(Product product) {

        validate(product);

        return repository.save(product);
    }

    public void delete(Long id) {
        repository.delete(id);
    }

    private void validate(Product product) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Product cannot be null"
            );
        }

        if (product.getName() == null ||
                product.getName().trim().length() == 0) {

            throw new IllegalArgumentException(
                    "Product name is required"
            );
        }

        if (product.getPrice() < 0) {

            throw new IllegalArgumentException(
                    "Product price cannot be negative"
            );
        }
    }
}