package com.upc.edubridge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardSummary {
    private long totalStudents;
    private double averageGrade;
    private long highRiskCount;
    private long mediumRiskCount;
    private long lowRiskCount;
}