package com.universite.reclamation.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;  // ✅ Le bon import

import com.universite.reclamation.model.CategorieReclamation;
import com.universite.reclamation.model.Etudiant;
import com.universite.reclamation.model.PieceJointe;
import com.universite.reclamation.model.Reclamation;
import com.universite.reclamation.repository.CategorieRepository;
import com.universite.reclamation.repository.PieceJointeRepository;
import com.universite.reclamation.repository.ReclamationRepository;
import com.universite.reclamation.util.Statut;

@Service
public class EtudiantService {

    private final ReclamationRepository reclamationRepository;
    private final CategorieRepository categorieRepository;
    private final PieceJointeRepository pieceJointeRepository;

    public EtudiantService(ReclamationRepository reclamationRepository,
                            CategorieRepository categorieRepository,
                            PieceJointeRepository pieceJointeRepository) {
        this.reclamationRepository = reclamationRepository;
        this.categorieRepository = categorieRepository;
        this.pieceJointeRepository = pieceJointeRepository;
    }

    @Transactional
    public Reclamation deposerReclamation(Etudiant etudiant, String titre, String description,
                                           Long categorieId, com.universite.reclamation.model.Module module) {
        CategorieReclamation categorie = categorieRepository.findById(categorieId)
                .orElseThrow(() -> new IllegalArgumentException("Catégorie introuvable : " + categorieId));

        Reclamation reclamation = new Reclamation();
        reclamation.setTitre(titre);
        reclamation.setDescription(description);
        reclamation.setEtudiant(etudiant);
        reclamation.setCategorie(categorie);
        reclamation.setModule(module);
        reclamation.setStatut(Statut.EN_ATTENTE);  // ✅ Utilisation correcte

        return reclamationRepository.save(reclamation);
    }

    @Transactional
    public PieceJointe ajouterPieceJointe(Reclamation reclamation, String nomFichier, String chemin,
                                           Long taille, String typeFichier) {
        PieceJointe piece = new PieceJointe();
        piece.setNomFichier(nomFichier);
        piece.setChemin(chemin);
        piece.setTaille(taille);
        piece.setTypeFichier(typeFichier);
        piece.setReclamation(reclamation);
        return pieceJointeRepository.save(piece);
    }

     public List<Reclamation> consulterHistorique(Etudiant etudiant) {
        return reclamationRepository.findByEtudiantOrderByDateDepotDesc(etudiant);
    }

    public Statut suivreAvancement(Reclamation reclamation) {
        return reclamation.getStatut();
    }

    private String genererReference() {
        return "REC-" + LocalDateTime.now().getYear() + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}