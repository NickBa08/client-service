package com.asystresources.demo.client.feature.client.service;

import com.asystresources.demo.client.feature.client.dto.ClientDto;
import java.util.List;

public interface ClientService {

    List<ClientDto> findAll();

    ClientDto findById(Long id);
}
