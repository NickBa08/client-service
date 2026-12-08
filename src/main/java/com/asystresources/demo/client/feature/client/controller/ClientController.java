package com.asystresources.demo.client.feature.client.controller;

import com.asystresources.demo.common.response.ApiResponse;
import com.asystresources.demo.client.feature.client.dto.ClientDto;
import com.asystresources.demo.client.feature.client.service.ClientService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public ApiResponse<List<ClientDto>> findAll() {
        return ApiResponse.ok(clientService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<ClientDto> findById(@PathVariable Long id) {
        ClientDto client = clientService.findById(id);
        return client == null ? ApiResponse.notFound("Client " + id + " introuvable") : ApiResponse.ok(client);
    }
}
