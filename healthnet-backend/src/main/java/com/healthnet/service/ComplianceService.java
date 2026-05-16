package com.healthnet.service;
import com.healthnet.dto.ComplianceDto;
import com.healthnet.dto.AuditDto;
import org.springframework.data.domain.*;
import java.util.List;

public interface ComplianceService {
  ComplianceDto create(ComplianceDto d, String officerEmail);
  Page<ComplianceDto> list(Pageable p);
  ComplianceDto get(Long id);
  
  AuditDto scheduleAudit(AuditDto d, String officerEmail);
  List<AuditDto> myAudits(String officerEmail);
  AuditDto updateAudit(Long id, AuditDto d);
}
