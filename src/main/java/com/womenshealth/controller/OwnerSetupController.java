package com.womenshealth.controller;

import com.womenshealth.model.Admin;
import com.womenshealth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OwnerSetupController {

    private final UserRepository repository;
    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    @Value("${owner.setup.key}")
    private String ownerKey;

    public OwnerSetupController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/owner/create-admin")
    public String page() {
        return "owner-setup";
    }

    @PostMapping("/owner/create-admin")
    public String create(
            @RequestParam String key,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        if (ownerKey == null || ownerKey.isBlank()
                || !ownerKey.equals(key)) {
            model.addAttribute("error", "Invalid owner key.");
            return "owner-setup";
        }

        if (password.length() < 8 || name.isBlank()
                || email.isBlank()) {
            model.addAttribute("error", "Enter valid details. Password must have at least 8 characters.");
            return "owner-setup";
        }

        String normalizedEmail = email.trim().toLowerCase();

        if (repository.existsByEmail(normalizedEmail)) {
            model.addAttribute("error", "This email is already registered.");
            return "owner-setup";
        }

        Admin admin = new Admin(
                0, name.trim(), normalizedEmail,
                encoder.encode(password), "SakhiCare Admin"
        );

        repository.save(admin);

        model.addAttribute("success",
                "Admin account created! You can now log in.");
        return "owner-setup";
    }
}