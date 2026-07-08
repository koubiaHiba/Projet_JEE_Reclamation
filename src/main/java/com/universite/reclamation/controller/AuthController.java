package com.universite.reclamation.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.universite.reclamation.model.Etudiant;
import com.universite.reclamation.repository.UserRepository;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String register() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String nom,
                               @RequestParam String prenom,
                               @RequestParam String cne,
                               @RequestParam String filiere,
                               @RequestParam Integer annee,
                               RedirectAttributes redirectAttributes) {
        
        if (userRepository.findByEmail(email).isPresent()) {
            redirectAttributes.addFlashAttribute("error", "Cet email est déjà utilisé.");
            return "redirect:/auth/register";
        }

        Etudiant etudiant = new Etudiant();
        etudiant.setEmail(email);
        etudiant.setPassword(passwordEncoder.encode(password));
        etudiant.setNom(nom);
        etudiant.setPrenom(prenom);
        etudiant.setRole("ETUDIANT");
        etudiant.setEnabled(true);
        etudiant.setCne(cne);
        etudiant.setFiliere(filiere);
        etudiant.setAnnee(annee);

        userRepository.save(etudiant);

        redirectAttributes.addFlashAttribute("success", "Inscription réussie ! Veuillez vous connecter.");
        return "redirect:/auth/login";
    }

    @GetMapping("/redirect")
    public String redirect(Authentication authentication) {
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String role = authority.getAuthority();
            if (role.equals("ROLE_ADMIN")) {
                return "redirect:/admin/dashboard";
            } else if (role.equals("ROLE_CHEF_DEPARTEMENT")) {
                return "redirect:/chef/dashboard";
            } else if (role.equals("ROLE_ENSEIGNANT")) {
                return "redirect:/enseignant/dashboard";
            } else if (role.equals("ROLE_ETUDIANT")) {
                return "redirect:/etudiant/dashboard";
            }
        }
        return "redirect:/auth/login";
    }
}