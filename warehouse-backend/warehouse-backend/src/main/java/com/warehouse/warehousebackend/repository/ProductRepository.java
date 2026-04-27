package com.warehouse.warehousebackend.repository;

import com.warehouse.warehousebackend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}