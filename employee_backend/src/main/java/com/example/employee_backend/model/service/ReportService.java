package com.example.ems.service;

import com.example.ems.dto.ReportFilterRequest;

public interface ReportService {

    /**
     * Generate report based on filter and type (CSV, EXCEL, PDF)
     *
     * @param filterRequest filter parameters and report type
     * @return generated report as byte array
     */
    byte[] generateReport(ReportFilterRequest filterRequest);
}