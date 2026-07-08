package com.universite.reclamation.repository;

import com.universite.reclamation.model.CategorieReclamation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<CategorieReclamation, Long> {
}
