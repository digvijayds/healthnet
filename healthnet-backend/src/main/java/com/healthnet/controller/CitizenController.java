package com.healthnet.controller;
import com.healthnet.dto.CitizenDto;
import com.healthnet.service.CitizenService;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/citizens")
public class CitizenController {
  private final CitizenService svc;
  public CitizenController(CitizenService s){ this.svc=s; }
  @PostMapping @PreAuthorize("hasAnyRole('CITIZEN','ADMIN')")
  public CitizenDto create(@RequestBody CitizenDto d, @AuthenticationPrincipal UserDetails u){
    return svc.create(d, u.getUsername());
  }
  @GetMapping("/me") public CitizenDto me(@AuthenticationPrincipal org.springframework.security.core.userdetails.UserDetails u){
    return svc.getMe(u.getUsername());
  }
  @PutMapping("/me") @PreAuthorize("hasRole('CITIZEN')") public CitizenDto updateMe(@RequestBody CitizenDto d, @AuthenticationPrincipal org.springframework.security.core.userdetails.UserDetails u){
    return svc.updateMe(d, u.getUsername());
  }
  @GetMapping public Page<CitizenDto> list(@RequestParam(defaultValue="0") int page,
                                           @RequestParam(defaultValue="20") int size){
    return svc.list(PageRequest.of(page,size));
  }
  @GetMapping("/{id}") public CitizenDto get(@PathVariable Long id){ return svc.get(id); }
  @PutMapping("/{id}") @PreAuthorize("hasAnyRole('CITIZEN','ADMIN','DOCTOR')")
  public CitizenDto update(@PathVariable Long id, @RequestBody CitizenDto d){ return svc.update(id,d); }
  @PostMapping("/{id}/verify") @PreAuthorize("hasAnyRole('ADMIN','COMPLIANCE_OFFICER')")
  public CitizenDto verify(@PathVariable Long id, @RequestParam String status, @RequestParam(required=false) String remarks){
    return svc.verifyCitizen(id, status, remarks);
  }
}
