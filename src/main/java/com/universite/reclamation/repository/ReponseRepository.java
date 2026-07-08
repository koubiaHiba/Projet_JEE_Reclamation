package com.universite.reclamation.repository;

import com.universite.reclamation.model.Reclamation;
import com.universite.reclamation.model.Reponse;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReponseRepository extends JpaRepository<Reponse, Long> {
    List<Reponse> findByReclamationOrderByDateReponseAsc(Reclamation reclamation);
}
