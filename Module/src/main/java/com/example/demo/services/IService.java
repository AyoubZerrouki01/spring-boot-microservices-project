package com.example.demo.services;

import com.example.demo.entities.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public interface IService {

    // Formateur
    Formateur saveFormateur(Formateur formateur);
    Optional<Formateur> getFormateurById(Long id);
    List<Formateur> getAllFormateurs();
    Formateur updateFormateur(Formateur formateur, Long id);
    void deleteFormateur(Long id);

    // Module
    EntityModule saveModule(EntityModule module);
    Optional<EntityModule> getModuleById(Long id);
    List<EntityModule> getAllModules();
    EntityModule updateModule(EntityModule module, Long id);
    void deleteModule(Long id);
    List<EntityModule> findByCriteria(Predicate<EntityModule> critere);
    Page<EntityModule> allModuleByPage(Pageable p);
    
    // Chapitre
    Chapitre saveChapitre(Chapitre chapitre);
    Optional<Chapitre> getChapitreById(Long id);
    List<Chapitre> getAllChapitres();
    Chapitre updateChapitre(Chapitre chapitre, Long id);
    void deleteChapitre(Long id);

    // Plan
    Plan savePlan(Plan plan);
    Optional<Plan> getPlanById(Long id);
    List<Plan> getAllPlans();
    Plan updatePlan(Plan plan, Long id);
    void deletePlan(Long id);

    // Activités
    Activity saveActivite(Activity activite);
    Optional<Activity> getActiviteById(Long id);
    List<Activity> getAllActivites();
    Activity updateActivite(Activity activite, Long id);
    void deleteActivite(Long id);

    // TdActivite
    TdActivity saveTdActivite(TdActivity tdActivite);
    Optional<TdActivity> getTdActiviteById(Long id);
    List<TdActivity> getAllTdActivites();
    TdActivity updateTdActivite(TdActivity tdActivite, Long id);
    void deleteTdActivite(Long id);

    // TpActivite
    TpActivity saveTpActivite(TpActivity tpActivite);
    Optional<TpActivity> getTpActiviteById(Long id);
    List<TpActivity> getAllTpActivites();
    TpActivity updateTpActivite(TpActivity tpActivite, Long id);
    void deleteTpActivite(Long id);
}