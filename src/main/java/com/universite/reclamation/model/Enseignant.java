package com.universite.reclamation.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "enseignants")
@PrimaryKeyJoinColumn(name = "user_id")
public class Enseignant extends User {

    private String specialite;

    @ManyToOne
    @JoinColumn(name = "departement_id")
    private Departement departement;

    @ManyToMany(mappedBy = "enseignants")
    private Set<Module> modules = new HashSet<>();

    public Enseignant() {
        super();
    }

    public Enseignant(String email, String password, String nom, String prenom, String specialite, Departement departement) {
        super(email, password, nom, prenom, "ENSEIGNANT");
        this.specialite = specialite;
        this.departement = departement;
    }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public Departement getDepartement() { return departement; }
    public void setDepartement(Departement departement) { this.departement = departement; }

    public Set<Module> getModules() { return modules; }
    public void setModules(Set<Module> modules) { this.modules = modules; }
}
