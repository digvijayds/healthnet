package com.healthnet.dto;
import com.healthnet.enums.Status;
import java.time.Instant;

public class AuditDto {
  private Long id; private Long officerId; private String officerName;
  private String scope; private String findings; private Instant date;
  private Status status;

  public AuditDto() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getOfficerId() { return officerId; }
  public void setOfficerId(Long officerId) { this.officerId = officerId; }
  public String getOfficerName() { return officerName; }
  public void setOfficerName(String officerName) { this.officerName = officerName; }
  public String getScope() { return scope; }
  public void setScope(String scope) { this.scope = scope; }
  public String getFindings() { return findings; }
  public void setFindings(String findings) { this.findings = findings; }
  public Instant getDate() { return date; }
  public void setDate(Instant date) { this.date = date; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
}
