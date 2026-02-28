package com.avadi.police.dsr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardSummary {
    private long totalCasesToday;
    private long totalArrests;
    private long totalMissingPersons;
    private long propertiesLost;
    private long propertiesRecovered;
}
