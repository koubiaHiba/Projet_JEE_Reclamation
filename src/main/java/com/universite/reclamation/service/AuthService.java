package com.universite.reclamation.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.universite.reclamation.model.Etudiant;
import com.universite.reclamation.model.User;
import com.universite.reclamation.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerEtudiant(String email, String password, String nom, 
                                 String prenom, String cne, String filiere, Integer annee) {
        
        // Vérifier si l'email existe déjà
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé.");
        }

        Etudiant etudiant = new Etudiant();
        etudiant.setEmail(email);
        etudiant.setPassword(passwordEncoder.encode(password));
        etudiant.setNom(nom);
        etudiant.setPrenom(prenom);
        etudiant.setRole("ETUDIANT");
        etudiant.setEnabled(true);
        etudiant.setCne(cne);
        etudiant.setFiliere(filiere);  // ⬅️ String
        etudiant.setAnnee(annee);
        
        return userRepository.save(etudiant);
    }
}