package com.healthnet.entity;
import com.healthnet.enums.CaseStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity @Table(name="cases")
public class MedicalCase {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="citizen_id") private Citizen citizen;
  @ManyToOne @JoinColumn(name="doctor_id") private User doctor;
  private String disease;
  private String diseaseType;
  private String diagnosis;
  private LocalDate diagnosisDate;
  @Enumerated(EnumType.STRING) private CaseStatus status;
  private Instant createdAt;
  private Instant updatedAt;

  public MedicalCase() {}

  @PrePersist void p(){ createdAt=Instant.now(); updatedAt=Instant.now(); if(status==null) status=CaseStatus.OPEN;}
  @PreUpdate  void u(){ updatedAt=Instant.now(); }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Citizen getCitizen() { return citizen; }
  public void setCitizen(Citizen citizen) { this.citizen = citizen; }
  public User getDoctor() { return doctor; }
  public void setDoctor(User doctor) { this.doctor = doctor; }
  public String getDisease() { return disease; }
  public void setDisease(String disease) { this.disease = disease; }
  public String getDiseaseType() { return diseaseType; }
  public void setDiseaseType(String diseaseType) { this.diseaseType = diseaseType; }
  public String getDiagnosis() { return diagnosis; }
  public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
  public LocalDate getDiagnosisDate() { return diagnosisDate; }
  public void setDiagnosisDate(LocalDate diagnosisDate) { this.diagnosisDate = diagnosisDate; }
  public CaseStatus getStatus() { return status; }
  public void setStatus(CaseStatus status) { this.status = status; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
  public Instant getUpdatedAt() { return updatedAt; }
  public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
