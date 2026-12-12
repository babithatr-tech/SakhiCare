package com.womenshealth.controller;

import com.womenshealth.model.Admin;
import com.womenshealth.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class ManageAdminsController {

    private final UserRepository repository;
    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public ManageAdminsController(UserRepository repository) {
        this.repository = repository;
    }

    private boolean isOwner(HttpSession session) {
        return "OWNER".equals(session.getAttribute("accountType"));
    }

    @GetMapping("/owner/manage-admins")
    public String page(HttpSession session, Model model) {
        if (!isOwner(session)) return "redirect:/login";

        model.addAttribute("admins", repository.findAllAdmins());
        return "manage-admins";
    }

    @PostMapping("/owner/add-admin")
    public String addAdmin(
            HttpSession session,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password) {

        if (!isOwner(session)) return "redirect:/login";

        String normalizedEmail = email.trim().toLowerCase();

        if (name.isBlank() || password.length() < 8
                || repository.existsByEmail(normalizedEmail)) {
            return "redirect:/owner/manage-admins";
        }

        repository.save(new Admin(
                0, name.trim(), normalizedEmail,
                encoder.encode(password), "SakhiCare Admin"
        ));

        return "redirect:/owner/manage-admins";
    }

    @PostMapping("/owner/delete-admin")
    public String deleteAdmin(
            HttpSession session,
            @RequestParam String email) {

        if (!isOwner(session)) return "redirect:/login";

        repository.deleteAdmin(email.trim().toLowerCase());
        return "redirect:/owner/manage-admins";
    }
}