package com.healthnet.service.impl;
import com.healthnet.dto.DashboardStatsDto;
import com.healthnet.entity.Report;
import com.healthnet.enums.CaseStatus;
import com.healthnet.enums.Status;
import com.healthnet.repository.*;
import com.healthnet.service.ReportingService;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportingServiceImpl implements ReportingService {
  private final CitizenRepository citizens;
  private final MedicalCaseRepository cases;
  private final OutbreakRepository outbreaks;
  private final ImmunizationRepository immunizations;
  private final ComplianceRecordRepository compliance;
  private final ReportRepository reportRepo;

  public ReportingServiceImpl(CitizenRepository c, MedicalCaseRepository mc, OutbreakRepository o, 
                             ImmunizationRepository i, ComplianceRecordRepository cr, ReportRepository rr) {
    this.citizens = c; this.cases = mc; this.outbreaks = o; 
    this.immunizations = i; this.compliance = cr; this.reportRepo = rr;
  }

  @Override public DashboardStatsDto stats() {
    DashboardStatsDto s = new DashboardStatsDto();
    s.setTotalCitizens(citizens.count());
    s.setTotalCases(cases.count());
    s.setActiveOutbreaks(outbreaks.findAll().stream().filter(o -> o.getStatus() == Status.ACTIVE).count());
    s.setVaccinationsAdministered(immunizations.count());
    s.setPendingCompliance(compliance.findAll().stream().filter(c -> c.getStatus() == Status.PENDING).count());
    
    Map<String, Long> statusMap = new HashMap<>();
    for (CaseStatus status : CaseStatus.values()) {
        statusMap.put(status.name(), cases.findAll().stream().filter(c -> c.getStatus() == status).count());
    }
    s.setCasesByStatus(statusMap);
    return s;
  }

  @Override public Report generateReport(String scope) {
    Report r = new Report();
    r.setScope(scope);
    // Simple metrics snapshot as JSON
    r.setMetricsJson("{\"generatedAt\": \"" + java.time.Instant.now() + "\", \"scope\": \"" + scope + "\", \"totalCount\": " + cases.count() + "}");
    return reportRepo.save(r);
  }

  @Override public List<Report> listReports(String scope) {
    return reportRepo.findByScope(scope);
  }
}
