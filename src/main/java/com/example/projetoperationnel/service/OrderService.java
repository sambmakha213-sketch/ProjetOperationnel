
package com.example.projetoperationnel.service;

import com.example.projetoperationnel.dto.CreateOrderDTO;
import com.example.projetoperationnel.dto.CreateOrderItemDTO;
import com.example.projetoperationnel.dto.OrderDetailsResponseDTO;
import com.example.projetoperationnel.entity.Client;
import com.example.projetoperationnel.entity.Order;
import com.example.projetoperationnel.entity.OrderDetails;
import com.example.projetoperationnel.entity.Product;
import com.example.projetoperationnel.repository.ClientRepository;
import com.example.projetoperationnel.repository.OrderDetailsRepository;
import com.example.projetoperationnel.repository.OrderRepository;
import com.example.projetoperationnel.repository.ProductRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderDetailsRepository orderDetailsRepository,
            ClientRepository clientRepository,
            ProductRepository productRepository
    ) {
        this.orderRepository = orderRepository;
        this.orderDetailsRepository = orderDetailsRepository;
        this.clientRepository = clientRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order createOrder(CreateOrderDTO dto) {

        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client introuvable"
                ));

        Order order = new Order();
        order.setClient(client);
        order.setDate(LocalDate.now());

        order = orderRepository.save(order);

        for (CreateOrderItemDTO item : dto.items()) {

            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Produit introuvable"
                    ));

            OrderDetails detail = new OrderDetails();
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setPrix(product.getPrice());
            detail.setQuantite(item.quantity());

            orderDetailsRepository.save(detail);
        }

        return order;
    }

    @Transactional(readOnly = true)
    public List<Order> findAll() {
        return orderRepository.findAllWithDetails();
    }

    @Transactional(readOnly = true)
    public Order findById(Long id) {
        return orderRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Commande introuvable"
                ));
    }

    @Transactional(readOnly = true)
    public List<OrderDetailsResponseDTO> findAllOrderDetails() {

        List<OrderDetailsResponseDTO> result = new ArrayList<>();

        List<Order> orders = orderRepository.findAllWithDetails();

        for (Order order : orders) {

            for (OrderDetails detail : order.getOrderDetails()) {

                String clientName = order.getClient().getFirstname()
                        + " " + order.getClient().getLastname();

                String productName = detail.getProduct().getName();

                result.add(new OrderDetailsResponseDTO(
                        detail.getId(),
                        order.getId(),
                        clientName,
                        productName,
                        detail.getPrix(),
                        detail.getQuantite()
                ));
            }
        }

        return result;
    }
}
