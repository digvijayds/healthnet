package com.healthnet.entity;
import com.healthnet.enums.Status;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="vaccination_programs")
public class VaccinationProgram {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String title;
  private String description;
  private String vaccine;
  private LocalDate startDate;
  private LocalDate endDate;
  @Enumerated(EnumType.STRING) private Status status;

  public VaccinationProgram() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public String getVaccine() { return vaccine; }
  public void setVaccine(String vaccine) { this.vaccine = vaccine; }
  public LocalDate getStartDate() { return startDate; }
  public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
  public LocalDate getEndDate() { return endDate; }
  public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
}
