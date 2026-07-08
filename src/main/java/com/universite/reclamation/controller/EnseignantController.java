package com.universite.reclamation.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.universite.reclamation.model.Enseignant;
import com.universite.reclamation.model.Reclamation;
import com.universite.reclamation.repository.UserRepository;
import com.universite.reclamation.service.ReclamationService;

@Controller
@RequestMapping("/enseignant")
public class EnseignantController {
    
    private final ReclamationService reclamationService;
    private final UserRepository userRepository;
    
    public EnseignantController(ReclamationService reclamationService, UserRepository userRepository) {
        this.reclamationService = reclamationService;
        this.userRepository = userRepository;
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String email = ((UserDetails) authentication.getPrincipal()).getUsername();
        Enseignant enseignant = (Enseignant) userRepository.findByEmail(email).orElseThrow();
        Long enseignantId = enseignant.getId();
        
        List<Reclamation> reclamations = reclamationService.getReclamationsByEnseignant(enseignantId);
        model.addAttribute("reclamations", reclamations);
        model.addAttribute("total", reclamations.size());
        model.addAttribute("enAttente", reclamations.stream()
                .filter(r -> r.getStatut().name().equals("EN_ATTENTE") ||
                           r.getStatut().name().equals("AFFECTEE")).count());
        model.addAttribute("traitees", reclamations.stream()
                .filter(r -> r.getStatut().name().equals("EN_TRAITEMENT")).count());
        return "enseignant/dashboard";
    }
    
    @GetMapping("/reclamation/{id}")
    public String voirReclamation(@PathVariable Long id, Model model) {
        Reclamation reclamation = reclamationService.findById(id);
        model.addAttribute("reclamation", reclamation);
        return "enseignant/details";
    }
    
    @PostMapping("/repondre/{id}")
    public String repondreReclamation(@PathVariable Long id,
                                     @RequestParam String reponse,
                                     Authentication authentication) {
        String email = ((UserDetails) authentication.getPrincipal()).getUsername();
        Enseignant enseignant = (Enseignant) userRepository.findByEmail(email).orElseThrow();
        
        reclamationService.repondreReclamation(id, reponse, enseignant.getId());
        return "redirect:/enseignant/dashboard";
    }
    
    @PostMapping("/transmettre/{id}")
    public String transmettreReclamation(@PathVariable Long id) {
        // Transmettre au chef de département
        // TODO: Ajouter la logique de transmission
        return "redirect:/enseignant/dashboard";
    }
}