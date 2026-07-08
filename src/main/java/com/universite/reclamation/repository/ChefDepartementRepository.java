package com.universite.reclamation.repository;

import com.universite.reclamation.model.ChefDepartement;
import com.universite.reclamation.model.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ChefDepartementRepository extends JpaRepository<ChefDepartement, Long> {
    Optional<ChefDepartement> findByDepartement(Departement departement);
}
