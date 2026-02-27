package com.amazon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazon.repository.ProductRepository;
import com.amazon.entity.ProductEntity;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductEntity getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    public ProductEntity addProduct(ProductEntity product) {
        return productRepository.save(product);
    }
}