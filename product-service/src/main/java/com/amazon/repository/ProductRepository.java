package com.amazon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amazon.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
}