package com.healthnet.entity;
import com.healthnet.enums.Status;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="health_audits")
public class HealthAudit {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="officer_id") private User officer;
  private String scope;
  @Lob @Column(columnDefinition="TEXT") private String findings;
  private Instant date;
  @Enumerated(EnumType.STRING) private Status status;

  public HealthAudit() {}

  @PrePersist void p(){ if(date==null) date=Instant.now(); }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public User getOfficer() { return officer; }
  public void setOfficer(User officer) { this.officer = officer; }
  public String getScope() { return scope; }
  public void setScope(String scope) { this.scope = scope; }
  public String getFindings() { return findings; }
  public void setFindings(String findings) { this.findings = findings; }
  public Instant getDate() { return date; }
  public void setDate(Instant date) { this.date = date; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
}
