package com.healthnet.service;
import com.healthnet.dto.CitizenDto;
import org.springframework.data.domain.*;
public interface CitizenService {
  CitizenDto create(CitizenDto d, String email);
  CitizenDto update(Long id, CitizenDto d);
  CitizenDto updateMe(CitizenDto d, String email);
  CitizenDto getMe(String email);
  CitizenDto get(Long id);
  Page<CitizenDto> list(Pageable p);
  CitizenDto verifyCitizen(Long id, String status, String remarks);
}
