package com.healthnet.controller;
import com.healthnet.dto.CaseDto;
import com.healthnet.enums.CaseStatus;
import com.healthnet.service.CaseService;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/v1/cases")
public class CaseController {
  private final CaseService svc;
  public CaseController(CaseService s){ this.svc=s; }

  @PostMapping @PreAuthorize("hasRole('DOCTOR')")
  public CaseDto create(@RequestBody CaseDto d, @AuthenticationPrincipal UserDetails u){
    return svc.create(d, u.getUsername());
  }

  @PatchMapping("/{id}/status") @PreAuthorize("hasRole('DOCTOR')")
  public CaseDto status(@PathVariable Long id, @RequestBody Map<String,String> body){
    return svc.updateStatus(id, CaseStatus.valueOf(body.get("status")), body.getOrDefault("note",""));
  }

  @GetMapping("/citizen/{citizenId}") public Page<CaseDto> listByCitizen(@PathVariable Long citizenId,
                                        @RequestParam(defaultValue="0") int page,
                                        @RequestParam(defaultValue="20") int size){
    return svc.listByCitizen(citizenId, PageRequest.of(page,size));
  }

  @GetMapping public Page<CaseDto> list(@RequestParam(defaultValue="0") int page,
                                        @RequestParam(defaultValue="20") int size){
    return svc.list(PageRequest.of(page,size));
  }

  @GetMapping("/{id}") public CaseDto get(@PathVariable Long id){ return svc.get(id); }

  @GetMapping("/{id}/updates") 
  public List<CaseDto.CaseUpdateDto> updates(@PathVariable Long id){ return svc.history(id); }
}
