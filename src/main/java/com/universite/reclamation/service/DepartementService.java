package com.universite.reclamation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.universite.reclamation.model.Departement;
import com.universite.reclamation.repository.DepartementRepository;

@Service
@Transactional
public class DepartementService {

    private final DepartementRepository departementRepository;

    public DepartementService(DepartementRepository departementRepository) {
        this.departementRepository = departementRepository;
    }

    public List<Departement> findAll() {
        return departementRepository.findAll();
    }

    public Departement findById(Long id) {
        return departementRepository.findById(id).orElse(null);
    }

    public Departement save(Departement departement) {
        return departementRepository.save(departement);
    }

    public void deleteById(Long id) {
        departementRepository.deleteById(id);
    }
}