package com.avadi.police.dsr.controller;

import com.avadi.police.dsr.entity.CaseCategory;
import com.avadi.police.dsr.entity.DsrCase;
import com.avadi.police.dsr.entity.User;
import com.avadi.police.dsr.repository.UserRepository;
import com.avadi.police.dsr.service.DsrCaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/cases")
public class DsrCaseController {

    @Autowired
    private DsrCaseService caseService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @PreAuthorize("hasAnyRole('CRB', 'DGP', 'JCOP', 'ADDL_COP')")
    public ResponseEntity<List<DsrCase>> getAllCases() {
        return ResponseEntity.ok(caseService.getAllCases());
    }

    @GetMapping("/station/{stationId}")
    public ResponseEntity<List<DsrCase>> getStationCases(
            @PathVariable Integer stationId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(caseService.getCasesByStationDateRange(stationId, startDate, endDate));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('PS', 'CRB', 'DGP', 'JCOP', 'ADDL_COP')")
    public ResponseEntity<?> createCase(@RequestBody DsrCase dsrCase, Authentication authentication) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            DsrCase savedCase = caseService.createCase(dsrCase, user);
            return ResponseEntity.ok(savedCase);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
