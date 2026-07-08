package com.universite.reclamation.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.universite.reclamation.model.CategorieReclamation;
import com.universite.reclamation.model.Etudiant;
import com.universite.reclamation.model.Reclamation;
import com.universite.reclamation.repository.UserRepository;
import com.universite.reclamation.service.CategorieService;
import com.universite.reclamation.service.ReclamationService;

@Controller
@RequestMapping("/etudiant")
public class EtudiantController {
    
    private final ReclamationService reclamationService;
    private final CategorieService categorieService;
    private final UserRepository userRepository;
    
    public EtudiantController(ReclamationService reclamationService,
                              CategorieService categorieService,
                              UserRepository userRepository) {
        this.reclamationService = reclamationService;
        this.categorieService = categorieService;
        this.userRepository = userRepository;
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        Etudiant etudiant = getEtudiantConnecte(authentication);
        if (etudiant == null) {
            return "redirect:/login";
        }
        
        List<Reclamation> reclamations = reclamationService.getReclamationsByEtudiant(etudiant.getId());
        model.addAttribute("reclamations", reclamations);
        model.addAttribute("total", reclamations.size());
        model.addAttribute("enAttente", reclamations.stream()
                .filter(r -> r.getStatut().name().equals("EN_ATTENTE")).count());
        model.addAttribute("traitees", reclamations.stream()
                .filter(r -> r.getStatut().name().equals("VALIDEE") || 
                           r.getStatut().name().equals("CLOTUREE")).count());
        model.addAttribute("rejetees", reclamations.stream()
                .filter(r -> r.getStatut().name().equals("REJETEE")).count());
        return "etudiant/dashboard";
    }
    
    @GetMapping("/nouvelle")
    public String nouvelleReclamation(Model model, Authentication authentication) {
        // Vérifier que l'utilisateur est connecté
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        
        List<CategorieReclamation> categories = categorieService.findAll();
        model.addAttribute("categories", categories);
        model.addAttribute("reclamation", new Reclamation());
        return "etudiant/nouvelle";
    }
    
    @PostMapping("/nouvelle")
    public String soumettreReclamation(@ModelAttribute Reclamation reclamation,
                                       @RequestParam Long categorieId,
                                       Authentication authentication) {
        Etudiant etudiant = getEtudiantConnecte(authentication);
        if (etudiant == null) {
            return "redirect:/login";
        }
        
        CategorieReclamation categorie = categorieService.findById(categorieId);
        reclamation.setCategorie(categorie);
        
        // Créer la réclamation
        Reclamation nouvelleReclamation = reclamationService.createReclamation(reclamation, etudiant.getId());
        
        // Rediriger vers le dashboard étudiant
        return "redirect:/etudiant/dashboard";
    }
    
    @GetMapping("/historique")
    public String historique(Authentication authentication, Model model) {
        Etudiant etudiant = getEtudiantConnecte(authentication);
        if (etudiant == null) {
            return "redirect:/login";
        }
        
        List<Reclamation> reclamations = reclamationService.getReclamationsByEtudiant(etudiant.getId());
        model.addAttribute("reclamations", reclamations);
        return "etudiant/historique";
    }
    
    @GetMapping("/reclamation/{id}")
    public String voirReclamation(@PathVariable Long id, Authentication authentication, Model model) {
        Etudiant etudiant = getEtudiantConnecte(authentication);
        if (etudiant == null) {
            return "redirect:/login";
        }
        
        Reclamation reclamation = reclamationService.findById(id);
        model.addAttribute("reclamation", reclamation);
        return "etudiant/details";
    }
    
    private Etudiant getEtudiantConnecte(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        
        try {
            String email = ((UserDetails) authentication.getPrincipal()).getUsername();
            return (Etudiant) userRepository.findByEmail(email).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }
}