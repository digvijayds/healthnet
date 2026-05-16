package com.healthnet.entity;
import com.healthnet.enums.Status;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="epidemiology_data")
public class EpidemiologyData {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="outbreak_id") private Outbreak outbreak;
  @Lob @Column(columnDefinition="TEXT") private String metricsJson;
  private Instant date;
  @Enumerated(EnumType.STRING) private Status status;

  public EpidemiologyData() {}

  @PrePersist void p(){ if(date==null) date=Instant.now(); }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Outbreak getOutbreak() { return outbreak; }
  public void setOutbreak(Outbreak outbreak) { this.outbreak = outbreak; }
  public String getMetricsJson() { return metricsJson; }
  public void setMetricsJson(String metricsJson) { this.metricsJson = metricsJson; }
  public Instant getDate() { return date; }
  public void setDate(Instant date) { this.date = date; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
}
