package com.healthnet.service;
import com.healthnet.enums.Role;

public interface UserService {
  void changeRole(Long userId, Role role);
  void toggleStatus(Long userId, boolean active);
}
