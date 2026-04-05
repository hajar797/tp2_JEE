package com.example.demo.service;

import com.example.demo.entities.Product;

import java.util.List;

public interface ProductService {

    Product save(Product product);

    List<Product> getAllProducts();

    Product getProduct(Long id);

    List<Product> searchProducts(String keyword);

    Product updateProduct(Product product);

    void deleteProduct(Long id);
}