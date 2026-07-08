package com.universite.reclamation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.universite.reclamation.model.Enseignant;
import com.universite.reclamation.repository.EnseignantRepository;

@Service
@Transactional
public class EnseignantService {
    private final EnseignantRepository enseignantRepository;
    
    public EnseignantService(EnseignantRepository enseignantRepository) {
        this.enseignantRepository = enseignantRepository;
    }
    
    public List<Enseignant> findAll() {
        return enseignantRepository.findAll();
    }
    
    public Enseignant findById(Long id) {
        return enseignantRepository.findById(id).orElse(null);
    }
    
    public Enseignant save(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }
    
    public void deleteById(Long id) {
        enseignantRepository.deleteById(id);
    }
}