package com.sowhat.shopacc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sowhat.shopacc.domain.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Product findById(long id);
}
