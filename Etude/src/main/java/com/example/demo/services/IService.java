package com.example.demo.services;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.entities.Realisation;

public interface IService {

    Realisation save(Realisation r);

    List<Realisation> getEtudiantRealisation(long ide);

    Realisation getById(long id);

    List<Realisation> getEtudiantRealisation(long ide, String type);

    List<Realisation> getEtudiantRealisationModule(long ide, long idm);

    List<Realisation> getEtudiantRealisationDate(long ide, LocalDate dd, LocalDate df);
}
