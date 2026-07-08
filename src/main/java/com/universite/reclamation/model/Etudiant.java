package com.universite.reclamation.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "etudiants")
@PrimaryKeyJoinColumn(name = "user_id")
public class Etudiant extends User {
    
    @Column(unique = true)
    private String cne;
    
    private String filiere;
    
    private Integer annee;
    
    @ManyToOne
    @JoinColumn(name = "departement_id")
    private Departement departement;  
    
    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    private List<Reclamation> reclamations = new ArrayList<>();
    
    public Etudiant() { super(); }
    
    public String getCne() { return cne; }
    public void setCne(String cne) { this.cne = cne; }
    
    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
    
    public Integer getAnnee() { return annee; }
    public void setAnnee(Integer annee) { this.annee = annee; }
    
    public Departement getDepartement() { return departement; }
    public void setDepartement(Departement departement) { this.departement = departement; }
    
    public List<Reclamation> getReclamations() { return reclamations; }
    public void setReclamations(List<Reclamation> reclamations) { this.reclamations = reclamations; }
}