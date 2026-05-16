package com.healthnet.controller;
import com.healthnet.dto.NotificationDto;
import com.healthnet.service.NotificationService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/notifications")
public class NotificationController {
  private final NotificationService svc;
  public NotificationController(NotificationService s){ this.svc=s; }
  @GetMapping("/me") public List<NotificationDto> mine(@AuthenticationPrincipal UserDetails u){
    return svc.myNotifications(u.getUsername());
  }
  @PatchMapping("/{id}/read") public NotificationDto read(@PathVariable Long id){ return svc.markRead(id); }
}
