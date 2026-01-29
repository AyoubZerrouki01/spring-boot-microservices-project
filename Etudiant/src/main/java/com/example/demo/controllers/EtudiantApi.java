package com.example.demo.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.Etudiant;
import com.example.demo.services.IEtudiant;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantApi {

    private final IEtudiant service;

    public EtudiantApi(IEtudiant service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Etudiant> add(@RequestBody Etudiant e) {
        Etudiant saved = service.save(e);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Etudiant>> getAll() {
        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getById(@PathVariable long id) {
        Etudiant e = service.findById(id);
        return new ResponseEntity<>(e, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
