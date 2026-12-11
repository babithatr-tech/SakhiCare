package com.womenshealth.controller;

import com.womenshealth.service.AwarenessService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AwarenessController {

    private final AwarenessService awarenessService;

    public AwarenessController(AwarenessService awarenessService) {
        this.awarenessService = awarenessService;
    }

    @GetMapping("/awareness")
    public String showAwareness(Model model) {
        model.addAttribute("faqs", awarenessService.getFaqs());
        return "awareness";
    }

    @PostMapping("/questions/submit")
    public String submitQuestion(
            @RequestParam String question,
            Model model) {

        try {
            awarenessService.submitAnonymousQuestion(question);
            model.addAttribute("success",
                    "Your question was submitted anonymously!");
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
        }

        model.addAttribute("faqs", awarenessService.getFaqs());
        return "awareness";
    }
}