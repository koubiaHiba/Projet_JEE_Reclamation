package com.universite.reclamation.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.universite.reclamation.model.ChefDepartement;
import com.universite.reclamation.model.Enseignant;
import com.universite.reclamation.model.Etudiant;
import com.universite.reclamation.model.Reclamation;
import com.universite.reclamation.model.Reponse;
import com.universite.reclamation.repository.CategorieRepository;
import com.universite.reclamation.repository.ChefDepartementRepository;
import com.universite.reclamation.repository.DepartementRepository;
import com.universite.reclamation.repository.ReclamationRepository;
import com.universite.reclamation.repository.UserRepository;
import com.universite.reclamation.util.Statut;

@Service
@Transactional
public class ReclamationService {

    private final ReclamationRepository reclamationRepository;
    private final UserRepository userRepository;
    private final CategorieRepository categorieRepository;
    private final DepartementRepository departementRepository;
    private final ChefDepartementRepository chefDepartementRepository;

    public ReclamationService(ReclamationRepository reclamationRepository,
                              UserRepository userRepository,
                              CategorieRepository categorieRepository,
                              DepartementRepository departementRepository,
                              ChefDepartementRepository chefDepartementRepository) {
        this.reclamationRepository = reclamationRepository;
        this.userRepository = userRepository;
        this.categorieRepository = categorieRepository;
        this.departementRepository = departementRepository;
        this.chefDepartementRepository = chefDepartementRepository;
    }

    public List<Reclamation> findAll() {
        return reclamationRepository.findAll();
    }
    
    public Reclamation findById(Long id) {
        return reclamationRepository.findById(id).orElse(null);
    }
    
    public Reclamation save(Reclamation reclamation) {
        return reclamationRepository.save(reclamation);
    }

    public long countTotal() {
        return reclamationRepository.count();
    }
    
    public long countByStatut(Statut statut) {
        return reclamationRepository.countByStatut(statut);
    }
    
    public List<Object[]> countByCategorie() {
        return reclamationRepository.countByCategorie();
    }

    public List<Reclamation> getReclamationsByEtudiant(Long etudiantId) {
        return reclamationRepository.findByEtudiantId(etudiantId);
    }
    
    public List<Reclamation> getReclamationsByEnseignant(Long enseignantId) {
        return reclamationRepository.findByEnseignantId(enseignantId);
    }
    
    public List<Reclamation> getReclamationsByChef(Long chefId) {
        return reclamationRepository.findByChefDepartementId(chefId);
    }
    
    public List<Reclamation> getReclamationsByStatut(Statut statut) {
        return reclamationRepository.findByStatut(statut);
    }

    public Reclamation createReclamation(Reclamation reclamation, Long etudiantId) {
        Etudiant etudiant = (Etudiant) userRepository.findById(etudiantId).orElse(null);
        reclamation.setEtudiant(etudiant);
        reclamation.setDateDepot(LocalDateTime.now());
        reclamation.setDateMiseAJour(LocalDateTime.now());
        if (reclamation.getStatut() == null) {
            reclamation.setStatut(Statut.EN_ATTENTE);
        }
        if (reclamation.getReference() == null || reclamation.getReference().isBlank()) {
            reclamation.setReference(genererReference());
        }
        return reclamationRepository.save(reclamation);
    }

    private String genererReference() {
        String reference;
        do {
            String annee = String.valueOf(LocalDateTime.now().getYear());
            String suffixe = java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            reference = "REC-" + annee + "-" + suffixe;
        } while (reclamationRepository.existsByReference(reference));
        return reference;
    }
    
    public Reclamation repondreReclamation(Long id, String reponseContenu, Long enseignantId) {
        Reclamation reclamation = findById(id);
        if (reclamation != null) {
            reclamation.setStatut(Statut.EN_TRAITEMENT);
            Reponse reponse = new Reponse();
            reponse.setContenu(reponseContenu);
            reponse.setReclamation(reclamation);
            Enseignant enseignant = (Enseignant) userRepository.findById(enseignantId).orElse(null);
            reponse.setEnseignant(enseignant);
            reclamation.getReponses().add(reponse);
            reclamation.setDateMiseAJour(LocalDateTime.now());
            return reclamationRepository.save(reclamation);
        }
        return null;
    }
    
    public Reclamation affecterReclamation(Long id, Long enseignantId) {
        Reclamation reclamation = findById(id);
        if (reclamation != null) {
            Enseignant enseignant = (Enseignant) userRepository.findById(enseignantId).orElse(null);
            reclamation.setEnseignantAffecte(enseignant);
            reclamation.setStatut(Statut.AFFECTEE);
            reclamation.setDateMiseAJour(LocalDateTime.now());

            // Renseigne le chef de département correspondant au département de l'enseignant,
            // sinon getReclamationsByChef() ne retournera jamais rien pour ce dossier.
            if (enseignant != null && enseignant.getDepartement() != null) {
                chefDepartementRepository.findByDepartement(enseignant.getDepartement())
                        .ifPresent(reclamation::setChefDepartement);
            }

            return reclamationRepository.save(reclamation);
        }
        return null;
    }
    
    public Reclamation validerReclamation(Long id) {
        Reclamation reclamation = findById(id);
        if (reclamation != null) {
            reclamation.setStatut(Statut.VALIDEE);
            reclamation.setDateMiseAJour(LocalDateTime.now());
            return reclamationRepository.save(reclamation);
        }
        return null;
    }
    
    public Reclamation rejeterReclamation(Long id, String motif) {
        Reclamation reclamation = findById(id);
        if (reclamation != null) {
            reclamation.setStatut(Statut.REJETEE);
            reclamation.setMotifRejet(motif);
            reclamation.setDateMiseAJour(LocalDateTime.now());
            return reclamationRepository.save(reclamation);
        }
        return null;
    }
    
    public Reclamation cloturerReclamation(Long id) {
        Reclamation reclamation = findById(id);
        if (reclamation != null) {
            reclamation.setStatut(Statut.CLOTUREE);
            reclamation.setDateCloture(LocalDateTime.now());
            reclamation.setDateMiseAJour(LocalDateTime.now());
            return reclamationRepository.save(reclamation);
        }
        return null;
    }
}