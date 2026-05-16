package com.healthnet.dto;
import com.healthnet.enums.Status;
import java.time.LocalDate;

public class VaccinationDtos {
  public static class ProgramDto {
    public Long id; public String name; public String vaccine;
    public LocalDate startDate; public LocalDate endDate; public Status status;
    public ProgramDto() {}
    public ProgramDto(Long id, String name, String vaccine, LocalDate startDate, LocalDate endDate, Status status) {
      this.id = id; this.name = name; this.vaccine = vaccine;
      this.startDate = startDate; this.endDate = endDate; this.status = status;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getVaccine() { return vaccine; }
    public void setVaccine(String vaccine) { this.vaccine = vaccine; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
  }

  public static class ImmunizationDto {
    public Long id; public Long citizenId; public Long programId;
    public LocalDate administeredDate; public String batchNumber; public Integer doseNumber;
    public ImmunizationDto() {}
    public ImmunizationDto(Long id, Long citizenId, Long programId, LocalDate administeredDate, String batchNumber, Integer doseNumber) {
      this.id = id; this.citizenId = citizenId; this.programId = programId;
      this.administeredDate = administeredDate; this.batchNumber = batchNumber; this.doseNumber = doseNumber;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCitizenId() { return citizenId; }
    public void setCitizenId(Long citizenId) { this.citizenId = citizenId; }
    public Long getProgramId() { return programId; }
    public void setProgramId(Long programId) { this.programId = programId; }
    public LocalDate getAdministeredDate() { return administeredDate; }
    public void setAdministeredDate(LocalDate administeredDate) { this.administeredDate = administeredDate; }
    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }
    public Integer getDoseNumber() { return doseNumber; }
    public void setDoseNumber(Integer doseNumber) { this.doseNumber = doseNumber; }
  }
}
