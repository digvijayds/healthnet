package com.healthnet.service.impl;
import com.healthnet.dto.AuthDtos.*;
import com.healthnet.entity.RefreshToken;
import com.healthnet.entity.User;
import com.healthnet.enums.Status;
import com.healthnet.exception.ApiException;
import com.healthnet.repository.UserRepository;
import com.healthnet.security.JwtService;
import com.healthnet.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
public class AuthServiceImpl implements AuthService {
  private final UserRepository repo; 
  private final PasswordEncoder enc; 
  private final JwtService jwt;
  private final com.healthnet.service.RefreshTokenService rtService;

  public AuthServiceImpl(UserRepository r, PasswordEncoder e, JwtService j, com.healthnet.service.RefreshTokenService rt){ 
    this.repo=r; this.enc=e; this.jwt=j; this.rtService=rt;
  }

  @Override public AuthResponse register(RegisterRequest r){
    if (repo.existsByEmail(r.getEmail())) throw new ApiException(HttpStatus.CONFLICT,"Email already registered");
    User u = new User();
    u.setEmail(r.getEmail());
    // Hash the raw password before saving it to the database.
    // BCryptPasswordEncoder is configured in SecurityConfig.
    // This ensures passwords are stored securely and cannot be recovered in plain text.
    u.setPassword(enc.encode(r.getPassword()));
    u.setFullName(r.getFullName());
    u.setRole(r.getRole());
    u.setPhone(r.getPhone());
    u.setStatus(Status.ACTIVE);
    repo.save(u);
    
    var refreshToken = rtService.createRefreshToken(u.getEmail());
    AuthResponse res = new AuthResponse();
    res.setToken(jwt.generate(u.getEmail(), u.getRole().name()));
    res.setRefreshToken(refreshToken.getToken());
    res.setEmail(u.getEmail());
    res.setFullName(u.getFullName());
    res.setRole(u.getRole());
    return res;
  }

  @Override public AuthResponse login(LoginRequest r){
    var u = repo.findByEmail(r.getEmail()).orElseThrow(()->new ApiException(HttpStatus.UNAUTHORIZED,"Invalid credentials"));
    // Compare the submitted password with the stored hashed password.
    // PasswordEncoder.matches applies the same hash algorithm and checks the result.
    if (!enc.matches(r.getPassword(), u.getPassword())) throw new ApiException(HttpStatus.UNAUTHORIZED,"Invalid credentials");
    
    var refreshToken = rtService.createRefreshToken(u.getEmail());
    AuthResponse res = new AuthResponse();
    res.setToken(jwt.generate(u.getEmail(), u.getRole().name()));
    res.setRefreshToken(refreshToken.getToken());
    res.setEmail(u.getEmail());
    res.setFullName(u.getFullName());
    res.setRole(u.getRole());
    return res;
  }

  @Override public TokenRefreshResponse refresh(TokenRefreshRequest r) {
    return rtService.findByToken(r.getRefreshToken())
      .map(rtService::verifyExpiration)
      .map(RefreshToken::getUser)
      .map(u -> {
        String token = jwt.generate(u.getEmail(), u.getRole().name());
        return new TokenRefreshResponse(token, r.getRefreshToken());
      })
      .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Refresh token not found"));
  }


  @Override public void changePassword(ChangePasswordRequest r, String email) {
    var u = repo.findByEmail(email).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
    if (!enc.matches(r.getCurrentPassword(), u.getPassword())) {
      throw new ApiException(HttpStatus.UNAUTHORIZED, "Current password does not match");
    }
    u.setPassword(enc.encode(r.getNewPassword()));
    repo.save(u);
  }
}
