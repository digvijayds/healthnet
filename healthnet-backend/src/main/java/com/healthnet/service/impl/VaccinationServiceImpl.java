package com.healthnet.service.impl;
import com.healthnet.dto.VaccinationDtos.*;
import com.healthnet.entity.*;
import com.healthnet.exception.ApiException;
import com.healthnet.mapper.VaccinationMapper;
import com.healthnet.repository.*;
import com.healthnet.service.VaccinationService;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class VaccinationServiceImpl implements VaccinationService {
  private final VaccinationProgramRepository programs; private final ImmunizationRepository imms;
  private final CitizenRepository citizens; private final VaccinationMapper map;
  public VaccinationServiceImpl(VaccinationProgramRepository p, ImmunizationRepository i, CitizenRepository c, VaccinationMapper m){
    this.programs=p; this.imms=i; this.citizens=c; this.map=m;
  }

  @Override public ProgramDto createProgram(ProgramDto d){ return map.toDto(programs.save(map.toEntity(d))); }

  @Override public Page<ProgramDto> listPrograms(Pageable p){ return programs.findAll(p).map(map::toDto); }

  @Override public ImmunizationDto record(ImmunizationDto d){
    var c = citizens.findById(d.getCitizenId()).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"citizen"));
    var pr = programs.findById(d.getProgramId()).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"program"));
    Immunization i = new Immunization();
    i.setCitizen(c);
    i.setProgram(pr);
    i.setAdministeredDate(d.getAdministeredDate());
    i.setBatchNumber(d.getBatchNumber());
    i.setDoseNumber(d.getDoseNumber());
    return map.toDto(imms.save(i));
  }

  @Override public Page<ImmunizationDto> listImmunizations(Pageable p){ return imms.findAll(p).map(map::toDto); }
}
