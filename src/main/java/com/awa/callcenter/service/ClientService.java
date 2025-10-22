package com.awa.callcenter.service;


import com.awa.callcenter.dto.ClientDTO;
import com.awa.callcenter.dto.ProblemeDTO;
import com.awa.callcenter.entity.Client;
import com.awa.callcenter.mapper.ClientMapper;
import com.awa.callcenter.mapper.ProblemeMapper;
import com.awa.callcenter.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ClientMapper clientMapper;
    @Autowired
    private ProblemeMapper problemeMapper;
    public ClientDTO save(ClientDTO clientDTO) {
        Client client = clientMapper.toEntity(clientDTO);
        client = clientRepository.save(client);
        return clientMapper.toDTO(client);
    }

    public ClientDTO findById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        return clientMapper.toDTO(client);
    }

    public List<ClientDTO> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ClientDTO updateClient(Long id, ClientDTO clientDTO) {
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        existingClient.setNom(clientDTO.getNom());
        existingClient.setPrenom(clientDTO.getPrenom());
        existingClient.setTelephone(clientDTO.getTelephone());
        // Ne pas réinitialiser problemes, ils sont gérés par JPA
        Client updatedClient = clientRepository.save(existingClient);
        return clientMapper.toDTO(updatedClient);
    }

    public void deleteClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        clientRepository.delete(client); // Supprime le client et ses problèmes (cascade)
    }

    /**
     * Récupère uniquement les problèmes d'un client spécifique
     */
    public List<ProblemeDTO> findProblemesByClientId(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        return client.getProblemes().stream()
                .map(problemeMapper::toDTO)
                .collect(Collectors.toList());
    }
}

