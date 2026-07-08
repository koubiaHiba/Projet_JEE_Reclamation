package com.universite.reclamation.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.universite.reclamation.model.Administrateur;
import com.universite.reclamation.model.CategorieReclamation;
import com.universite.reclamation.model.ChefDepartement;
import com.universite.reclamation.model.Departement;
import com.universite.reclamation.model.Enseignant;
import com.universite.reclamation.model.Etudiant;
import com.universite.reclamation.model.Filiere;
import com.universite.reclamation.repository.CategorieRepository;
import com.universite.reclamation.repository.DepartementRepository;
import com.universite.reclamation.repository.FiliereRepository;
import com.universite.reclamation.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DepartementRepository departementRepository;
    private final FiliereRepository filiereRepository;
    private final CategorieRepository categorieRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           DepartementRepository departementRepository,
                           FiliereRepository filiereRepository,
                           CategorieRepository categorieRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.departementRepository = departementRepository;
        this.filiereRepository = filiereRepository;
        this.categorieRepository = categorieRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        
        // ============================================
        // 1. CRÉER LE DÉPARTEMENT
        // ============================================
        Departement info = departementRepository.findByCode("INFO").orElse(null);
        if (info == null) {
            info = new Departement();
            info.setNom("Informatique");
            info.setCode("INFO");
            info = departementRepository.save(info);
            System.out.println("✅ Département créé : Informatique");
        } else {
            System.out.println("ℹ️ Département déjà existant : Informatique");
        }

        // ============================================
        // 2. CRÉER LA FILIÈRE
        // ============================================
        Filiere filiere = filiereRepository.findByCode("INFO").orElse(null);
        if (filiere == null) {
            filiere = new Filiere();
            filiere.setNom("Informatique");
            filiere.setCode("INFO");
            filiere.setDepartement(info);
            filiereRepository.save(filiere);
            System.out.println("✅ Filière créée : Informatique");
        }

        // ============================================
        // 3. CRÉER LES CATÉGORIES
        // ============================================
        if (categorieRepository.count() == 0) {
            String[][] categories = {
                {"Réclamation de note", "Réclamation concernant les notes", "Enseignant du module"},
                {"Réclamation d'absence", "Réclamation concernant les absences", "Enseignant du module"},
                {"Réclamation d'inscription", "Réclamation concernant les inscriptions", "Administration"},
                {"Réclamation de stage", "Réclamation concernant les stages", "Chef de département"},
                {"Réclamation de bourse", "Réclamation concernant les bourses", "Administration"},
                {"Réclamation d'emploi du temps", "Réclamation concernant l'emploi du temps", "Administration"},
                {"Réclamation administrative", "Réclamation administrative", "Administration"},
                {"Autre", "Autre type de réclamation", "Chef de département"}
            };

            for (String[] cat : categories) {
                CategorieReclamation c = new CategorieReclamation();
                c.setNom(cat[0]);
                c.setDescription(cat[1]);
                c.setServiceResponsable(cat[2]);
                categorieRepository.save(c);
            }
            System.out.println("✅ Catégories créées : " + categories.length);
        }

        // ============================================
        // 4. CRÉER L'ADMIN (Utiliser Administrateur)
        // ============================================
        if (userRepository.findByEmail("admin@fpn.ma").isEmpty()) {
            // ⬅️⬅️⬅️ CORRECTION ICI ⬅️⬅️⬅️
            Administrateur admin = new Administrateur();
            admin.setEmail("admin@fpn.ma");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setNom("Admin");
            admin.setPrenom("System");
            admin.setRole("ADMIN");
            admin.setEnabled(true);
            userRepository.save(admin);
            System.out.println("✅ Admin créé : admin@fpn.ma / admin123");
        }

        // ============================================
        // 5. CRÉER UN ENSEIGNANT
        // ============================================
        if (userRepository.findByEmail("enseignant@fpn.ma").isEmpty()) {
            Enseignant enseignant = new Enseignant();
            enseignant.setEmail("enseignant@fpn.ma");
            enseignant.setPassword(passwordEncoder.encode("ens123"));
            enseignant.setNom("Karim");
            enseignant.setPrenom("Ahmed");
            enseignant.setRole("ENSEIGNANT");
            enseignant.setEnabled(true);
            enseignant.setSpecialite("Informatique");
            enseignant.setDepartement(info);
            userRepository.save(enseignant);
            System.out.println("✅ Enseignant créé : enseignant@fpn.ma / ens123");
        }

        // ============================================
        // 6. CRÉER UN CHEF DE DÉPARTEMENT
        // ============================================
        if (userRepository.findByEmail("chef.info@fpn.ma").isEmpty()) {
            ChefDepartement chef = new ChefDepartement();
            chef.setEmail("chef.info@fpn.ma");
            chef.setPassword(passwordEncoder.encode("chef123"));
            chef.setNom("Bennani");
            chef.setPrenom("Said");
            chef.setRole("CHEF_DEPARTEMENT");
            chef.setEnabled(true);
            chef.setDepartement(info);
            userRepository.save(chef);
            System.out.println("✅ Chef dépt. créé : chef.info@fpn.ma / chef123");
        }

        // ============================================
        // 7. CRÉER UN ÉTUDIANT DE TEST
        // ============================================
        if (userRepository.findByEmail("etudiant@fpn.ma").isEmpty()) {
            Etudiant etudiant = new Etudiant();
            etudiant.setEmail("etudiant@fpn.ma");
            etudiant.setPassword(passwordEncoder.encode("etudiant123"));
            etudiant.setNom("Mohamed");
            etudiant.setPrenom("Ali");
            etudiant.setRole("ETUDIANT");
            etudiant.setEnabled(true);
            etudiant.setCne("CNE123456");
            etudiant.setFiliere("Informatique");
            etudiant.setAnnee(3);
            etudiant.setDepartement(info);
            userRepository.save(etudiant);
            System.out.println("✅ Étudiant créé : etudiant@fpn.ma / etudiant123");
        }

        System.out.println("========================================");
        System.out.println("✅ Initialisation des données terminée !");
        System.out.println("========================================");
    }
}