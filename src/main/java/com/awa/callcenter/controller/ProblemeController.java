package com.awa.callcenter.controller;


import com.awa.callcenter.dto.ProblemeDTO;
import com.awa.callcenter.entity.Probleme;
import com.awa.callcenter.mapper.ProblemeMapper;
import com.awa.callcenter.service.ProblemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/problemes")
public class ProblemeController {
    @Autowired
    private ProblemeService problemeService;

    @PostMapping
    public ResponseEntity<ProblemeDTO> create(@RequestBody ProblemeDTO problemeDTO) {
        return ResponseEntity.ok(problemeService.save(problemeDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProblemeDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(problemeService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProblemeDTO>> getAll() {
        return ResponseEntity.ok(problemeService.findAll());
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProblemeDTO> updateProbleme(@PathVariable Long id, @RequestBody ProblemeDTO problemeDTO) {
        try {
            ProblemeDTO updatedProblemeDTO = problemeService.updateProbleme(id, problemeDTO);
            return ResponseEntity.ok(updatedProblemeDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProbleme(@PathVariable Long id) {
        try {
            problemeService.deleteProbleme(id);
            return ResponseEntity.noContent().build(); // Statut 204
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
