package com.healthnet.entity;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="audit_logs")
public class AuditLog {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String username;
  private String action;
  private String target;
  @Column(columnDefinition="TEXT") private String details;
  private Instant timestamp;

  public AuditLog() {}

  @PrePersist void p(){ timestamp=Instant.now(); }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getAction() { return action; }
  public void setAction(String action) { this.action = action; }
  public String getTarget() { return target; }
  public void setTarget(String target) { this.target = target; }
  public String getDetails() { return details; }
  public void setDetails(String details) { this.details = details; }
  public Instant getTimestamp() { return timestamp; }
  public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
