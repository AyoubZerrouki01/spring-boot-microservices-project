package com.example.demo.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entities.Etudiant;
import com.example.demo.entities.Realisation;
import com.example.demo.repositories.IRealisation;

@Service
public class RealisationService implements IService {

    private final IRealisation repo;
    private final IEtudiantRest etudiantRest;

    public RealisationService(IRealisation repo, IEtudiantRest etudiantRest) {
        this.repo = repo;
        this.etudiantRest = etudiantRest;
    }

    @Override
    public Realisation save(Realisation r) {
        return repo.save(r);
    }

    @Override
    public List<Realisation> getEtudiantRealisation(long ide) {
        return repo.findByIdetudiant(ide);
    }

    @Override
    public Realisation getById(long id) {
        Realisation r = repo.findById(id).orElseThrow();

        Etudiant et = etudiantRest.findEtudiant(r.getIdetudiant());
        r.setEtudiant(et);

        return r;
    }

    @Override
    public List<Realisation> getEtudiantRealisation(long ide, String type) {
        // For now, we simply return all the realisations of the student and
        // ignore the "type" parameter, since there is no "type" field in
        // the Realisation entity or specific repository methods for it.
        // This avoids returning null and makes the service method usable.
        return repo.findByIdetudiant(ide);
    }

    @Override
    public List<Realisation> getEtudiantRealisationModule(long ide, long idm) {
        return repo.findByIdetudiantAndIdmodule(ide, idm);
    }

    @Override
    public List<Realisation> getEtudiantRealisationDate(long ide, LocalDate dd, LocalDate df) {
        return repo.findByIdetudiantAndDateBetween(ide, dd, df);
    }
}
