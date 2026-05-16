package com.healthnet.dto;
import com.healthnet.enums.NotificationCategory;

public class NotificationDto {
  public Long id; public Long userId; public NotificationCategory category;
  public String title; public String message; public boolean readFlag;

  public NotificationDto() {}
  public NotificationDto(Long id, Long userId, NotificationCategory category, String title, String message, boolean readFlag) {
    this.id = id; this.userId = userId; this.category = category;
    this.title = title; this.message = message; this.readFlag = readFlag;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getUserId() { return userId; }
  public void setUserId(Long userId) { this.userId = userId; }
  public NotificationCategory getCategory() { return category; }
  public void setCategory(NotificationCategory category) { this.category = category; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }
  public boolean isReadFlag() { return readFlag; }
  public void setReadFlag(boolean readFlag) { this.readFlag = readFlag; }
}
