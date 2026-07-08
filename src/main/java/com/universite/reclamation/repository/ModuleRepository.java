package com.universite.reclamation.repository;

import com.universite.reclamation.model.Enseignant;
import com.universite.reclamation.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ModuleRepository extends JpaRepository<Module, Long> {
    List<Module> findByEnseignantsContaining(Enseignant enseignant);
}
