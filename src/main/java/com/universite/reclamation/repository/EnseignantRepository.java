package com.universite.reclamation.repository;

import com.universite.reclamation.model.Departement;
import com.universite.reclamation.model.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
    List<Enseignant> findByDepartement(Departement departement);
}
