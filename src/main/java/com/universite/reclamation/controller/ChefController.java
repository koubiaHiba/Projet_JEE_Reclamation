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

import com.universite.reclamation.model.ChefDepartement;
import com.universite.reclamation.model.Reclamation;
import com.universite.reclamation.repository.EnseignantRepository;
import com.universite.reclamation.repository.UserRepository;
import com.universite.reclamation.service.DepartementService;
import com.universite.reclamation.service.ReclamationService;

@Controller
@RequestMapping("/chef")
public class ChefController {
    
    private final ReclamationService reclamationService;
    private final DepartementService departementService;
    private final UserRepository userRepository;
    private final EnseignantRepository enseignantRepository;
    
    public ChefController(ReclamationService reclamationService,
                          DepartementService departementService,
                          UserRepository userRepository,
                          EnseignantRepository enseignantRepository) {
        this.reclamationService = reclamationService;
        this.departementService = departementService;
        this.userRepository = userRepository;
        this.enseignantRepository = enseignantRepository;
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String email = ((UserDetails) authentication.getPrincipal()).getUsername();
        ChefDepartement chef = (ChefDepartement) userRepository.findByEmail(email).orElseThrow();
        Long chefId = chef.getId();
        
        List<Reclamation> reclamations = reclamationService.getReclamationsByChef(chefId);
        model.addAttribute("reclamations", reclamations);
        model.addAttribute("total", reclamations.size());
        model.addAttribute("enAttente", reclamations.stream()
                .filter(r -> r.getStatut().name().equals("EN_ATTENTE")).count());
        model.addAttribute("traitees", reclamations.stream()
                .filter(r -> r.getStatut().name().equals("VALIDEE") || 
                           r.getStatut().name().equals("CLOTUREE")).count());
        return "chef/dashboard";
    }
    
    @GetMapping("/reclamation/{id}")
    public String voirReclamation(@PathVariable Long id, Authentication authentication, Model model) {
        Reclamation reclamation = reclamationService.findById(id);
        model.addAttribute("reclamation", reclamation);

        String email = ((UserDetails) authentication.getPrincipal()).getUsername();
        ChefDepartement chef = (ChefDepartement) userRepository.findByEmail(email).orElseThrow();
        model.addAttribute("enseignants", enseignantRepository.findByDepartement(chef.getDepartement()));
        return "chef/details";
    }
    
    @PostMapping("/affecter/{id}")
    public String affecterReclamation(@PathVariable Long id,
                                     @RequestParam Long enseignantId) {
        reclamationService.affecterReclamation(id, enseignantId);
        return "redirect:/chef/dashboard";
    }
    
    @PostMapping("/valider/{id}")
    public String validerReclamation(@PathVariable Long id) {
        reclamationService.validerReclamation(id);
        return "redirect:/chef/dashboard";
    }
    
    @PostMapping("/rejeter/{id}")
    public String rejeterReclamation(@PathVariable Long id,
                                     @RequestParam(required = false) String motif) {
        reclamationService.rejeterReclamation(id, motif);  // ✅ 2 paramètres
        return "redirect:/chef/dashboard";
    }

    // Cas d'utilisation : "Clôture des dossiers"
    @PostMapping("/cloturer/{id}")
    public String cloturerReclamation(@PathVariable Long id) {
        reclamationService.cloturerReclamation(id);
        return "redirect:/chef/dashboard";
    }
}