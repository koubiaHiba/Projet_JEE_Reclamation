package com.universite.reclamation.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categories_reclamation")
public class CategorieReclamation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    private String description;

    // ex: "Enseignant", "Service scolarité", "Service financier"
    private String serviceResponsable;

    public CategorieReclamation() {}

    public CategorieReclamation(String nom, String description, String serviceResponsable) {
        this.nom = nom;
        this.description = description;
        this.serviceResponsable = serviceResponsable;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getServiceResponsable() { return serviceResponsable; }
    public void setServiceResponsable(String serviceResponsable) { this.serviceResponsable = serviceResponsable; }
}
