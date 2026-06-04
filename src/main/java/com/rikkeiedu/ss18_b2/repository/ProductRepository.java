package com.rikkeiedu.ss18_b2.repository;

import com.rikkeiedu.ss18_b2.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}