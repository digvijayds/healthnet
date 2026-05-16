package com.healthnet.service;
import com.healthnet.dto.AuthDtos.*;
public interface AuthService {
  AuthResponse register(RegisterRequest r);
  AuthResponse login(LoginRequest r);
  TokenRefreshResponse refresh(TokenRefreshRequest r);
  void changePassword(ChangePasswordRequest r, String email);
}
