package com.universite.reclamation.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.universite.reclamation.util.Statut;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "reclamation")
public class Reclamation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String reference;

    @Column(nullable = false)
    private String titre;

    @Column(length = 2000)
    private String description;

    @Column(updatable = false)
    private LocalDateTime dateDepot = LocalDateTime.now();

    private LocalDateTime dateMiseAJour;

    private LocalDateTime dateAffectation;

    private LocalDateTime dateDebutTraitement;

    private LocalDateTime dateReponse;

    private LocalDateTime dateValidation;

    private LocalDateTime dateCloture;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statut statut = Statut.EN_ATTENTE;

    private String motifRejet;

    @ManyToOne
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "categorie_id", nullable = false)
    private CategorieReclamation categorie;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module module;

    @ManyToOne
    @JoinColumn(name = "enseignant_id")
    private Enseignant enseignantAffecte;

    @ManyToOne
    @JoinColumn(name = "chef_departement_id")
    private ChefDepartement chefDepartement;

    @OneToMany(mappedBy = "reclamation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reponse> reponses = new ArrayList<>();

    @OneToMany(mappedBy = "reclamation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PieceJointe> piecesJointes = new ArrayList<>();

    public Reclamation() {
    }

    // ===================== GETTERS / SETTERS =====================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDateDepot() {
        return dateDepot;
    }

    public void setDateDepot(LocalDateTime dateDepot) {
        this.dateDepot = dateDepot;
    }

    public LocalDateTime getDateMiseAJour() {
        return dateMiseAJour;
    }

    public void setDateMiseAJour(LocalDateTime dateMiseAJour) {
        this.dateMiseAJour = dateMiseAJour;
    }

    public LocalDateTime getDateAffectation() {
        return dateAffectation;
    }

    public void setDateAffectation(LocalDateTime dateAffectation) {
        this.dateAffectation = dateAffectation;
    }

    public LocalDateTime getDateDebutTraitement() {
        return dateDebutTraitement;
    }

    public void setDateDebutTraitement(LocalDateTime dateDebutTraitement) {
        this.dateDebutTraitement = dateDebutTraitement;
    }

    public LocalDateTime getDateReponse() {
        return dateReponse;
    }

    public void setDateReponse(LocalDateTime dateReponse) {
        this.dateReponse = dateReponse;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public LocalDateTime getDateCloture() {
        return dateCloture;
    }

    public void setDateCloture(LocalDateTime dateCloture) {
        this.dateCloture = dateCloture;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
        this.dateMiseAJour = LocalDateTime.now();

        switch (statut) {
            case AFFECTEE:
                this.dateAffectation = LocalDateTime.now();
                break;

            case EN_TRAITEMENT:
                this.dateDebutTraitement = LocalDateTime.now();
                break;

            case REPONDUE:
                this.dateReponse = LocalDateTime.now();
                break;

            case VALIDEE:
                this.dateValidation = LocalDateTime.now();
                break;

            case CLOTUREE:
                this.dateCloture = LocalDateTime.now();
                break;

            default:
                break;
        }
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public CategorieReclamation getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieReclamation categorie) {
        this.categorie = categorie;
    }

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public Enseignant getEnseignantAffecte() {
        return enseignantAffecte;
    }

    public void setEnseignantAffecte(Enseignant enseignantAffecte) {
        this.enseignantAffecte = enseignantAffecte;
    }

    public ChefDepartement getChefDepartement() {
        return chefDepartement;
    }

    public void setChefDepartement(ChefDepartement chefDepartement) {
        this.chefDepartement = chefDepartement;
    }

    public List<Reponse> getReponses() {
        return reponses;
    }

    public void setReponses(List<Reponse> reponses) {
        this.reponses = reponses;
    }

    public List<PieceJointe> getPiecesJointes() {
        return piecesJointes;
    }

    public void setPiecesJointes(List<PieceJointe> piecesJointes) {
        this.piecesJointes = piecesJointes;
    }

    // ===================== MÉTHODES MÉTIER =====================

    public boolean estCloturee() {
        return statut == Statut.CLOTUREE;
    }

    public boolean estEnCours() {
        return statut == Statut.EN_ATTENTE
                || statut == Statut.AFFECTEE
                || statut == Statut.EN_TRAITEMENT
                || statut == Statut.REPONDUE;
    }

    public boolean peutEtreCloturee() {
        return statut == Statut.VALIDEE;
    }
}