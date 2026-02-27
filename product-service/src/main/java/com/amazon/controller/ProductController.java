package com.amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amazon.service.ProductService;
import com.amazon.entity.ProductEntity;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/{id}")
    public ProductEntity getProduct(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @PostMapping
    public ProductEntity addProduct(@RequestBody ProductEntity product) {
        return service.addProduct(product);
    }
}