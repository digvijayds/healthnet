package com.healthnet.service.impl;
import com.healthnet.enums.Role;
import com.healthnet.enums.Status;
import com.healthnet.exception.ApiException;
import com.healthnet.repository.UserRepository;
import com.healthnet.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
  private final UserRepository repo;
  public UserServiceImpl(UserRepository r){ this.repo=r; }

  @Override
  public void changeRole(Long userId, Role role) {
    var u = repo.findById(userId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User"));
    u.setRole(role);
    repo.save(u);
  }

  @Override
  public void toggleStatus(Long userId, boolean active) {
    var u = repo.findById(userId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User"));
    u.setStatus(active ? Status.ACTIVE : Status.INACTIVE);
    repo.save(u);
  }
}
