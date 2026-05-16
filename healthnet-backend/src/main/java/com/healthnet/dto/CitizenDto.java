package com.healthnet.dto;
import com.healthnet.enums.Status;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CitizenDto {
  private Long id; private Long userId; private String fullName;
  private String nationalId; private String phone; private String address;
  private LocalDate dob; private String gender; private String contactInfo;
  @JsonProperty("healthProfile")
  @JsonInclude(JsonInclude.Include.NON_NULL)
  private HealthProfileDto healthProfile;
  private Status status;

  public CitizenDto() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getUserId() { return userId; }
  public void setUserId(Long userId) { this.userId = userId; }
  public String getFullName() { return fullName; }
  public void setFullName(String fullName) { this.fullName = fullName; }
  public String getNationalId() { return nationalId; }
  public void setNationalId(String nationalId) { this.nationalId = nationalId; }
  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }
  public String getAddress() { return address; }
  public void setAddress(String address) { this.address = address; }
  public LocalDate getDob() { return dob; }
  public void setDob(LocalDate dob) { this.dob = dob; }
  public String getGender() { return gender; }
  public void setGender(String gender) { this.gender = gender; }
  public String getContactInfo() { return contactInfo; }
  public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
  public HealthProfileDto getHealthProfile() { return healthProfile; }
  public void setHealthProfile(HealthProfileDto healthProfile) { this.healthProfile = healthProfile; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }

  public static class HealthProfileDto {
    private String bloodGroup;
    private String allergies;
    private String medicalHistory;

    public HealthProfileDto() {}

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }
    public String getMedicalHistory() { return medicalHistory; }
    public void setMedicalHistory(String medicalHistory) { this.medicalHistory = medicalHistory; }
  }
}
