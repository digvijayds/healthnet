package com.healthnet.controller;
import com.healthnet.enums.Role;
import com.healthnet.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {
  private final UserService svc;
  public UserController(UserService s){ this.svc=s; }

  @PatchMapping("/{id}/role")
  public void changeRole(@PathVariable Long id, @RequestParam Role role) {
    svc.changeRole(id, role);
  }

  @PatchMapping("/{id}/status")
  public void toggleStatus(@PathVariable Long id, @RequestParam boolean active) {
    svc.toggleStatus(id, active);
  }
}
