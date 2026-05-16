package com.healthnet.service;
import com.healthnet.dto.NotificationDto;
import com.healthnet.enums.NotificationCategory;
import java.util.List;
public interface NotificationService {
  NotificationDto send(Long userId, NotificationCategory c, String title, String msg);
  List<NotificationDto> myNotifications(String email);
  NotificationDto markRead(Long id);
}
