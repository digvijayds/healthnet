package com.healthnet.service.impl;
import com.healthnet.dto.AuditDto;
import com.healthnet.dto.ComplianceDto;
import com.healthnet.entity.ComplianceRecord;
import com.healthnet.entity.HealthAudit;
import com.healthnet.exception.ApiException;
import com.healthnet.mapper.ComplianceMapper;
import com.healthnet.repository.*;
import com.healthnet.service.ComplianceService;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComplianceServiceImpl implements ComplianceService {
  private final ComplianceRecordRepository repo; 
  private final HealthAuditRepository auditRepo;
  private final UserRepository users; 
  private final ComplianceMapper map;

  public ComplianceServiceImpl(ComplianceRecordRepository r, HealthAuditRepository ar, UserRepository u, ComplianceMapper m){ 
    this.repo=r; this.auditRepo=ar; this.users=u; this.map=m; 
  }

  @Override public ComplianceDto create(ComplianceDto d, String officerEmail){
    var off = users.findByEmail(officerEmail).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"officer"));
    ComplianceRecord r = new ComplianceRecord();
    r.setType(d.getType());
    r.setReferenceId(d.getReferenceId());
    r.setFindings(d.getFindings());
    r.setStatus(d.getStatus());
    r.setOfficer(off);
    return map.toDto(repo.save(r));
  }

  @Override public Page<ComplianceDto> list(Pageable p){ return repo.findAll(p).map(map::toDto); }

  @Override public ComplianceDto get(Long id){
    return map.toDto(repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"compliance")));
  }

  @Override public AuditDto scheduleAudit(AuditDto d, String officerEmail) {
    var off = users.findByEmail(officerEmail).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"officer"));
    HealthAudit a = new HealthAudit();
    a.setOfficer(off);
    a.setScope(d.getScope());
    a.setFindings(d.getFindings());
    a.setStatus(d.getStatus());
    HealthAudit saved = auditRepo.save(a);
    return mapToAuditDto(saved);
  }

  @Override public List<AuditDto> myAudits(String officerEmail) {
    var off = users.findByEmail(officerEmail).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"officer"));
    return auditRepo.findByOfficerId(off.getId()).stream().map(this::mapToAuditDto).collect(Collectors.toList());
  }

  @Override public AuditDto updateAudit(Long id, AuditDto d) {
    var a = auditRepo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"audit"));
    a.setFindings(d.getFindings());
    a.setStatus(d.getStatus());
    return mapToAuditDto(auditRepo.save(a));
  }

  private AuditDto mapToAuditDto(HealthAudit a) {
    AuditDto d = new AuditDto();
    d.setId(a.getId());
    if (a.getOfficer() != null) {
      d.setOfficerId(a.getOfficer().getId());
      d.setOfficerName(a.getOfficer().getFullName());
    }
    d.setScope(a.getScope());
    d.setFindings(a.getFindings());
    d.setDate(a.getDate());
    d.setStatus(a.getStatus());
    return d;
  }
}
