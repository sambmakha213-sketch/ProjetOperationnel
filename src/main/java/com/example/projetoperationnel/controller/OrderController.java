
package com.example.projetoperationnel.controller;

import com.example.projetoperationnel.dto.CreateOrderDTO;
import com.example.projetoperationnel.dto.OrderDetailsResponseDTO;
import com.example.projetoperationnel.entity.Order;
import com.example.projetoperationnel.service.OrderService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@RequestBody @Valid CreateOrderDTO dto) {
        return orderService.createOrder(dto);
    }

    @GetMapping
    public List<Order> findAll() {
        return orderService.findAll();
    }

    @GetMapping("/{id}")
    public Order findById(@PathVariable Long id) {
        return orderService.findById(id);
    }

    @GetMapping("/details")
    public List<OrderDetailsResponseDTO> findAllOrderDetails() {
        return orderService.findAllOrderDetails();
    }
}
