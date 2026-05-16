package com.healthnet.mapper;
import com.healthnet.dto.ComplianceDto;
import com.healthnet.entity.ComplianceRecord;
import org.springframework.stereotype.Component;

@Component
public class ComplianceMapper {
  public ComplianceDto toDto(ComplianceRecord c){
    if (c == null) return null;
    ComplianceDto d = new ComplianceDto();
    d.setId(c.getId());
    d.setType(c.getType());
    d.setReferenceId(c.getReferenceId());
    d.setFindings(c.getFindings());
    d.setStatus(c.getStatus());
    if (c.getOfficer() != null) d.setOfficerId(c.getOfficer().getId());
    return d;
  }
}
