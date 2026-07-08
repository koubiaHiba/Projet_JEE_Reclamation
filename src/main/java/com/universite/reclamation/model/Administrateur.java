package com.universite.reclamation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "administrateurs")
@PrimaryKeyJoinColumn(name = "user_id")
public class Administrateur extends User {
    
    private String niveauAcces = "FULL";
    
    public Administrateur() {
        super();
    }
    
    public String getNiveauAcces() { return niveauAcces; }
    public void setNiveauAcces(String niveauAcces) { this.niveauAcces = niveauAcces; }
}