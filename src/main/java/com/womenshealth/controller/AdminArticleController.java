package com.womenshealth.controller;

import com.womenshealth.service.ArticleService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminArticleController {

    private final ArticleService articleService;

    public AdminArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    private boolean isAdmin(HttpSession session) {
        return "ADMIN".equals(session.getAttribute("userRole"));
    }

    @GetMapping("/admin/articles")
    public String showArticles(Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("articles", articleService.getAllContent());
        return "admin-articles";
    }

    @PostMapping("/admin/articles/add")
    public String addArticle(
            @RequestParam String title,
            @RequestParam String description,
            HttpSession session) {

        if (!isAdmin(session)) return "redirect:/login";

        articleService.addContent(title, description);
        return "redirect:/admin/articles";
    }

    @PostMapping("/admin/articles/delete")
    public String deleteArticle(
            @RequestParam String title,
            HttpSession session) {

        if (!isAdmin(session)) return "redirect:/login";

        articleService.deleteContent(title);
        return "redirect:/admin/articles";
    }
}