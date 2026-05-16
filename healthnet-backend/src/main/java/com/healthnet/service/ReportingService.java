package com.healthnet.service;
import com.healthnet.dto.DashboardStatsDto;
import com.healthnet.entity.Report;
import java.util.List;

public interface ReportingService {
    DashboardStatsDto stats();
    Report generateReport(String scope);
    List<Report> listReports(String scope);
}
