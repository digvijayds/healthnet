package com.healthnet.service;
import com.healthnet.dto.OutbreakDto;
import org.springframework.data.domain.*;
import java.util.List;

public interface OutbreakService {
  OutbreakDto create(OutbreakDto d);
  OutbreakDto update(Long id, OutbreakDto d);
  OutbreakDto get(Long id);
  Page<OutbreakDto> list(Pageable p);
  OutbreakDto.EpiDataDto addEpiData(Long outbreakId, OutbreakDto.EpiDataDto d);
}
