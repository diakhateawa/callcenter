package com.awa.callcenter.service;

import com.awa.callcenter.dto.ProblemeDTO;
import com.awa.callcenter.entity.Client;
import com.awa.callcenter.entity.Probleme;
import com.awa.callcenter.mapper.ProblemeMapper;
import com.awa.callcenter.repository.ClientRepository;
import com.awa.callcenter.repository.ProblemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProblemeService {
    @Autowired
    private ProblemeRepository problemeRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ProblemeMapper problemeMapper;

    public ProblemeDTO save(ProblemeDTO problemeDTO) {
        Client client = clientRepository.findById(problemeDTO.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        Probleme probleme = problemeMapper.toEntity(problemeDTO, client);
        probleme = problemeRepository.save(probleme);
        return problemeMapper.toDTO(probleme);
    }

    public ProblemeDTO findById(Long id) {
        Probleme probleme = problemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Probleme not found"));
        return problemeMapper.toDTO(probleme);
    }

    public List<ProblemeDTO> findAll() {
        return problemeRepository.findAll().stream()
                .map(problemeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ProblemeDTO updateProbleme(Long id, ProblemeDTO problemeDTO) {
        Probleme existingProbleme = problemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Probleme not found"));
        existingProbleme.setDescription(problemeDTO.getDescription());
        existingProbleme.setStatut(problemeDTO.getStatut());
        // Le clientId reste inchangé, géré par la relation existante
        Probleme updatedProbleme = problemeRepository.save(existingProbleme);
        return problemeMapper.toDTO(updatedProbleme);
    }

    public void deleteProbleme(Long id) {
        Probleme probleme = problemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Probleme not found"));
        problemeRepository.delete(probleme);
    }
}

