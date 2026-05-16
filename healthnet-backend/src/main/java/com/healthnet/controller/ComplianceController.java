package com.healthnet.controller;
import com.healthnet.dto.AuditDto;
import com.healthnet.dto.ComplianceDto;
import com.healthnet.service.ComplianceService;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/v1/compliance")
public class ComplianceController {
  private final ComplianceService svc;
  public ComplianceController(ComplianceService s){ this.svc=s; }

  @PostMapping @PreAuthorize("hasRole('COMPLIANCE_OFFICER')")
  public ComplianceDto create(@RequestBody ComplianceDto d, @AuthenticationPrincipal UserDetails u){
    return svc.create(d, u.getUsername());
  }

  @GetMapping @PreAuthorize("hasAnyRole('COMPLIANCE_OFFICER','AUDITOR','ADMIN')")
  public Page<ComplianceDto> list(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
    return svc.list(PageRequest.of(page,size));
  }

  @GetMapping("/{id}") public ComplianceDto get(@PathVariable Long id){ return svc.get(id); }

  @PostMapping("/audits") @PreAuthorize("hasRole('COMPLIANCE_OFFICER')")
  public AuditDto scheduleAudit(@RequestBody AuditDto d, @AuthenticationPrincipal UserDetails u){
    return svc.scheduleAudit(d, u.getUsername());
  }

  @GetMapping("/audits/mine") @PreAuthorize("hasRole('COMPLIANCE_OFFICER')")
  public List<AuditDto> myAudits(@AuthenticationPrincipal UserDetails u){
    return svc.myAudits(u.getUsername());
  }

  @PatchMapping("/audits/{id}") @PreAuthorize("hasRole('COMPLIANCE_OFFICER')")
  public AuditDto updateAudit(@PathVariable Long id, @RequestBody AuditDto d){
    return svc.updateAudit(id, d);
  }
}
