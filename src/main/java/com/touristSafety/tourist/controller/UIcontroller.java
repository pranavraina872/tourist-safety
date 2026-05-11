package com.touristSafety.tourist.controller;

import com.touristSafety.tourist.entity.TouristSafety;
import com.touristSafety.tourist.service.TouristSafetyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UIcontroller {
    @Autowired
    private TouristSafetyService service;

    // Open form page
    @GetMapping("/")
    public String openForm(Model model) {
        model.addAttribute("tourist", new TouristSafety());
        return "reportForm";
    }

    // Submit form
    @PostMapping("/saveReport")
    public String saveReport(@ModelAttribute TouristSafety tourist) {
        service.saveReport(tourist);
        return "redirect:/reports";
    }

    // Show all reports
    @GetMapping("/reports")
    public String showReports(Model model) {
        model.addAttribute("reports", service.getAllReports());
        return "reportList";
    }
@GetMapping("/sos/{id}")
    public String activateSOS(@PathVariable Long id) {
        service.activateSOS(id);
        return "redirect:/reports";
    }
}
