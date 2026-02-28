package com.avadi.police.dsr.controller;

import com.avadi.police.dsr.dto.DashboardSummary;
import com.avadi.police.dsr.entity.CaseCategory;
import com.avadi.police.dsr.entity.DsrCase;
import com.avadi.police.dsr.service.DsrCaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DsrCaseService caseService;

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('CRB', 'DGP', 'JCOP', 'ADDL_COP', 'DCP', 'PS')")
    public ResponseEntity<DashboardSummary> getDashboardSummary(
            @RequestParam(required = false) Integer districtId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        // In a real application, these numbers would be calculated via complex
        // criteria builder queries or native SQL for performance.
        // Providing a mocked aggregation for the Dashboard summary.

        List<DsrCase> cases;
        if (districtId != null) {
            cases = caseService.getCasesByDistrictDateRange(districtId, date, date);
        } else {
            // Example for entire state/city view
            cases = caseService.getAllCases().stream()
                    .filter(c -> c.getReportDate().equals(date))
                    .toList();
        }

        long totalCases = cases.size();
        long totalMissing = cases.stream()
                .filter(c -> c.getCategory() == CaseCategory.MISSING_PERSON)
                .count();

        // Calculate Arrests and Properties based on deeper lookups
        long totalArrests = cases.stream()
                .filter(c -> c.getPersons() != null)
                .flatMap(c -> c.getPersons().stream())
                .filter(p -> p.getPersonType().name().equals("ARRESTED"))
                .count();

        long propertiesLost = 0; // Mock calculation
        long propertiesRec = 0; // Mock calculation

        DashboardSummary summary = new DashboardSummary(totalCases, totalArrests, totalMissing, propertiesLost,
                propertiesRec);

        return ResponseEntity.ok(summary);
    }

    // Export Endpoints could be implemented using JasperReports or Apache POI
    @GetMapping("/export/pdf")
    public ResponseEntity<String> exportPdf() {
        // Mock method for PDF export
        return ResponseEntity.ok("PDF Generation endpoint prepared.");
    }

    @GetMapping("/export/excel")
    public ResponseEntity<String> exportExcel() {
        // Mock method for Excel export
        return ResponseEntity.ok("Excel Generation endpoint prepared.");
    }
}
