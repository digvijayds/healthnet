package com.healthnet.entity;
import com.healthnet.enums.ComplianceType;
import com.healthnet.enums.Status;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="compliance_records")
public class ComplianceRecord {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Enumerated(EnumType.STRING) private ComplianceType type;
  private Long referenceId;
  private String findings;
  @Enumerated(EnumType.STRING) private Status status;
  @ManyToOne @JoinColumn(name="officer_id") private User officer;
  private Instant createdAt;

  public ComplianceRecord() {}

  @PrePersist void p(){ createdAt=Instant.now(); if(status==null) status=Status.PENDING; }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public ComplianceType getType() { return type; }
  public void setType(ComplianceType type) { this.type = type; }
  public Long getReferenceId() { return referenceId; }
  public void setReferenceId(Long referenceId) { this.referenceId = referenceId; }
  public String getFindings() { return findings; }
  public void setFindings(String findings) { this.findings = findings; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
  public User getOfficer() { return officer; }
  public void setOfficer(User officer) { this.officer = officer; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
