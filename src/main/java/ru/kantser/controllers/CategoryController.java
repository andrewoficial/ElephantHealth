package ru.kantser.controllers;

import ru.kantser.model.AnalysisResult;
import ru.kantser.model.AnalysisType;
import ru.kantser.model.Category;
import ru.kantser.service.AnalysisResultService;
import ru.kantser.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CategoryController {
    private final CategoryService service;
    private final AnalysisResultService analysisResultService;

    public CategoryController(CategoryService service, AnalysisResultService analysisResultService) {
        this.service = service;
        this.analysisResultService = analysisResultService;
    }

    @GetMapping("/categories")
    public String list(Model model) {
        model.addAttribute("categories", service.getAll());
        return "categories";  // Thymeleaf template
    }

    @PostMapping("/categories/add")
    public String add(Category category) {
        service.add(category);
        return "redirect:/categories";
    }

    @GetMapping("/view")
    public String view(Model model) {
        List<AnalysisResult> results = analysisResultService.getAllForCurrentUser();

        List<AnalysisType> types = results.stream()
                .map(AnalysisResult::getType)
                .distinct()
                .toList();

        model.addAttribute("types", types);

        return "view";
    }

}