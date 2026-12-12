package com.womenshealth.controller;

import com.womenshealth.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam(defaultValue = "student") String role,
            HttpSession session,
            Model model) {

        if ("admin".equalsIgnoreCase(role)
        && userService.loginAdmin(email, password)) {

    session.setAttribute("loggedInUser", email.trim().toLowerCase());
    session.setAttribute("userRole", "ADMIN");

    session.setAttribute(
        "accountType",
        userService.isOwner(email) ? "OWNER" : "ADMIN"
    );

    return "redirect:/admin/dashboard";
}

        if ("student".equalsIgnoreCase(role)
                && userService.loginStudent(email, password)) {

            session.setAttribute("loggedInUser",
                    email.trim().toLowerCase());
            session.setAttribute("userRole", "STUDENT");

            return "redirect:/student/dashboard";
        }

        model.addAttribute("errorMessage",
                "Invalid email or password. Please try again.");

        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}