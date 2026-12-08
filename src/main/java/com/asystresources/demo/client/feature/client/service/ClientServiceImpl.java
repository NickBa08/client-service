package com.asystresources.demo.client.feature.client.service;

import com.asystresources.demo.client.feature.client.dto.ClientDto;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Données en mémoire pour l'exemple (pas de base de données).
 */
@Service
public class ClientServiceImpl implements ClientService {

    private final List<ClientDto> clients = List.of(
            new ClientDto(1L, "Jean Dupont", "jean@demo.bi"),
            new ClientDto(2L, "Marie Ndayishimiye", "marie@demo.bi"));

    @Override
    public List<ClientDto> findAll() {
        return clients;
    }

    @Override
    public ClientDto findById(Long id) {
        return clients.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
    }
}
