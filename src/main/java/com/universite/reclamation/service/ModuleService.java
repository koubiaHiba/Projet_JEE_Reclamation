package com.universite.reclamation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.universite.reclamation.model.Module;
import com.universite.reclamation.repository.ModuleRepository;

@Service
@Transactional
public class ModuleService {
    private final ModuleRepository moduleRepository;
    
    public ModuleService(ModuleRepository moduleRepository) {
        this.moduleRepository = moduleRepository;
    }
    
    public List<Module> findAll() {
        return moduleRepository.findAll();
    }
    
    public Module findById(Long id) {
        return moduleRepository.findById(id).orElse(null);
    }
    
    public Module save(Module module) {
        return moduleRepository.save(module);
    }
    
    public void deleteById(Long id) {
        moduleRepository.deleteById(id);
    }
}