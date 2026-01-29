package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entities.Etudiant;
import com.example.demo.repositories.IEtudiantRepository;

@Service
public class EtudiantService implements IEtudiant {

    private final IEtudiantRepository repo;

    public EtudiantService(IEtudiantRepository repo) {
        this.repo = repo;
    }

    @Override
    public Etudiant save(Etudiant e) {
        return repo.save(e);
    }

    @Override
    public List<Etudiant> findAll() {
        return repo.findAll();
    }

    @Override
    public Etudiant findById(long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec id = " + id));
    }

    @Override
    public void deleteById(long id) {
        repo.deleteById(id);
    }
}
