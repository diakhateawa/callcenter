package com.awa.callcenter.mapper;

import com.awa.callcenter.dto.ClientDTO;
import com.awa.callcenter.dto.ProblemeDTO;
import com.awa.callcenter.entity.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ClientMapper {
    @Autowired
    private ProblemeMapper problemeMapper;

    public ClientDTO toDTO(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setPrenom(client.getPrenom());
        dto.setTelephone(client.getTelephone());
        if (client.getProblemes() != null) {
            List<ProblemeDTO> problemeDTOs = client.getProblemes().stream()
                    .map(problemeMapper::toDTO)
                    .collect(Collectors.toList());
            dto.setProblemes(problemeDTOs);
        } else {
            dto.setProblemes(new ArrayList<>());
        }
        return dto;
    }

    public Client toEntity(ClientDTO dto) {
        Client client = new Client(dto.getNom(), dto.getPrenom(), dto.getTelephone());
        client.setId(dto.getId());
        return client;
    }

}