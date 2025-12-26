package ru.kantser.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kantser.model.AnalysisType;
import ru.kantser.model.Category;
import ru.kantser.service.AnalysisTypeService;
import ru.kantser.service.CategoryService;

@Controller
public class AnalysisTypeController {
    private final AnalysisTypeService typeService;
    private final CategoryService categoryService;

    public AnalysisTypeController(AnalysisTypeService typeService, CategoryService categoryService) {
        this.typeService = typeService;
        this.categoryService = categoryService;
    }

    @GetMapping("/types")
    public String list(Model model) {
        model.addAttribute("types", typeService.getAll());
        model.addAttribute("categories", categoryService.getAll());  // Для выбора категории
        return "types";
    }

    @PostMapping("/types/add")
    public String add(@RequestParam Long categoryId, AnalysisType type) {
        Category category = categoryService.findById(categoryId);
        if (category != null) {
            type.setCategory(category);
            typeService.add(type);
        }
        return "redirect:/types";
    }
}