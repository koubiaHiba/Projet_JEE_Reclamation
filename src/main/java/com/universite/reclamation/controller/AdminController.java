package com.universite.reclamation.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.universite.reclamation.model.CategorieReclamation;
import com.universite.reclamation.model.Departement;
import com.universite.reclamation.model.Filiere;
import com.universite.reclamation.model.User;
import com.universite.reclamation.service.CategorieService;
import com.universite.reclamation.service.DepartementService;
import com.universite.reclamation.service.EnseignantService;
import com.universite.reclamation.service.FiliereService;
import com.universite.reclamation.service.ModuleService;
import com.universite.reclamation.service.ReclamationService;
import com.universite.reclamation.service.UserService;
import com.universite.reclamation.util.Statut;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ReclamationService reclamationService;
    private final CategorieService categorieService;
    private final DepartementService departementService;
    private final FiliereService filiereService;        
    private final ModuleService moduleService;          
    private final UserService userService;              
    private final EnseignantService enseignantService;  
    private final PasswordEncoder passwordEncoder;      

    // ⬅️⬅️⬅️ MODIFIER LE CONSTRUCTEUR ⬅️⬅️⬅️
    public AdminController(ReclamationService reclamationService,
                           CategorieService categorieService,
                           DepartementService departementService,
                           FiliereService filiereService,
                           ModuleService moduleService,
                           UserService userService,
                           EnseignantService enseignantService,
                           PasswordEncoder passwordEncoder) {
        this.reclamationService = reclamationService;
        this.categorieService = categorieService;
        this.departementService = departementService;
        this.filiereService = filiereService;
        this.moduleService = moduleService;
        this.userService = userService;
        this.enseignantService = enseignantService;
        this.passwordEncoder = passwordEncoder;
    }

    // ============================================
    // DASHBOARD
    // ============================================
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalReclamations", reclamationService.countTotal());
        model.addAttribute("reclamationsEnAttente", 
                reclamationService.countByStatut(Statut.EN_ATTENTE));
        model.addAttribute("reclamationsValidees", 
                reclamationService.countByStatut(Statut.VALIDEE));
        model.addAttribute("reclamationsRejetees", 
                reclamationService.countByStatut(Statut.REJETEE));
        model.addAttribute("statsParCategorie", reclamationService.countByCategorie());
        return "admin/dashboard";
    }

    // ============================================
    // CATÉGORIES
    // ============================================
    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("categories", categorieService.findAll());
        model.addAttribute("categorie", new CategorieReclamation());
        return "admin/categories";
    }

    @PostMapping("/categories")
    public String addCategorie(@ModelAttribute CategorieReclamation categorie) {
        categorieService.save(categorie);
        return "redirect:/admin/categories";
    }

    @GetMapping("/categories/delete/{id}")
    public String deleteCategorie(@PathVariable Long id) {
        categorieService.deleteById(id);
        return "redirect:/admin/categories";
    }

    // ============================================
    // DÉPARTEMENTS
    // ============================================
    @GetMapping("/departements")
    public String departements(Model model) {
        model.addAttribute("departements", departementService.findAll());
        model.addAttribute("departement", new Departement());  // ✅ Constructeur vide
        return "admin/departements";
    }

    @PostMapping("/departements")
    public String addDepartement(@ModelAttribute Departement departement) {
        departementService.save(departement);
        return "redirect:/admin/departements";
    }

    @GetMapping("/departements/delete/{id}")
    public String deleteDepartement(@PathVariable Long id) {
        departementService.deleteById(id);
        return "redirect:/admin/departements";
    }



    // ============================================
    // FILIÈRES
    // ============================================
    @GetMapping("/filieres")
    public String filieres(Model model) {
        model.addAttribute("filieres", filiereService.findAll());
        model.addAttribute("departements", departementService.findAll());
        return "admin/filieres";
    }

    @PostMapping("/filieres")
    public String addFiliere(@RequestParam String nom, 
                             @RequestParam String code, 
                             @RequestParam Long departementId) {
        Filiere filiere = new Filiere();
        filiere.setNom(nom);
        filiere.setCode(code);
        filiere.setDepartement(departementService.findById(departementId));
        filiereService.save(filiere);
        return "redirect:/admin/filieres";
    }

    @GetMapping("/filieres/delete/{id}")
    public String deleteFiliere(@PathVariable Long id) {
        filiereService.deleteById(id);
        return "redirect:/admin/filieres";
    }

    // ============================================
    // MODULES
    // ============================================
    @GetMapping("/modules")
    public String modules(Model model) {
        model.addAttribute("modules", moduleService.findAll());
        model.addAttribute("departements", departementService.findAll());
        return "admin/modules";
    }

    @PostMapping("/modules")
    public String addModule(@RequestParam String nom, 
                            @RequestParam String code, 
                            @RequestParam Integer coefficient, 
                            @RequestParam Long departementId) {
        com.universite.reclamation.model.Module module = new com.universite.reclamation.model.Module();
        module.setNom(nom);
        module.setCode(code);
        module.setCoefficient(coefficient);
        module.setDepartement(departementService.findById(departementId));
        moduleService.save(module);
        return "redirect:/admin/modules";
    }

    @GetMapping("/modules/delete/{id}")
    public String deleteModule(@PathVariable Long id) {
        moduleService.deleteById(id);
        return "redirect:/admin/modules";
    }

    // ============================================
    // UTILISATEURS
    // ============================================
    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }

    @PostMapping("/users")
    public String addUser(@RequestParam String email, 
                          @RequestParam String password, 
                          @RequestParam String nom,
                          @RequestParam String prenom, 
                          @RequestParam String role,
                          org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        if (userService.existsByEmail(email)) {
            redirectAttributes.addFlashAttribute("erreur", "Un utilisateur avec l'email \"" + email + "\" existe déjà.");
            return "redirect:/admin/users";
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setNom(nom);
        user.setPrenom(prenom);
        user.setRole(role);
        user.setEnabled(true);
        userService.save(user);
        return "redirect:/admin/users";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteById(id);
        return "redirect:/admin/users";
    }

    // ============================================
    // ENSEIGNANTS
    // ============================================
    @GetMapping("/enseignants")
    public String enseignants(Model model) {
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/enseignants";
    }

    @GetMapping("/enseignants/delete/{id}")
    public String deleteEnseignant(@PathVariable Long id) {
        enseignantService.deleteById(id);
        return "redirect:/admin/enseignants";
    }
}