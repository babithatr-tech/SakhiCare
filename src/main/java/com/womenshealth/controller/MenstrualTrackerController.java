package com.womenshealth.controller;

import com.womenshealth.model.User;
import com.womenshealth.service.MenstrualTrackerService;

import jakarta.servlet.http.HttpSession;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
public class MenstrualTrackerController {

    private final MenstrualTrackerService trackerService;

    public MenstrualTrackerController(MenstrualTrackerService trackerService) {
        this.trackerService = trackerService;
    }

    private String getStudentEmail(HttpSession session) {
        if (!"STUDENT".equals(session.getAttribute("userRole"))) {
            return null;
        }

        Object loggedInUser = session.getAttribute("loggedInUser");

        if (loggedInUser instanceof String) {
            return ((String) loggedInUser).trim().toLowerCase();
        }

        if (loggedInUser instanceof User) {
            return ((User) loggedInUser).getEmail().trim().toLowerCase();
        }

        return null;
    }

    @GetMapping("/student/menstrual-tracker")
    public String showTracker(HttpSession session, Model model) {

        String email = getStudentEmail(session);

        if (email == null) {
            return "redirect:/login";
        }

        List<Map<String, Object>> records =
                trackerService.getRecords(email);

        model.addAttribute("records", records);
        model.addAttribute("today", LocalDate.now());

        if (!records.isEmpty()) {
            Map<String, Object> latest = records.get(0);

            LocalDate lastStart = LocalDate.parse(
                    String.valueOf(latest.get("period_start_date")));

            int cycleLength = ((Number) latest.get("cycle_length")).intValue();

            model.addAttribute(
                    "nextPeriod",
                    lastStart.plusDays(cycleLength)
            );
        } else {
            model.addAttribute("nextPeriod", null);
        }
        session.removeAttribute("trackerMessage");
session.removeAttribute("trackerError");

        return "menstrual-tracker";
    }

    @PostMapping("/student/menstrual-tracker/save")
    public String saveRecord(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate periodStartDate,
            @RequestParam int cycleLength,
            @RequestParam(required = false) List<String> symptoms,
            HttpSession session) {

        String email = getStudentEmail(session);

        if (email == null) {
            return "redirect:/login";
        }

        try {
            String symptomText = symptoms == null
                    ? ""
                    : String.join(", ", symptoms);

            trackerService.saveRecord(
                    email,
                    periodStartDate,
                    cycleLength,
                    symptomText
            );

            session.setAttribute(
                    "trackerMessage",
                    "Your period record has been saved privately."
            );

        } catch (IllegalArgumentException ex) {
            session.setAttribute("trackerError", ex.getMessage());
        }

        return "redirect:/student/menstrual-tracker";
    }

    @PostMapping("/student/menstrual-tracker/delete/{id}")
    public String deleteRecord(
            @PathVariable int id,
            HttpSession session) {

        String email = getStudentEmail(session);

        if (email == null) {
            return "redirect:/login";
        }

        trackerService.deleteRecord(id, email);

        session.setAttribute(
                "trackerMessage",
                "Your record has been deleted."
        );

        return "redirect:/student/menstrual-tracker";
    }
}