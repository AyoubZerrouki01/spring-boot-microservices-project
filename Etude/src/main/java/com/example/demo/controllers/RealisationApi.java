package com.example.demo.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.Realisation;
import com.example.demo.services.IService;

@RestController
// Base path for the Etude service. When called through the gateway,
// the gateway is configured with StripPrefix=1 on "/etude/**", so a client
// can use: http://localhost:8888/etude/api/realisations
@RequestMapping("/api/realisations")
public class RealisationApi {

    private final IService service;

    public RealisationApi(IService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Realisation> add(@RequestBody Realisation r) {
        r = service.save(r);
        return new ResponseEntity<>(r, HttpStatus.CREATED);
    }

    @GetMapping("/etudiant/{ide}")
    public ResponseEntity<List<Realisation>> allRealisation(@PathVariable long ide) {
        return ResponseEntity.ok(service.getEtudiantRealisation(ide));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Realisation> getbyid(@PathVariable long id) {
        return ResponseEntity.ok(service.getById(id));
    }
}

