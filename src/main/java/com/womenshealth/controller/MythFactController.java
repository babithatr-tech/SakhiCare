package com.womenshealth.controller;

import com.womenshealth.service.MythFactService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MythFactController {

    private final MythFactService service;

    public MythFactController(MythFactService service) {
        this.service = service;
    }

    @GetMapping("/myths-facts")
    public String showMyths(Model model) {
        model.addAttribute("items", service.getAll());
        return "myths-facts";
    }
}