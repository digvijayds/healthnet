package com.healthnet.dto;
import java.util.Map;

public class DashboardStatsDto {
  private long totalCitizens;
  private long totalCases;
  private long activeOutbreaks;
  private long vaccinationsAdministered;
  private long pendingCompliance;
  private Map<String,Long> casesByStatus;

  public DashboardStatsDto() {}

  public long getTotalCitizens() { return totalCitizens; }
  public void setTotalCitizens(long totalCitizens) { this.totalCitizens = totalCitizens; }
  public long getTotalCases() { return totalCases; }
  public void setTotalCases(long totalCases) { this.totalCases = totalCases; }
  public long getActiveOutbreaks() { return activeOutbreaks; }
  public void setActiveOutbreaks(long activeOutbreaks) { this.activeOutbreaks = activeOutbreaks; }
  public long getVaccinationsAdministered() { return vaccinationsAdministered; }
  public void setVaccinationsAdministered(long vaccinationsAdministered) { this.vaccinationsAdministered = vaccinationsAdministered; }
  public long getPendingCompliance() { return pendingCompliance; }
  public void setPendingCompliance(long pendingCompliance) { this.pendingCompliance = pendingCompliance; }
  public Map<String,Long> getCasesByStatus() { return casesByStatus; }
  public void setCasesByStatus(Map<String,Long> casesByStatus) { this.casesByStatus = casesByStatus; }
}
