package com.healthnet.controller;
import com.healthnet.dto.DashboardStatsDto;
import com.healthnet.entity.Report;
import com.healthnet.service.ReportingService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/v1/reports")
public class ReportingController {
  private final ReportingService svc;
  public ReportingController(ReportingService s){ this.svc=s; }

  @GetMapping("/stats") @PreAuthorize("hasAnyRole('ADMIN','EPIDEMIOLOGIST','AUDITOR','COMPLIANCE_OFFICER')")
  public DashboardStatsDto stats(){ return svc.stats(); }

  @PostMapping("/generate") @PreAuthorize("hasAnyRole('ADMIN','COMPLIANCE_OFFICER')")
  public Report generate(@RequestParam String scope) { return svc.generateReport(scope); }

  @GetMapping("/list") @PreAuthorize("hasAnyRole('ADMIN','AUDITOR','COMPLIANCE_OFFICER')")
  public List<Report> list(@RequestParam String scope) { return svc.listReports(scope); }
}
