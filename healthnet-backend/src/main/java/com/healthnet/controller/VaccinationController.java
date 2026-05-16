package com.healthnet.controller;
import com.healthnet.dto.VaccinationDtos.*;
import com.healthnet.service.VaccinationService;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/vaccination")
public class VaccinationController {
  private final VaccinationService svc;
  public VaccinationController(VaccinationService s){ this.svc=s; }
  @PostMapping("/programs") @PreAuthorize("hasRole('ADMIN')")
  public ProgramDto createProgram(@RequestBody ProgramDto d){ return svc.createProgram(d); }
  @GetMapping("/programs")
  public Page<ProgramDto> programs(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
    return svc.listPrograms(PageRequest.of(page,size));
  }
  @PostMapping("/immunizations") @PreAuthorize("hasAnyRole('DOCTOR','ADMIN')")
  public ImmunizationDto record(@RequestBody ImmunizationDto d){ return svc.record(d); }
  @GetMapping("/immunizations")
  public Page<ImmunizationDto> imms(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
    return svc.listImmunizations(PageRequest.of(page,size));
  }
}
