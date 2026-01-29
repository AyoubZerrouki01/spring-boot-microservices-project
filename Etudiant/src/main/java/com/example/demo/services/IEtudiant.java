package com.example.demo.services;

import java.util.List;
import com.example.demo.entities.Etudiant;

public interface IEtudiant {

    Etudiant save(Etudiant e);
    List<Etudiant> findAll();
    Etudiant findById(long id);
    void deleteById(long id);
}
