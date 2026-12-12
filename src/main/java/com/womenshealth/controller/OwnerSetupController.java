package com.womenshealth.controller;

import com.womenshealth.model.User;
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
    if (repository.ownerExists()) {
        return "redirect:/login";
    }
    return "owner-setup";
}

    @PostMapping("/owner/create-admin")
    public String create(
            @RequestParam String key,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {
        if (repository.ownerExists()) {
    return "redirect:/login";
}

        if (ownerKey == null || !ownerKey.equals(key)) {
            model.addAttribute("error", "Invalid owner key.");
            return "owner-setup";
        }

        if (password.length() < 8 || name.isBlank()
                || email.isBlank()) {
            model.addAttribute("error", "Invalid details.");
            return "owner-setup";
        }

        String normalizedEmail = email.trim().toLowerCase();

        if (repository.existsByEmail(normalizedEmail)) {
            model.addAttribute("error", "Email already registered.");
            return "owner-setup";
        }

        User owner = new User(
                0, name.trim(), normalizedEmail,
                encoder.encode(password)) {
            @Override
            public String getRole() {
                return "OWNER";
            }

            @Override
            public String getDashboardPath() {
                return "/admin/dashboard";
            }
        };

        repository.save(owner);

        model.addAttribute("success",
                "Owner account created successfully!");
        return "owner-setup";
    }
}