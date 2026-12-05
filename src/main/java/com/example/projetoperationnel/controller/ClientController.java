package com.example.projetoperationnel.controller;

import com.example.projetoperationnel.dto.CreateClientDTO;
import com.example.projetoperationnel.entity.Client;
import com.example.projetoperationnel.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {
    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public Client createClient(@RequestBody @Valid CreateClientDTO dto) {
        return clientService.addClient(dto);
    }

    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        return clientService.findById(id);
    }
}
