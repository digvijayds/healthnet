package com.healthnet.controller;
import com.healthnet.dto.OutbreakDto;
import com.healthnet.service.OutbreakService;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/outbreaks")
public class OutbreakController {
  private final OutbreakService svc;
  public OutbreakController(OutbreakService s){ this.svc=s; }

  @PostMapping @PreAuthorize("hasAnyRole('EPIDEMIOLOGIST','ADMIN')")
  public OutbreakDto create(@RequestBody OutbreakDto d){ return svc.create(d); }

  @PutMapping("/{id}") @PreAuthorize("hasAnyRole('EPIDEMIOLOGIST','ADMIN')")
  public OutbreakDto update(@PathVariable Long id, @RequestBody OutbreakDto d){ return svc.update(id,d); }

  @GetMapping("/{id}") public OutbreakDto get(@PathVariable Long id){ return svc.get(id); }

  @GetMapping public Page<OutbreakDto> list(@RequestParam(defaultValue="0") int page,
                                            @RequestParam(defaultValue="20") int size){
    return svc.list(PageRequest.of(page,size));
  }

  @PostMapping("/{id}/epi-data") @PreAuthorize("hasRole('EPIDEMIOLOGIST')")
  public OutbreakDto.EpiDataDto addEpiData(@PathVariable Long id, @RequestBody OutbreakDto.EpiDataDto d){
    return svc.addEpiData(id, d);
  }
}
