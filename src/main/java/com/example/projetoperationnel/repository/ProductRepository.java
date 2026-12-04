package com.example.projetoperationnel.repository;

import com.example.projetoperationnel.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}
