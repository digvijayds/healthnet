package com.healthnet.dto;
import com.healthnet.enums.Role;
import jakarta.validation.constraints.*;

public class AuthDtos {
  public static class LoginRequest {
    @Email @NotBlank private String email;
    @NotBlank private String password;
    public LoginRequest() {}
    public LoginRequest(String email, String password) { this.email = email; this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
  }

  public static class RegisterRequest {
    @Email @NotBlank private String email;
    @NotBlank @Size(min=6) private String password;
    @NotBlank private String fullName;
    @NotNull private Role role;
    private String phone;
    public RegisterRequest() {}
    public RegisterRequest(String email, String password, String fullName, Role role, String phone) {
      this.email = email; this.password = password; this.fullName = fullName; this.role = role; this.phone = phone;
    }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
  }

  public static class AuthResponse {
    private String token;
    private String refreshToken;
    private String email;
    private String fullName;
    private Role role;
    public AuthResponse() {}
    public AuthResponse(String token, String refreshToken, String email, String fullName, Role role) {
      this.token = token; this.refreshToken = refreshToken; this.email = email; this.fullName = fullName; this.role = role;
    }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
  }

  public static class TokenRefreshRequest {
    @NotBlank private String refreshToken;
    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
  }

  public static class TokenRefreshResponse {
    private String accessToken;
    private String refreshToken;
    public TokenRefreshResponse(String at, String rt) { this.accessToken = at; this.refreshToken = rt; }
    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
  }

  public static class ChangePasswordRequest {
    @NotBlank private String currentPassword;
    @NotBlank @Size(min=6) private String newPassword;
    public String getCurrentPassword(){ return currentPassword; }
    public void setCurrentPassword(String currentPassword){ this.currentPassword = currentPassword; }
    public String getNewPassword(){ return newPassword; }
    public void setNewPassword(String newPassword){ this.newPassword = newPassword; }
  }
}
