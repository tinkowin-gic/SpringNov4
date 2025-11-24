package com.my.test4.services;

import java.util.Arrays;
import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.my.test4.model.Product;

@Service
public class ProductService {

    @Cacheable("expensiveOperation")
    public String getExpensiveResult(int id) {
        System.out.println(">>> Running heavy operation for ID: " + id);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        return "Result for " + id;
    }

     public List<Product> getAllProducts() {
        return Arrays.asList(
            new Product(1L, "Laptop"),
            new Product(2L, "Phone"),
            new Product(3L, "Tablet")
        );
    }
}
