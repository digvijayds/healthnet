package com.healthnet.entity;
import com.healthnet.enums.Status;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="citizens")
public class Citizen {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @OneToOne @JoinColumn(name="user_id") private User user;
  private String nationalId;
  private String phone;
  private String address;
  private LocalDate dob;
  private String gender;
  private String contactInfo;
  @Lob @Column(columnDefinition="TEXT") private String healthProfileJson;
  @Enumerated(EnumType.STRING) private Status status;

  public Citizen() {}

  @PrePersist void p(){ if(status==null) status=Status.PENDING; }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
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
  public String getHealthProfileJson() { return healthProfileJson; }
  public void setHealthProfileJson(String healthProfileJson) { this.healthProfileJson = healthProfileJson; }
  public Status getStatus() { return status; }
  public void setStatus(Status status) { this.status = status; }
}
