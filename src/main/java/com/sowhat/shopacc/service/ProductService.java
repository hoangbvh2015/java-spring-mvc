package com.sowhat.shopacc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sowhat.shopacc.domain.Product;
import com.sowhat.shopacc.repository.ProductRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getProductById(long id) {
        return this.productRepository.findById(id);
    }

    public List<Product> getAllProducts() {
        return this.productRepository.findAll();
    }

    public Product upsertProduct(Product product) {
        return this.productRepository.save(product);
    }

    public Product getRequiredProductById(Long productId) {
        Product product = getProductById(productId);
        if (product == null) {
            throw new EntityNotFoundException("Product not found: " + productId);
        }
        return product;
    }
}
