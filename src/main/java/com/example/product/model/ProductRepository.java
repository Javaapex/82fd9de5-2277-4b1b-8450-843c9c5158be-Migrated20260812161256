package com.example.product.model;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: ProductRepository.java
 * Package: com.example.product.model
 */


import com.example.product.model.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

public class ProductRepository {

    private static final ProductRepository INSTANCE =
            new ProductRepository();

    private final ConcurrentMap<Long, Product> products =
            new ConcurrentHashMap<Long, Product>();

    private final AtomicLong sequence =
            new AtomicLong(0);

    private ProductRepository() {

        save(new Product(
                null,
                "Laptop",
                "Business laptop",
                899.99
        ));

        save(new Product(
                null,
                "Keyboard",
                "Mechanical keyboard",
                79.99
        ));

        save(new Product(
                null,
                "Mouse",
                "Wireless mouse",
                39.99
        ));
    }

    public static ProductRepository getInstance() {
        return INSTANCE;
    }

    public List<Product> findAll() {

        List<Product> result =
                new ArrayList<Product>(products.values());

        Collections.sort(
                result,
                new Comparator<Product>() {

                    @Override
                    public int compare(
                            Product p1,
                            Product p2) {

                        return p1.getId().compareTo(
                                p2.getId()
                        );
                    }
                }
        );

        return result;
    }

    public Product findById(Long id) {
        return products.get(id);
    }

    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(
                    sequence.incrementAndGet()
            );
        }

        products.put(
                product.getId(),
                product
        );

        return product;
    }

    public void delete(Long id) {
        products.remove(id);
    }
}