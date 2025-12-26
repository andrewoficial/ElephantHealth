package ru.kantser.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kantser.model.AnalysisResult;
import ru.kantser.service.AnalysisResultService;
import ru.kantser.service.AnalysisTypeService;

import java.util.List;

@Controller
public class AnalysisResultController {
    private final AnalysisResultService resultService;
    private final AnalysisTypeService typeService;

    public AnalysisResultController(AnalysisResultService resultService, AnalysisTypeService typeService) {
        this.resultService = resultService;
        this.typeService = typeService;
    }

    @GetMapping("/results")
    public String list(Model model) {
        model.addAttribute("results", resultService.getAllForCurrentUser());
        model.addAttribute("types", typeService.getAll());  // Для выбора типа
        return "results";
    }

    @PostMapping("/results/add")
    public String add(@RequestParam Long typeId, AnalysisResult result) {
        result.setType(typeService.findById(typeId));
        resultService.add(result);  // Устанавливает текущего user
        return "redirect:/results";
    }

    @GetMapping("/view/graph")
    public String graph(@RequestParam Long typeId, Model model,
                        AnalysisResultService analysisResultService,
                        AnalysisTypeService analysisTypeService) {
        List<AnalysisResult> results = analysisResultService.getByTypeId(typeId);

        List<String> dates = results.stream()
                .map(r -> r.getDate().toString())
                .toList();

        List<Double> values = results.stream()
                .map(AnalysisResult::getValue)
                .toList();

        model.addAttribute("dates", dates);
        model.addAttribute("values", values);
        model.addAttribute("type", analysisTypeService.findById(typeId));

        return "graph";
    }

}