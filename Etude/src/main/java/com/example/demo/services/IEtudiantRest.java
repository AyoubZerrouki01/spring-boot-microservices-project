package com.example.demo.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entities.Etudiant;

// The URL is externalised so it works both locally and in Docker.
// - En local: valeur par défaut "http://localhost:8083"
// - En Docker: surcharge via variable d'env ETUDIANT_SERVICE_URL (voir docker-compose.yml)
@FeignClient(name = "etudiant-service", url = "${etudiant.service.url:http://localhost:8083}")
public interface IEtudiantRest {

    @GetMapping("/api/etudiants/{ide}")
    Etudiant findEtudiant(@PathVariable("ide") long ide);
}
