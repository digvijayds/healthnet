package com.healthnet.service;
import com.healthnet.dto.VaccinationDtos.*;
import org.springframework.data.domain.*;
public interface VaccinationService {
  ProgramDto createProgram(ProgramDto d);
  Page<ProgramDto> listPrograms(Pageable p);
  ImmunizationDto record(ImmunizationDto d);
  Page<ImmunizationDto> listImmunizations(Pageable p);
}
