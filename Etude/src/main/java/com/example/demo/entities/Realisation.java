package com.example.demo.entities;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
public class Realisation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private Long idetudiant;
    private Long idmodule;

    @Transient
    private Etudiant etudiant;

    @Transient
    private Module module;

    // 🔹 Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getIdetudiant() {
        return idetudiant;
    }

    public void setIdetudiant(Long idetudiant) {
        this.idetudiant = idetudiant;
    }

    public Long getIdmodule() {
        return idmodule;
    }

    public void setIdmodule(Long idmodule) {
        this.idmodule = idmodule;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }
}
