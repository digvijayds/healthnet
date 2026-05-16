package com.healthnet.service;
import com.healthnet.dto.CaseDto;
import com.healthnet.enums.CaseStatus;
import org.springframework.data.domain.*;
import java.util.List;

public interface CaseService {
  CaseDto create(CaseDto d, String doctorEmail);
  CaseDto updateStatus(Long id, CaseStatus s, String note);
  CaseDto get(Long id);
  Page<CaseDto> list(Pageable p);
  List<CaseDto.CaseUpdateDto> history(Long id);
  Page<CaseDto> listByCitizen(Long citizenId, Pageable p);
}
