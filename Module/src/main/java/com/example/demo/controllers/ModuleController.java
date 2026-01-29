package com.example.demo.controllers;

import com.example.demo.entities.EntityModule;
import com.example.demo.services.IService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
@RequiredArgsConstructor
public class ModuleController {

    private final IService service;

    @PostMapping
    public ResponseEntity<EntityModule> createModule(@RequestBody EntityModule module) {
        EntityModule saved = service.saveModule(module);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModule> getModuleById(@PathVariable Long id) {
        return service.getModuleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<EntityModule>> getAllModules() {
        return ResponseEntity.ok(service.getAllModules());
    }

    @GetMapping("/page")
    public ResponseEntity<Page<EntityModule>> getModulesPage(Pageable pageable) {
        Page<EntityModule> page = service.allModuleByPage(pageable);
        return ResponseEntity.ok(page);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModule> updateModule(@PathVariable Long id, @RequestBody EntityModule module) {
        try {
            EntityModule updated = service.updateModule(module, id);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModule(@PathVariable Long id) {
        service.deleteModule(id);
        return ResponseEntity.noContent().build();
    }
}
