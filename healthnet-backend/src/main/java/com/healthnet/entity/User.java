package com.healthnet.entity;
import com.healthnet.enums.Role;
import com.healthnet.enums.Status;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="users")
public class User {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(unique=true) private String email;
  private String password;
  private String fullName;
  @Enumerated(EnumType.STRING) private Role role;
  @Enumerated(EnumType.STRING) private Status status;
  private String phone;
  private Instant createdAt;

  public User() {}

  @PrePersist void p(){ createdAt=Instant.now(); if(status==null) status=Status.ACTIVE; }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public String getFullName() { return fullName; }
  public void setFullName(String fullName) { this.fullName = fullName; }
  public Role getRole() { return role; }
  public void setRole(Role role) { this.role = role; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
