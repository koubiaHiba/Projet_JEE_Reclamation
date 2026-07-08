package com.universite.reclamation.model;

import jakarta.persistence.*;

@Entity
@Table(name = "chefs_departement")
@PrimaryKeyJoinColumn(name = "user_id")
public class ChefDepartement extends User {

    @OneToOne
    @JoinColumn(name = "departement_id")
    private Departement departement;

    public ChefDepartement() {
        super();
    }

    public ChefDepartement(String email, String password, String nom, String prenom, Departement departement) {
        super(email, password, nom, prenom, "CHEF_DEPARTEMENT");
        this.departement = departement;
    }

    public Departement getDepartement() { return departement; }
    public void setDepartement(Departement departement) { this.departement = departement; }
}
