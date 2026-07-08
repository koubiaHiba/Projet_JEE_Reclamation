package com.universite.reclamation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.universite.reclamation.model.Enseignant;
import com.universite.reclamation.model.Etudiant;
import com.universite.reclamation.model.Reclamation;
import com.universite.reclamation.util.Statut;

@Repository
public interface ReclamationRepository extends JpaRepository<Reclamation, Long> {
    
    @Query("SELECT r FROM Reclamation r WHERE r.enseignantAffecte.id = :enseignantId")
    List<Reclamation> findByEnseignantId(@Param("enseignantId") Long enseignantId);
    
    @Query("SELECT r FROM Reclamation r WHERE r.etudiant.id = :etudiantId")
    List<Reclamation> findByEtudiantId(@Param("etudiantId") Long etudiantId);
    
    @Query("SELECT r FROM Reclamation r WHERE r.chefDepartement.id = :chefId")
    List<Reclamation> findByChefDepartementId(@Param("chefId") Long chefId);
    
    List<Reclamation> findByStatut(Statut statut);
    
    List<Reclamation> findByEtudiant(Etudiant etudiant);
    
    List<Reclamation> findByEnseignantAffecte(Enseignant enseignant);
    
    @Query("SELECT COUNT(r) FROM Reclamation r WHERE r.statut = :statut")
    long countByStatut(@Param("statut") Statut statut);
    
    @Query("SELECT r.categorie.nom, COUNT(r) FROM Reclamation r GROUP BY r.categorie.nom")
    List<Object[]> countByCategorie();
    
    List<Reclamation> findByEtudiantOrderByDateDepotDesc(Etudiant etudiant);

    boolean existsByReference(String reference);
}