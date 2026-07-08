package com.universite.reclamation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.universite.reclamation.model.CategorieReclamation;
import com.universite.reclamation.repository.CategorieRepository;

@Service
@Transactional
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public List<CategorieReclamation> findAll() {
        return categorieRepository.findAll();
    }

    public CategorieReclamation findById(Long id) {
        return categorieRepository.findById(id).orElse(null);
    }

    public CategorieReclamation save(CategorieReclamation categorie) {
        return categorieRepository.save(categorie);
    }

    public void deleteById(Long id) {
        categorieRepository.deleteById(id);
    }
}