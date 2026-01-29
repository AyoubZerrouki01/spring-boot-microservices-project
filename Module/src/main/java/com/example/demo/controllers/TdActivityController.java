package com.example.demo.controllers;

import com.example.demo.entities.TdActivity;
import com.example.demo.services.IService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tdactivities")
@RequiredArgsConstructor
public class TdActivityController {

    private final IService service;

    @PostMapping
    public ResponseEntity<TdActivity> createTdActivity(@RequestBody TdActivity tdActivity) {
        TdActivity saved = service.saveTdActivite(tdActivity);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TdActivity> getTdActivityById(@PathVariable Long id) {
        return service.getTdActiviteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<TdActivity>> getAllTdActivities() {
        return ResponseEntity.ok(service.getAllTdActivites());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TdActivity> updateTdActivity(@PathVariable Long id, @RequestBody TdActivity tdActivity) {
        try {
            TdActivity updated = service.updateTdActivite(tdActivity, id);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTdActivity(@PathVariable Long id) {
        service.deleteTdActivite(id);
        return ResponseEntity.noContent().build();
    }
}
