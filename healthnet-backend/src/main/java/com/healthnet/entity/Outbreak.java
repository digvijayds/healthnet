package com.healthnet.entity;
import com.healthnet.enums.Status;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="outbreaks")
public class Outbreak {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String disease;
  private String diseaseType;
  private String location;
  private LocalDate startDate;
  private LocalDate endDate;
  @Enumerated(EnumType.STRING) private Status status;
  @Lob @Column(columnDefinition="TEXT") private String metricsJson;

  public Outbreak() {}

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
}
