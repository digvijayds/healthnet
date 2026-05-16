package com.healthnet.entity;
import com.healthnet.enums.DocumentType;
import jakarta.persistence.*;

@Entity @Table(name="citizen_documents")
public class CitizenDocument {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="citizen_id") private Citizen citizen;
  @Enumerated(EnumType.STRING) private DocumentType type;
  private String filePath;

  public CitizenDocument() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Citizen getCitizen() { return citizen; }
  public void setCitizen(Citizen citizen) { this.citizen = citizen; }
  public DocumentType getType() { return type; }
  public void setType(DocumentType type) { this.type = type; }
  public String getFilePath() { return filePath; }
  public void setFilePath(String filePath) { this.filePath = filePath; }
}
