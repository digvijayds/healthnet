package com.healthnet.mapper;
import com.healthnet.dto.VaccinationDtos.*;
import com.healthnet.entity.*;
import org.springframework.stereotype.Component;

@Component
public class VaccinationMapper {
  public ProgramDto toDto(VaccinationProgram p){
    if (p == null) return null;
    return new ProgramDto(p.getId(), p.getName(), p.getVaccine(), p.getStartDate(), p.getEndDate(), p.getStatus());
  }
  public VaccinationProgram toEntity(ProgramDto d){
    if (d == null) return null;
    VaccinationProgram p = new VaccinationProgram();
    p.setId(d.getId());
    p.setName(d.getName());
    p.setVaccine(d.getVaccine());
    p.setStartDate(d.getStartDate());
    p.setEndDate(d.getEndDate());
    p.setStatus(d.getStatus());
    return p;
  }
  public ImmunizationDto toDto(Immunization i){
    if (i == null) return null;
    return new ImmunizationDto(i.getId(), i.getCitizen() != null ? i.getCitizen().getId() : null, i.getProgram() != null ? i.getProgram().getId() : null, i.getAdministeredDate(), i.getBatchNumber(), i.getDoseNumber());
  }
}
