package com.awa.callcenter.service;

import com.awa.callcenter.dto.ClientDTO;
import com.awa.callcenter.entity.Client;
import com.awa.callcenter.mapper.ClientMapper;
import com.awa.callcenter.repository.ClientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)

public class ClientServiceTest {
    @Mock
    private ClientRepository clientRepository;
    @Mock
    private ClientMapper clientMapper;
    @InjectMocks
    private ClientService clientService;

    @Test
    public void testSaveClient() {
        ClientDTO clientDTO = new ClientDTO(null, "DIAKHATE", "Awa", "772095021", null);
        Client client = new Client(1L, "DIAKHATE", "Awa", "772095021", new ArrayList<>());

        when(clientMapper.toEntity(any(ClientDTO.class))).thenReturn(client);
        when(clientRepository.save(any(Client.class))).thenReturn(client);
        when(clientMapper.toDTO(any(Client.class))).thenReturn(clientDTO);

        ClientDTO result = clientService.save(clientDTO);
        assertNotNull(result);
        assertEquals("DIAKHATE", result.getNom());
    }

    @Test
    public void testFindById() {
        Client client = new Client(1L, "DIA", "Adama", "771463019", new ArrayList<>());
        ClientDTO clientDTO = new ClientDTO(1L, "DIA", "Adama", "771463019", null);

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(clientMapper.toDTO(any(Client.class))).thenReturn(clientDTO);

        ClientDTO result = clientService.findById(1L);
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
}
