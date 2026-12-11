package com.womenshealth.controller;

import com.womenshealth.service.AwarenessService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
public class StudentQuestionsController {

    private final AwarenessService awarenessService;

    public StudentQuestionsController(AwarenessService awarenessService) {
        this.awarenessService = awarenessService;
    }

    private boolean isStudent(HttpSession session) {
        return "STUDENT".equals(session.getAttribute("userRole"));
    }

    @GetMapping("/student/questions")
    public String showQuestions(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String filter,
            HttpSession session,
            Model model) {

        if (!isStudent(session)) {
            return "redirect:/login";
        }

        if (session.getAttribute("questionVoterToken") == null) {
            session.setAttribute(
                "questionVoterToken", UUID.randomUUID().toString()
            );
        }

        model.addAttribute("questions",
            awarenessService.getStudentQuestions(search, category, filter));

        model.addAttribute("mostHelpful",
            awarenessService.getMostHelpfulQuestions());

        model.addAttribute("categories",
            awarenessService.getCategories());

        model.addAttribute("search", search == null ? "" : search);
        model.addAttribute("selectedCategory",
            category == null ? "All" : category);
        model.addAttribute("selectedFilter",
            filter == null ? "all" : filter);

        return "student-questions";
    }

    @PostMapping("/student/questions/submit")
    public String submitQuestion(
            @RequestParam String question,
            @RequestParam String category,
            HttpSession session,
            Model model) {

        if (!isStudent(session)) {
            return "redirect:/login";
        }

        try {
            awarenessService.submitAnonymousQuestion(question, category);
            model.addAttribute("success",
                "Your question was submitted anonymously. It will appear after admin approval.");
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
        }

        model.addAttribute("questions",
            awarenessService.getStudentQuestions("", "All", "all"));
        model.addAttribute("mostHelpful",
            awarenessService.getMostHelpfulQuestions());
        model.addAttribute("categories",
            awarenessService.getCategories());
        model.addAttribute("search", "");
        model.addAttribute("selectedCategory", "All");
        model.addAttribute("selectedFilter", "all");

        return "student-questions";
    }

    @PostMapping("/student/questions/helpful")
    public String markHelpful(
            @RequestParam int id,
            HttpSession session) {

        if (!isStudent(session)) {
            return "redirect:/login";
        }

        String voterToken =
            (String) session.getAttribute("questionVoterToken");

        if (voterToken == null) {
            voterToken = UUID.randomUUID().toString();
            session.setAttribute("questionVoterToken", voterToken);
        }

        awarenessService.voteHelpful(id, voterToken);

        return "redirect:/student/questions";
    }
}