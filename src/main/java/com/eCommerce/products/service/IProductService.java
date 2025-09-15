package com.eCommerce.products.service;

import com.eCommerce.products.model.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {
    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    void createProduct(Product product);
    void updateProduct(Long id, Product productDetails);
    void deleteProduct(Long id);
}
