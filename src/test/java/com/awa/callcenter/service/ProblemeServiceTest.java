package com.awa.callcenter.service;


import com.awa.callcenter.dto.ProblemeDTO;
import com.awa.callcenter.entity.Client;
import com.awa.callcenter.entity.Probleme;
import com.awa.callcenter.mapper.ProblemeMapper;
import com.awa.callcenter.repository.ClientRepository;
import com.awa.callcenter.repository.ProblemeRepository;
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

public class ProblemeServiceTest {

    @Mock
    private ProblemeRepository problemeRepository;
    @Mock
    private ClientRepository clientRepository;
    @Mock
    private ProblemeMapper problemeMapper;
    @InjectMocks
    private ProblemeService problemeService;

    @Test
    public void testSaveProbleme() {
        Client client = new Client(1L, "DIA", "Adama", "771463019", new ArrayList<>());
        ProblemeDTO problemeDTO = new ProblemeDTO(null, "Problème de connexion", "En attente", 1L);
        Probleme probleme = new Probleme(null, "Problème de connexion", "En attente", client);
        probleme.setId(1L);

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(problemeMapper.toEntity(any(ProblemeDTO.class), any(Client.class))).thenReturn(probleme);
        when(problemeRepository.save(any(Probleme.class))).thenReturn(probleme);
        when(problemeMapper.toDTO(any(Probleme.class))).thenReturn(problemeDTO);

        ProblemeDTO result = problemeService.save(problemeDTO);
        assertNotNull(result);
        assertEquals("Problème de connexion", result.getDescription());
    }

    @Test
    public void testFindById() {
        Client client = new Client(1L, "DIA", "Adama", "771463019", new ArrayList<>());
        Probleme probleme = new Probleme(1L, "Problème de connexion", "En attente", client);
        ProblemeDTO problemeDTO = new ProblemeDTO(1L, "Problème de connexion", "En attente", 1L);

        when(problemeRepository.findById(1L)).thenReturn(Optional.of(probleme));
        when(problemeMapper.toDTO(any(Probleme.class))).thenReturn(problemeDTO);

        ProblemeDTO result = problemeService.findById(1L);
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
}