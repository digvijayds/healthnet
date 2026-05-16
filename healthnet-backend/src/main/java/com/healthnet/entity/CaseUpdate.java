package com.healthnet.entity;
import com.healthnet.enums.CaseStatus;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="case_updates")
public class CaseUpdate {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="case_id") private MedicalCase medicalCase;
  @ManyToOne @JoinColumn(name="doctor_id") private User doctor;
  @Lob @Column(columnDefinition="TEXT") private String notes;
  private Instant date;
  @Enumerated(EnumType.STRING) private CaseStatus status;

  public CaseUpdate() {}

  @PrePersist void p(){ if(date==null) date=Instant.now(); }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public MedicalCase getMedicalCase() { return medicalCase; }
  public void setMedicalCase(MedicalCase medicalCase) { this.medicalCase = medicalCase; }
  public User getDoctor() { return doctor; }
  public void setDoctor(User doctor) { this.doctor = doctor; }
  public String getNotes() { return notes; }
  public void setNotes(String notes) { this.notes = notes; }
  public Instant getDate() { return date; }
  public void setDate(Instant date) { this.date = date; }
  public CaseStatus getStatus() { return status; }
  public void setStatus(CaseStatus status) { this.status = status; }
}
