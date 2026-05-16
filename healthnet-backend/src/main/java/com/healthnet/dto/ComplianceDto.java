package com.healthnet.dto;
import com.healthnet.enums.ComplianceType;
import com.healthnet.enums.Status;

public class ComplianceDto {
  public Long id; public ComplianceType type; public Long referenceId;
  public String findings; public Status status; public Long officerId;

  public ComplianceDto() {}
  public ComplianceDto(Long id, ComplianceType type, Long referenceId, String findings, Status status, Long officerId) {
    this.id = id; this.type = type; this.referenceId = referenceId;
    this.findings = findings; this.status = status; this.officerId = officerId;
  }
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
  public Long getOfficerId() { return officerId; }
  public void setOfficerId(Long officerId) { this.officerId = officerId; }
}
