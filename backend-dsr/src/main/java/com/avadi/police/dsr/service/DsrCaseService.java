package com.avadi.police.dsr.service;

import com.avadi.police.dsr.entity.*;
import com.avadi.police.dsr.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DsrCaseService {

    @Autowired
    private DsrCaseRepository caseRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    public List<DsrCase> getCasesByStationDateRange(Integer stationId, LocalDate start, LocalDate end) {
        return caseRepository.findByStationIdAndReportDateBetween(stationId, start, end);
    }

    public List<DsrCase> getCasesByRangeDateRange(Integer rangeId, LocalDate start, LocalDate end) {
        return caseRepository.findByStationParentIdAndReportDateBetween(rangeId, start, end);
    }

    public List<DsrCase> getCasesByDistrictDateRange(Integer districtId, LocalDate start, LocalDate end) {
        return caseRepository.findByStationParentParentIdAndReportDateBetween(districtId, start, end);
    }

    public List<DsrCase> getAllCases() {
        return caseRepository.findAll();
    }

    @Transactional
    public DsrCase createCase(DsrCase dsrCase, User user) {
        if (caseRepository.existsByCaseNumber(dsrCase.getCaseNumber())) {
            throw new RuntimeException("Case Number already exists!");
        }

        // Validate Gist Word Count
        int wordCount = dsrCase.getGist().trim().split("\\s+").length;
        if (wordCount < 25 || wordCount > 500) {
            throw new RuntimeException("Gist must be between 25 and 500 words. Current count: " + wordCount);
        }

        dsrCase.setUser(user);
        if (user.getLocation() != null) {
            dsrCase.setStation(user.getLocation());
        }
        if (dsrCase.getReportDate() == null) {
            dsrCase.setReportDate(dsrCase.getDateOfReport() != null ? dsrCase.getDateOfReport() : LocalDate.now());
        }

        // Link bidirectional collections
        if (dsrCase.getPersons() != null) {
            dsrCase.getPersons().forEach(p -> p.setDsrCase(dsrCase));
        }
        if (dsrCase.getProperties() != null) {
            dsrCase.getProperties().forEach(p -> p.setDsrCase(dsrCase));
        }
        if (dsrCase.getVehicles() != null) {
            dsrCase.getVehicles().forEach(v -> v.setDsrCase(dsrCase));
        }

        DsrCase savedCase = caseRepository.save(dsrCase);

        // Audit log
        AuditLog log = new AuditLog();
        log.setUser(user);
        log.setAction("CREATED_CASE");
        log.setEntityName("DsrCase");
        log.setEntityId(savedCase.getId());
        auditLogRepository.save(log);

        return savedCase;
    }
}
