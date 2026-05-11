
package com.touristSafety.tourist.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.touristSafety.tourist.entity.TouristSafety;
import com.touristSafety.tourist.service.TouristSafetyService;

@RestController
@RequestMapping("/tourist")
public class TouristSafetyController {

    @Autowired
    private TouristSafetyService service;

    // Create Report
    @PostMapping("/report")
    public TouristSafety createReport(@RequestBody TouristSafety report){
        return service.saveReport(report);
    }

    // Get All Reports
    @GetMapping("/reports")
    public List<TouristSafety> getAllReports(){
        return service.getAllReports();
    }

    // Get Report By ID
    @GetMapping("/report/{id}")
    public TouristSafety getReportById(@PathVariable Long id){
        return service.getReportById(id);
    }

    // Update Status
    @PutMapping("/status/{id}")
    public TouristSafety updateStatus(@PathVariable Long id, @RequestParam String status){
        return service.updateStatus(id, status);
    }

    // Activate SOS
    @GetMapping("/sos/{id}")
    public String activateSOS(@PathVariable Long id){
        service.activateSOS(id);
        return "redirect:/reports";

    }

}