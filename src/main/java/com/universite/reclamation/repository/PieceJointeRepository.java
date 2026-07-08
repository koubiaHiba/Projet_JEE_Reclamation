package com.universite.reclamation.repository;

import com.universite.reclamation.model.PieceJointe;
import com.universite.reclamation.model.Reclamation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PieceJointeRepository extends JpaRepository<PieceJointe, Long> {
    List<PieceJointe> findByReclamation(Reclamation reclamation);
}
