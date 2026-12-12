package com.sowhat.shopacc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sowhat.shopacc.domain.Product;
import com.sowhat.shopacc.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final UploadService uploadService;

    public ProductService(ProductRepository productRepository, UploadService uploadService) {
        this.productRepository = productRepository;
        this.uploadService = uploadService;
    }

    public Product geProductById(long id) {
        return this.productRepository.findById(id);
    }
    public List<Product> getAllProduct(){
        return this.productRepository.findAll();
    }
    public Product addProduct(Product product) {
        return this.productRepository.save(product);
    }
}
