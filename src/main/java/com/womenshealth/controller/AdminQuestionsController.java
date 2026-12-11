package com.womenshealth.controller;

import com.womenshealth.service.AwarenessService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminQuestionsController {

    private final AwarenessService awarenessService;

    public AdminQuestionsController(AwarenessService awarenessService) {
        this.awarenessService = awarenessService;
    }

    private boolean isAdmin(HttpSession session) {
        return "ADMIN".equals(session.getAttribute("userRole"));
    }

    @GetMapping("/admin/questions")
    public String showQuestions(
            HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("questions",
            awarenessService.getAdminQuestions());

        return "admin-questions";
    }

    @PostMapping("/admin/questions/approve")
    public String approveQuestion(
            @RequestParam int id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        awarenessService.approveQuestion(id);
        return "redirect:/admin/questions";
    }

    @PostMapping("/admin/questions/reject")
    public String rejectQuestion(
            @RequestParam int id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        awarenessService.rejectQuestion(id);
        return "redirect:/admin/questions";
    }

    @PostMapping("/admin/questions/answer")
    public String answerQuestion(
            @RequestParam int id,
            @RequestParam String response,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        if (response == null || response.isBlank()
                || response.length() > 2000) {
            return "redirect:/admin/questions";
        }

        awarenessService.answerQuestion(id, response.trim());

        return "redirect:/admin/questions";
    }
}