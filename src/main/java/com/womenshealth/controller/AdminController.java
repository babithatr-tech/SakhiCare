package com.womenshealth.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final JdbcTemplate jdbcTemplate;

    public AdminController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private int getCount(String sql) {
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        return count == null ? 0 : count;
    }

    @GetMapping("/admin/dashboard")
    public String showDashboard(HttpSession session, Model model) {

        if (!"ADMIN".equals(session.getAttribute("userRole"))) {
            return "redirect:/login";
        }
        model.addAttribute(
    "isOwner",
    "OWNER".equals(session.getAttribute("accountType"))
);

        model.addAttribute("totalStudents",
                getCount("SELECT COUNT(*) FROM users WHERE LOWER(role) = 'student'"));

        model.addAttribute("totalArticles",
                getCount("SELECT COUNT(*) FROM articles"));

        model.addAttribute("totalQuestions",
                getCount("SELECT COUNT(*) FROM anonymous_questions"));

        model.addAttribute("unansweredQuestions",
                getCount("""
                    SELECT COUNT(*) FROM anonymous_questions
                    WHERE response IS NULL OR TRIM(response) = ''
                    """));

        model.addAttribute("totalFaqs",
                getCount("SELECT COUNT(*) FROM faqs"));

        model.addAttribute("totalQuizAttempts",
                getCount("SELECT COUNT(*) FROM quiz_attempts"));

        return "admin-dashboard";
    }
}