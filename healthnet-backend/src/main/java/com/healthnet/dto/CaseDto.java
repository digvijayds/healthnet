package com.healthnet.dto;
import com.healthnet.enums.CaseStatus;
import java.time.LocalDate;
import java.util.List;

public class CaseDto {
  private Long id; private Long citizenId; private Long doctorId;
  private String citizenName; private String doctorName;
  private String disease; private String diseaseType;
  private String notes;
  private String diagnosis; private LocalDate diagnosisDate;
  private CaseStatus status;
  private List<CaseUpdateDto> updates;

  public CaseDto() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getCitizenId() { return citizenId; }
  public void setCitizenId(Long citizenId) { this.citizenId = citizenId; }
  public Long getDoctorId() { return doctorId; }
  public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
  public String getCitizenName() { return citizenName; }
  public void setCitizenName(String citizenName) { this.citizenName = citizenName; }
  public String getDoctorName() { return doctorName; }
  public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
  public String getDisease() { return disease; }
  public void setDisease(String disease) { this.disease = disease; }
  public String getDiseaseType() { return diseaseType; }
  public void setDiseaseType(String diseaseType) { this.diseaseType = diseaseType; }
  public String getNotes() { return notes; }
  public void setNotes(String notes) { this.notes = notes; }
  public String getDiagnosis() { return diagnosis; }
  public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
  public LocalDate getDiagnosisDate() { return diagnosisDate; }
  public void setDiagnosisDate(LocalDate diagnosisDate) { this.diagnosisDate = diagnosisDate; }
  public CaseStatus getStatus() { return status; }
  public void setStatus(CaseStatus status) { this.status = status; }
  public List<CaseUpdateDto> getUpdates() { return updates; }
  public void setUpdates(List<CaseUpdateDto> updates) { this.updates = updates; }

  public static class CaseUpdateDto {
    private Long id; private String doctorName; private String notes;
    private String date; private CaseStatus status;
    public CaseUpdateDto() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public CaseStatus getStatus() { return status; }
    public void setStatus(CaseStatus status) { this.status = status; }
  }
}
