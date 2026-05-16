package com.healthnet.mapper;
import com.healthnet.dto.NotificationDto;
import com.healthnet.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {
  public NotificationDto toDto(Notification n){
    if (n == null) return null;
    return new NotificationDto(
      n.getId(),
      n.getUser() != null ? n.getUser().getId() : null,
      n.getCategory(),
      n.getTitle(),
      n.getMessage(),
      n.isReadFlag()
    );
  }
}
