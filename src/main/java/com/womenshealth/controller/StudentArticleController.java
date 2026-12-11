package com.womenshealth.controller;

import com.womenshealth.service.ArticleService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentArticleController {

    private final ArticleService articleService;

    public StudentArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/student/articles")
    public String showArticles(HttpSession session, Model model) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        model.addAttribute("articles", articleService.getAllContent());

        return "student-articles";
    }
}