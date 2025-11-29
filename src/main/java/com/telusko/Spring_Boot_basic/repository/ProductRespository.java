package com.telusko.Spring_Boot_basic.repository;

import com.telusko.Spring_Boot_basic.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRespository extends JpaRepository<Product, Integer> {
}
