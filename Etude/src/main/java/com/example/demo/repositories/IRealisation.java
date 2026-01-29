package com.example.demo.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Realisation;

@Repository
public interface IRealisation extends JpaRepository<Realisation, Long> {

    List<Realisation> findByIdetudiant(long ide);

    List<Realisation> findByIdetudiantAndIdmodule(long ide, long idm);

    List<Realisation> findByIdetudiantAndDateBetween(long ide, LocalDate dd, LocalDate df);
}
