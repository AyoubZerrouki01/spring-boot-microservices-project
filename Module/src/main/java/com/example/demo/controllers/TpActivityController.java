package com.example.demo.controllers;

import com.example.demo.entities.TpActivity;
import com.example.demo.services.IService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tpactivities")
@RequiredArgsConstructor
public class TpActivityController {

    private final IService service;

    @PostMapping
    public ResponseEntity<TpActivity> createTpActivity(@RequestBody TpActivity tpActivity) {
        TpActivity saved = service.saveTpActivite(tpActivity);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TpActivity> getTpActivityById(@PathVariable Long id) {
        return service.getTpActiviteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<TpActivity>> getAllTpActivities() {
        return ResponseEntity.ok(service.getAllTpActivites());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TpActivity> updateTpActivity(@PathVariable Long id, @RequestBody TpActivity tpActivity) {
        try {
            TpActivity updated = service.updateTpActivite(tpActivity, id);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTpActivity(@PathVariable Long id) {
        service.deleteTpActivite(id);
        return ResponseEntity.noContent().build();
    }
}
