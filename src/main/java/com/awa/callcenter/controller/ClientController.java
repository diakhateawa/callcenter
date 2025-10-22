package com.awa.callcenter.controller;

import com.awa.callcenter.dto.ClientDTO;
import com.awa.callcenter.dto.ProblemeDTO;
import com.awa.callcenter.entity.Client;
import com.awa.callcenter.mapper.ClientMapper;
import com.awa.callcenter.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")

public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientDTO> create(@RequestBody ClientDTO clientDTO) {
        return ResponseEntity.ok(clientService.save(clientDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientDTO> updateClient(@PathVariable Long id, @RequestBody ClientDTO clientDTO) {
        try {
            ClientDTO updatedClientDTO = clientService.updateClient(id, clientDTO);
            return ResponseEntity.ok(updatedClientDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        try {
            clientService.deleteClient(id); // Assurez-vous que cette méthode existe dans ClientService
            return ResponseEntity.noContent().build(); // Statut 204
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Récupère uniquement les problèmes d'un client spécifique
     */
    @GetMapping("/{id}/problemes")
    public ResponseEntity<List<ProblemeDTO>> getProblemesByClientId(@PathVariable Long id) {
        try {
            List<ProblemeDTO> problemes = clientService.findProblemesByClientId(id);
            return ResponseEntity.ok(problemes);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).build();
        }
    }
}