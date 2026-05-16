package com.healthnet.entity;
import com.healthnet.enums.Status;
import jakarta.persistence.*;

@Entity @Table(name="health_profiles")
public class HealthProfile {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @OneToOne @JoinColumn(name="citizen_id") private Citizen citizen;
  @Lob @Column(columnDefinition="TEXT") private String medicalHistoryJson;
  private String allergies;
  @Enumerated(EnumType.STRING) private Status status;

  public HealthProfile() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Citizen getCitizen() { return citizen; }
  public void setCitizen(Citizen citizen) { this.citizen = citizen; }
  public String getMedicalHistoryJson() { return medicalHistoryJson; }
  public void setMedicalHistoryJson(String medicalHistoryJson) { this.medicalHistoryJson = medicalHistoryJson; }
  public String getAllergies() { return allergies; }
  public void setAllergies(String allergies) { this.allergies = allergies; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
}
