
package com.example.projetoperationnel.repository;

import com.example.projetoperationnel.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderDetails d LEFT JOIN FETCH d.product")
    List<Order> findAllWithDetails();

    @Query("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderDetails d LEFT JOIN FETCH d.product WHERE o.id = :id")
    Optional<Order> findByIdWithDetails(@Param("id") Long id);
}
