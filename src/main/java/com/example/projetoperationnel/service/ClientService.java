package com.example.projetoperationnel.service;

import com.example.projetoperationnel.dto.CreateClientDTO;
import com.example.projetoperationnel.entity.Client;
import com.example.projetoperationnel.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client addClient(CreateClientDTO dto) {
        if (clientRepository.findByEmail(dto.email()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un client avec cet email existe déjà : " + dto.email());
        }
        Client client = new Client();
        client.setFirstname(dto.firstname());
        client.setLastname(dto.lastname());
        client.setEmail(dto.email());
        return clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Client introuvable : " + id));
    }
}
