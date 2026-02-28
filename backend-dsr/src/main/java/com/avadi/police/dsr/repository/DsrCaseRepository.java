package com.avadi.police.dsr.repository;

import com.avadi.police.dsr.entity.DsrCase;
import com.avadi.police.dsr.entity.CaseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DsrCaseRepository extends JpaRepository<DsrCase, Long>, JpaSpecificationExecutor<DsrCase> {
    List<DsrCase> findByStationIdAndReportDateBetween(Integer stationId, LocalDate startDate, LocalDate endDate);

    List<DsrCase> findByStationParentIdAndReportDateBetween(Integer rangeId, LocalDate startDate, LocalDate endDate);

    List<DsrCase> findByStationParentParentIdAndReportDateBetween(Integer districtId, LocalDate startDate,
            LocalDate endDate);

    List<DsrCase> findByCategory(CaseCategory category);

    boolean existsByCaseNumber(String caseNumber);
}
