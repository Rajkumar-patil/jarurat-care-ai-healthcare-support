package com.jaruratcare.healthcare.controller;

import com.jaruratcare.healthcare.model.SupportRequest;
import com.jaruratcare.healthcare.repository.SupportRequestRepository;
import com.jaruratcare.healthcare.service.AiSuggestionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {
    private final SupportRequestRepository repository;
    private final AiSuggestionService aiSuggestionService;

    public HomeController(SupportRequestRepository repository, AiSuggestionService aiSuggestionService) {
        this.repository = repository;
        this.aiSuggestionService = aiSuggestionService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("supportRequest", new SupportRequest());
        return "index";
    }

    @PostMapping("/submit")
    public String submitForm(@Valid @ModelAttribute SupportRequest supportRequest,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            return "index";
        }
        String suggestion = aiSuggestionService.generateSuggestion(supportRequest.getRole(), supportRequest.getCategory(), supportRequest.getUrgency(), supportRequest.getMessage());
        supportRequest.setAiSuggestion(suggestion);
        repository.save(supportRequest);
        model.addAttribute("request", supportRequest);
        return "success";
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("requests", repository.findAll());
        return "admin";
    }
}
