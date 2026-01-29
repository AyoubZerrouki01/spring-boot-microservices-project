package com.example.demo.services;

import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceImpl implements IService {

    private final FormateurRepository formateurRepository;
    private final ModuleRepository moduleRepository;
    private final ChapitreRepository chapitreRepository;
    private final PlanRepository planRepository;
    private final ActivityRepository activiteRepository;
    private final TdActivityRepository tdActiviteRepository;
    private final TpActivityRepository tpActiviteRepository;

    // ---- Formateur ----
    @Override
    public Formateur saveFormateur(Formateur formateur) {
        return formateurRepository.save(formateur);
    }

    @Override
    public Optional<Formateur> getFormateurById(Long id) {
        return formateurRepository.findById(id);
    }

    @Override
    public List<Formateur> getAllFormateurs() {
        return formateurRepository.findAll();
    }

    @Override
    public Formateur updateFormateur(Formateur formateur, Long id) {
        Optional<Formateur> existingFormateur = formateurRepository.findById(id);
        if (existingFormateur.isPresent()) {
            Formateur formateurToUpdate = existingFormateur.get();
            formateurToUpdate.setNom(formateur.getNom());
            formateurToUpdate.setPrenom(formateur.getPrenom());
            formateurToUpdate.setEmail(formateur.getEmail());
            return formateurRepository.save(formateurToUpdate);
        }
        throw new RuntimeException("Formateur non trouvé avec l'id: " + id);
    }

    @Override
    public void deleteFormateur(Long id) {
        formateurRepository.deleteById(id);
    }

    // ---- Module (EntityModule) ----
    @Override
    public EntityModule saveModule(EntityModule module) {
        return moduleRepository.save(module);
    }

    @Override
    public Optional<EntityModule> getModuleById(Long id) {
        return moduleRepository.findById(id);
    }

    @Override
    public List<EntityModule> getAllModules() {
        return moduleRepository.findAll();
    }

    @Override
    public EntityModule updateModule(EntityModule module, Long id) {
        Optional<EntityModule> existingModule = moduleRepository.findById(id);
        if (existingModule.isPresent()) {
            EntityModule moduleToUpdate = existingModule.get();
            moduleToUpdate.setName(module.getName());
            moduleToUpdate.setFormateur(module.getFormateur());
            return moduleRepository.save(moduleToUpdate);
        }
        throw new RuntimeException("Module non trouvé avec l'id: " + id);
    }
    
    @Override
    public List<EntityModule> findByCriteria(Predicate<EntityModule> critere) {
        List<EntityModule> allModules = moduleRepository.findAll();
        return allModules.stream()
                .filter(critere)
                .collect(Collectors.toList());
    }

    @Override
    public Page<EntityModule> allModuleByPage(Pageable p) {
        return moduleRepository.findAll(p);
    }

    @Override
    public void deleteModule(Long id) {
        moduleRepository.deleteById(id);
    }

    // ---- Chapitre ----
    @Override
    public Chapitre saveChapitre(Chapitre chapitre) {
        return chapitreRepository.save(chapitre);
    }

    @Override
    public Optional<Chapitre> getChapitreById(Long id) {
        return chapitreRepository.findById(id);
    }

    @Override
    public List<Chapitre> getAllChapitres() {
        return chapitreRepository.findAll();
    }

    @Override
    public Chapitre updateChapitre(Chapitre chapitre, Long id) {
        Optional<Chapitre> existingChapitre = chapitreRepository.findById(id);
        if (existingChapitre.isPresent()) {
            Chapitre chapitreToUpdate = existingChapitre.get();
            chapitreToUpdate.setTitre(chapitre.getTitre());
            chapitreToUpdate.setParties(chapitre.getParties());
            chapitreToUpdate.setModule(chapitre.getModule());
            chapitreToUpdate.setPlan(chapitre.getPlan());
            return chapitreRepository.save(chapitreToUpdate);
        }
        throw new RuntimeException("Chapitre non trouvé avec l'id: " + id);
    }

    @Override
    public void deleteChapitre(Long id) {
        chapitreRepository.deleteById(id);
    }

    // ---- Plan ----
    @Override
    public Plan savePlan(Plan plan) {
        return planRepository.save(plan);
    }

    @Override
    public Optional<Plan> getPlanById(Long id) {
        return planRepository.findById(id);
    }

    @Override
    public List<Plan> getAllPlans() {
        return planRepository.findAll();
    }

    @Override
    public Plan updatePlan(Plan plan, Long id) {
        Optional<Plan> existingPlan = planRepository.findById(id);
        if (existingPlan.isPresent()) {
            Plan planToUpdate = existingPlan.get();
            planToUpdate.setModule(plan.getModule());
            return planRepository.save(planToUpdate);
        }
        throw new RuntimeException("Plan non trouvé avec l'id: " + id);
    }

    @Override
    public void deletePlan(Long id) {
        planRepository.deleteById(id);
    }

    // ---- Activité (abstraite) ----
    @Override
    public Activity saveActivite(Activity activite) {
        return activiteRepository.save(activite);
    }

    @Override
    public Optional<Activity> getActiviteById(Long id) {
        return activiteRepository.findById(id);
    }

    @Override
    public List<Activity> getAllActivites() {
        return activiteRepository.findAll();
    }

    @Override
    public Activity updateActivite(Activity activite, Long id) {
        Optional<Activity> existingActivite = activiteRepository.findById(id);
        if (existingActivite.isPresent()) {
            Activity activiteToUpdate = existingActivite.get();
            activiteToUpdate.setTitre(activite.getTitre());
            activiteToUpdate.setContenu(activite.getContenu());
            activiteToUpdate.setChapitre(activite.getChapitre());
            return activiteRepository.save(activiteToUpdate);
        }
        throw new RuntimeException("Activité non trouvée avec l'id: " + id);
    }

    @Override
    public void deleteActivite(Long id) {
        activiteRepository.deleteById(id);
    }

    // ---- TD ----
    @Override
    public TdActivity saveTdActivite(TdActivity tdActivite) {
        return tdActiviteRepository.save(tdActivite);
    }

    @Override
    public Optional<TdActivity> getTdActiviteById(Long id) {
        return tdActiviteRepository.findById(id);
    }

    @Override
    public List<TdActivity> getAllTdActivites() {
        return tdActiviteRepository.findAll();
    }

    @Override
    public TdActivity updateTdActivite(TdActivity tdActivite, Long id) {
        Optional<TdActivity> existingTd = tdActiviteRepository.findById(id);
        if (existingTd.isPresent()) {
            TdActivity tdToUpdate = existingTd.get();
            tdToUpdate.setTitre(tdActivite.getTitre());
            tdToUpdate.setContenu(tdActivite.getContenu());
            tdToUpdate.setChapitre(tdActivite.getChapitre());
            tdToUpdate.setSolution(tdActivite.getSolution());
            tdToUpdate.setDuree(tdActivite.getDuree());
            return tdActiviteRepository.save(tdToUpdate);
        }
        throw new RuntimeException("TD Activité non trouvée avec l'id: " + id);
    }

    @Override
    public void deleteTdActivite(Long id) {
        tdActiviteRepository.deleteById(id);
    }

    // ---- TP ----
    @Override
    public TpActivity saveTpActivite(TpActivity tpActivite) {
        return tpActiviteRepository.save(tpActivite);
    }

    @Override
    public Optional<TpActivity> getTpActiviteById(Long id) {
        return tpActiviteRepository.findById(id);
    }

    @Override
    public List<TpActivity> getAllTpActivites() {
        return tpActiviteRepository.findAll();
    }

    @Override
    public TpActivity updateTpActivite(TpActivity tpActivite, Long id) {
        Optional<TpActivity> existingTp = tpActiviteRepository.findById(id);
        if (existingTp.isPresent()) {
            TpActivity tpToUpdate = existingTp.get();
            tpToUpdate.setTitre(tpActivite.getTitre());
            tpToUpdate.setContenu(tpActivite.getContenu());
            tpToUpdate.setChapitre(tpActivite.getChapitre());
            tpToUpdate.setMateriel(tpActivite.getMateriel());
            tpToUpdate.setConsignesSecurite(tpActivite.getConsignesSecurite());
            tpToUpdate.setDuree(tpActivite.getDuree());
            return tpActiviteRepository.save(tpToUpdate);
        }
        throw new RuntimeException("TP Activité non trouvée avec l'id: " + id);
    }

    @Override
    public void deleteTpActivite(Long id) {
        tpActiviteRepository.deleteById(id);
    }
}