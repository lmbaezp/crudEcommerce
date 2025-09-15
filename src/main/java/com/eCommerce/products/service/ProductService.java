package com.eCommerce.products.service;

import com.eCommerce.products.model.Product;
import com.eCommerce.products.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ProductService implements IProductService {

    private IProductRepository iProductRepository;

    @Autowired
    public ProductService(IProductRepository iProductRepository) {
        this.iProductRepository = iProductRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return iProductRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return iProductRepository.findById(id);
    }

    @Override
    public void createProduct(Product product) {
        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        } else {
            if (iProductRepository.existsByName(product.getName())) {
                throw new IllegalArgumentException("Ya existe un producto con el nombre: " + product.getName());
            }
        }
        if (product.getDescription() == null || product.getDescription().isBlank()) {
            throw new IllegalArgumentException("La descripción del producto no puede estar vacío");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("El precio del producto es obligatorio");
        }
        if (product.getStock() <= 0) {
            throw new IllegalArgumentException("El stock del producto es obligatorio");
        }
        iProductRepository.save(product);
    }

    @Override
    public void updateProduct(Long id, Product productDetails) {
        Optional<Product> productDB = getProductById(id);

        if (productDB.isEmpty()) {
            throw new NoSuchElementException("No se encontró el producto con id " + id);
        }

        Product existente = productDB.get();

        if ((productDetails.getName() == null || productDetails.getName().isBlank()) &&
                (productDetails.getDescription() == null || productDetails.getDescription().isBlank()) &&
                productDetails.getPrice() == 0 && productDetails.getStock() == 0) {
            throw new IllegalArgumentException("No se modificó ninguna infrmacion del producto");
        }
        if (productDetails.getPrice() <= 0 || productDetails.getStock() <= 0) {
            throw new IllegalArgumentException("Ni el precio ni el stock pueden tener valor 0");
        }
        if (productDetails.getName() != null) {
            existente.setName(productDetails.getName());
        }
        if (productDetails.getDescription() != null) {
            existente.setDescription(productDetails.getDescription());
        }
        if (productDetails.getPrice() > 0) {
            existente.setPrice(productDetails.getPrice());
        }
        if (productDetails.getStock() > 0) {
            existente.setStock(productDetails.getStock());
        }

        iProductRepository.save(existente);
    }

    @Override
    public void deleteProduct(Long id) {
        Optional<Product> product = getProductById(id);

        if (product.isEmpty()) {
            throw new NoSuchElementException("No se encontró el producto con id " + id);
        }
        iProductRepository.deleteById(id);
    }
}
