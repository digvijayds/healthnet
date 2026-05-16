package com.healthnet.mapper;
import com.healthnet.dto.CaseDto;
import com.healthnet.entity.MedicalCase;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class CaseMapper {
  public CaseDto toDto(MedicalCase c){
    if (c == null) return null;
    CaseDto d = new CaseDto();
    d.setId(c.getId());
    if (c.getCitizen() != null) {
      d.setCitizenId(c.getCitizen().getId());
      if (c.getCitizen().getUser() != null) d.setCitizenName(c.getCitizen().getUser().getFullName());
    }
    if (c.getDoctor() != null) {
      d.setDoctorId(c.getDoctor().getId());
      d.setDoctorName(c.getDoctor().getFullName());
    }
    d.setDisease(c.getDisease());
    d.setDiseaseType(c.getDiseaseType());
    d.setDiagnosis(c.getDiagnosis());
    d.setDiagnosisDate(c.getDiagnosisDate());
    d.setStatus(c.getStatus());
    return d;
  }
}
