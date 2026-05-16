package com.healthnet.dto;
import com.healthnet.enums.Status;
import java.time.LocalDate;
import java.util.List;

public class OutbreakDto {
  private Long id; private String disease; private String diseaseType;
  private String location; private LocalDate startDate; private LocalDate endDate;
  private Status status; private String metricsJson;
  private List<EpiDataDto> epidemiologyData;

  public OutbreakDto() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getDisease() { return disease; }
  public void setDisease(String disease) { this.disease = disease; }
  public String getDiseaseType() { return diseaseType; }
  public void setDiseaseType(String diseaseType) { this.diseaseType = diseaseType; }
  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }
  public LocalDate getStartDate() { return startDate; }
  public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
  public LocalDate getEndDate() { return endDate; }
  public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
  public String getMetricsJson() { return metricsJson; }
  public void setMetricsJson(String metricsJson) { this.metricsJson = metricsJson; }
  public List<EpiDataDto> getEpidemiologyData() { return epidemiologyData; }
  public void setEpidemiologyData(List<EpiDataDto> epidemiologyData) { this.epidemiologyData = epidemiologyData; }

  public static class EpiDataDto {
    private Long id; private String metricsJson; private String date;
    private Status status;
    public EpiDataDto() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMetricsJson() { return metricsJson; }
    public void setMetricsJson(String metricsJson) { this.metricsJson = metricsJson; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
  }
}
