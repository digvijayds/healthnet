package com.healthnet.service.impl;
import com.healthnet.dto.NotificationDto;
import com.healthnet.entity.Notification;
import com.healthnet.enums.NotificationCategory;
import com.healthnet.exception.ApiException;
import com.healthnet.mapper.NotificationMapper;
import com.healthnet.repository.*;
import com.healthnet.service.NotificationService;
import org.slf4j.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {
  private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);
  private final NotificationRepository repo; private final UserRepository users; private final NotificationMapper map;
  public NotificationServiceImpl(NotificationRepository r, UserRepository u, NotificationMapper m){ this.repo=r; this.users=u; this.map=m; }

  @Override public NotificationDto send(Long userId, NotificationCategory c, String title, String msg){
    var u = users.findById(userId).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"user"));
    Notification n = new Notification();
    n.setUser(u);
    n.setCategory(c);
    n.setTitle(title);
    n.setMessage(msg);
    n.setReadFlag(false);
    log.info("[NOTIFY] to={} cat={} title={}", u.getEmail(), c, title);
    return map.toDto(repo.save(n));
  }

  @Override public List<NotificationDto> myNotifications(String email){
    var u = users.findByEmail(email).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"user"));
    return repo.findAll().stream().filter(n -> n.getUser()!=null && u.getId().equals(n.getUser().getId())).map(map::toDto).toList();
  }

  @Override public NotificationDto markRead(Long id){
    var n = repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"notification"));
    n.setReadFlag(true); return map.toDto(repo.save(n));
  }
}
