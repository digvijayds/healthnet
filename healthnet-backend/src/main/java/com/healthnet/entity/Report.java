package com.healthnet.entity;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="reports")
public class Report {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String scope; // e.g., Case, Outbreak, Vaccination
  @Lob @Column(columnDefinition="TEXT") private String metricsJson;
  private Instant generatedDate;

  public Report() {}

  @PrePersist void p(){ if(generatedDate==null) generatedDate=Instant.now(); }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getScope() { return scope; }
  public void setScope(String scope) { this.scope = scope; }
  public String getMetricsJson() { return metricsJson; }
  public void setMetricsJson(String metricsJson) { this.metricsJson = metricsJson; }
  public Instant getGeneratedDate() { return generatedDate; }
  public void setGeneratedDate(Instant generatedDate) { this.generatedDate = generatedDate; }
}
