package com.touristSafety.tourist.service;

import com.touristSafety.tourist.entity.TouristSafety;
import com.touristSafety.tourist.repository.TouristSafetyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TouristSafetyService {
    @Autowired
    private TouristSafetyRepo repo;

        // Save Tourist Report
        public TouristSafety saveReport(TouristSafety report) {
            report.setStatus("Pending");
            return repo.save(report);
        }

        // Get All Reports
        public List<TouristSafety> getAllReports() {
            return repo.findAll();
        }

        // Get Report By ID
        public TouristSafety getReportById(Long id) {
            Optional<TouristSafety> report = repo.findById(id);
            return report.orElse(null);
        }

        // Update Status
        public TouristSafety updateStatus(Long id, String status) {

            Optional<TouristSafety> report = repo.findById(id);

            if(report.isPresent()) {
                TouristSafety r = report.get();
                r.setStatus(status);
                return repo.save(r);
            }

            return null;
        }

        // Activate SOS
        public TouristSafety activateSOS(Long id) {

            Optional<TouristSafety> report = repo.findById(id);

            if(report.isPresent()) {
                TouristSafety r = report.get();
                r.setSosfeature(true);
                return repo.save(r);
            }

            return null;
        }

    }

