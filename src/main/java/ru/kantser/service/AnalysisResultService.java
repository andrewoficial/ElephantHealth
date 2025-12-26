// src/main/java/ru/kantser/service/AnalysisResultService.java
package ru.kantser.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.kantser.model.AnalysisResult;
import ru.kantser.model.User;
import ru.kantser.repository.AnalysisResultRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalysisResultService {
    @Autowired
    private final AnalysisResultRepository repository;
    @Autowired
    private final UserService userService;

    public AnalysisResultService(AnalysisResultRepository repository, UserService userService) {
        this.repository = repository;
        this.userService = userService;
    }

    public List<AnalysisResult> getAllForCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) userService.loadUserByUsername(auth.getName());  // Cast to User
        return repository.findByUser(user);
    }

    public AnalysisResult add(AnalysisResult result) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) userService.loadUserByUsername(auth.getName());  // Cast to User
        result.setUser(user);
        return repository.save(result);
    }

    public List<AnalysisResult> getByTypeId(Long typeId) {
        // Фильтр по типу и текущему юзеру
        return repository.findByTypeId(typeId);  // Добавь метод в repo
    }

    // delete, update
}