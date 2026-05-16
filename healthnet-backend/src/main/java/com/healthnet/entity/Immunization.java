package com.healthnet.entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="immunizations")
public class Immunization {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="citizen_id") private Citizen citizen;
  @ManyToOne @JoinColumn(name="program_id") private VaccinationProgram program;
  private LocalDate administeredDate;
  private String batchNumber;
  private Integer doseNumber;

  public Immunization() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Citizen getCitizen() { return citizen; }
  public void setCitizen(Citizen citizen) { this.citizen = citizen; }
  public VaccinationProgram getProgram() { return program; }
  public void setProgram(VaccinationProgram program) { this.program = program; }
  public LocalDate getAdministeredDate() { return administeredDate; }
  public void setAdministeredDate(LocalDate administeredDate) { this.administeredDate = administeredDate; }
  public String getBatchNumber() { return batchNumber; }
  public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }
  public Integer getDoseNumber() { return doseNumber; }
  public void setDoseNumber(Integer doseNumber) { this.doseNumber = doseNumber; }
}
