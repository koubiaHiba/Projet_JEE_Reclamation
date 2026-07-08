package com.universite.reclamation.repository;

import com.universite.reclamation.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByCne(String cne);
    // NB : Etudiant.filiere est un String (pas une entité Filiere) dans ton modèle actuel
    List<Etudiant> findByFiliere(String filiere);
}
