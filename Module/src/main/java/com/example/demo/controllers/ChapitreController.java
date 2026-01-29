package com.example.demo.controllers;

import com.example.demo.entities.Chapitre;
import com.example.demo.services.IService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chapitres")
@RequiredArgsConstructor
public class ChapitreController {

    private final IService service;

    @PostMapping
    public ResponseEntity<Chapitre> createChapitre(@RequestBody Chapitre chapitre) {
        Chapitre saved = service.saveChapitre(chapitre);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chapitre> getChapitreById(@PathVariable Long id) {
        return service.getChapitreById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Chapitre>> getAllChapitres() {
        return ResponseEntity.ok(service.getAllChapitres());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chapitre> updateChapitre(@PathVariable Long id, @RequestBody Chapitre chapitre) {
        try {
            Chapitre updated = service.updateChapitre(chapitre, id);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChapitre(@PathVariable Long id) {
        service.deleteChapitre(id);
        return ResponseEntity.noContent().build();
    }
}
