package com.universite.reclamation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.universite.reclamation.model.Filiere;
import com.universite.reclamation.repository.FiliereRepository;

@Service
@Transactional
public class FiliereService {
    private final FiliereRepository filiereRepository;
    
    public FiliereService(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }
    
    public List<Filiere> findAll() {
        return filiereRepository.findAll();
    }
    
    public Filiere findById(Long id) {
        return filiereRepository.findById(id).orElse(null);
    }
    
    public Filiere save(Filiere filiere) {
        return filiereRepository.save(filiere);
    }
    
    public void deleteById(Long id) {
        filiereRepository.deleteById(id);
    }
}