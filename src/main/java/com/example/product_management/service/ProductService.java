package com.example.product_management.service;

import com.example.product_management.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "Sản phẩm A", 100000.0));
        products.add(new Product(2L, "Sản phẩm B", 200000.0));
        products.add(new Product(3L, "Sản phẩm C", 300000.0));
    }

    public List<Product> getAllProducts() {
        return products;
    }
}
