// src/main/java/com/example/service/AnalysisTypeService.java
package ru.kantser.service;

import ru.kantser.model.AnalysisType;
import ru.kantser.repository.AnalysisTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalysisTypeService {
    private final AnalysisTypeRepository repository;

    public AnalysisTypeService(AnalysisTypeRepository repository) {
        this.repository = repository;
    }

    public List<AnalysisType> getAll() {
        return repository.findAll();
    }

    public AnalysisType add(AnalysisType type) {
        return repository.save(type);
    }

    public AnalysisType findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // delete, update
}