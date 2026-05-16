package com.healthnet.entity;
import com.healthnet.enums.NotificationCategory;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="notifications")
public class Notification {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="user_id") private User user;
  @Enumerated(EnumType.STRING) private NotificationCategory category;
  private String title;
  @Column(columnDefinition="TEXT") private String message;
  private boolean readFlag;
  private Instant createdAt;

  public Notification() {}

  @PrePersist void p(){ createdAt=Instant.now(); }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public NotificationCategory getCategory() { return category; }
  public void setCategory(NotificationCategory category) { this.category = category; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }
  public boolean isReadFlag() { return readFlag; }
  public void setReadFlag(boolean readFlag) { this.readFlag = readFlag; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
