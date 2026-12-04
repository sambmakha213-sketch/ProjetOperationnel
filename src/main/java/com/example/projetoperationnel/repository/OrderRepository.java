package com.example.projetoperationnel.repository;

import com.example.projetoperationnel.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
