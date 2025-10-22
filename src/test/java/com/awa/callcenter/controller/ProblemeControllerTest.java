package com.awa.callcenter.controller;

import com.awa.callcenter.dto.ProblemeDTO;
import com.awa.callcenter.entity.Probleme;
import com.awa.callcenter.service.ProblemeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProblemeController.class)
public class ProblemeControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private ProblemeService problemeService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateProbleme() throws Exception {
        ProblemeDTO problemeDTO = new ProblemeDTO(null, "Problème de connexion", "En attente", 1L);
        when(problemeService.save(any(ProblemeDTO.class))).thenReturn(problemeDTO);

        mockMvc.perform(post("/api/problemes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(problemeDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Problème de connexion"));
    }

    @Test
    public void testGetAllProblemes() throws Exception {
        ProblemeDTO problemeDTO = new ProblemeDTO(1L, "Problème de connexion", "En attente", 1L);
        when(problemeService.findAll()).thenReturn(List.of(problemeDTO));

        mockMvc.perform(get("/api/problemes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].description").value("Problème de connexion"));
    }
}
