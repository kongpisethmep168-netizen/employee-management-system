package com.example.ems.dto;

import com.example.employee_backend.model.dto.report.PastOrPresent;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReportFilterRequest {

    private Long departmentId;

    private Long positionId;

    private String employeeName;

    @PastOrPresent(message = "Start date cannot be in the future")
    private LocalDate startDate;

    @PastOrPresent(message = "End date cannot be in the future")
    private LocalDate endDate;

    private String reportType; // e.g., "CSV", "EXCEL", "PDF"
}