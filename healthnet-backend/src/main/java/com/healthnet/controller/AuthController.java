package com.healthnet.controller;
import com.healthnet.dto.AuthDtos.*;
import com.healthnet.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/auth")
public class AuthController {
  private final AuthService svc;
  public AuthController(AuthService s){ this.svc=s; }
  @PostMapping("/register") public AuthResponse register(@Valid @RequestBody RegisterRequest r){ return svc.register(r); }
  @PostMapping("/login")    public AuthResponse login(@Valid @RequestBody LoginRequest r){ return svc.login(r); }
  @PostMapping("/refresh")  public TokenRefreshResponse refresh(@Valid @RequestBody TokenRefreshRequest r){ return svc.refresh(r); }
  @PostMapping("/change-password") public void change(@Valid @RequestBody ChangePasswordRequest r,
      @AuthenticationPrincipal UserDetails u){ svc.changePassword(r, u.getUsername()); }
}
