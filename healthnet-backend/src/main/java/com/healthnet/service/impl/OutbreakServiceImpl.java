package com.healthnet.service.impl;
import com.healthnet.dto.OutbreakDto;
import com.healthnet.entity.EpidemiologyData;
import com.healthnet.entity.Outbreak;
import com.healthnet.exception.ApiException;
import com.healthnet.mapper.OutbreakMapper;
import com.healthnet.repository.EpidemiologyDataRepository;
import com.healthnet.repository.OutbreakRepository;
import com.healthnet.service.OutbreakService;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class OutbreakServiceImpl implements OutbreakService {
  private final OutbreakRepository repo; 
  private final OutbreakMapper map;
  private final EpidemiologyDataRepository epiRepo;

  public OutbreakServiceImpl(OutbreakRepository r, OutbreakMapper m, EpidemiologyDataRepository er){ 
    this.repo=r; this.map=m; this.epiRepo=er;
  }

  @Override public OutbreakDto create(OutbreakDto d){ return map.toDto(repo.save(map.toEntity(d))); }

  @Override public OutbreakDto update(Long id, OutbreakDto d){
    var o = repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"outbreak"));
    o.setDisease(d.getDisease());
    o.setDiseaseType(d.getDiseaseType());
    o.setLocation(d.getLocation()); 
    o.setStartDate(d.getStartDate());
    o.setEndDate(d.getEndDate()); 
    o.setStatus(d.getStatus()); 
    o.setMetricsJson(d.getMetricsJson());
    return map.toDto(repo.save(o));
  }

  @Override public Page<OutbreakDto> list(Pageable p){ return repo.findAll(p).map(map::toDto); }

  @Override public OutbreakDto get(Long id){ 
    var o = repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"outbreak"));
    OutbreakDto d = map.toDto(o);
    d.setEpidemiologyData(epiRepo.findByOutbreakIdOrderByDateDesc(id).stream().map(e -> {
      OutbreakDto.EpiDataDto ed = new OutbreakDto.EpiDataDto();
      ed.setId(e.getId());
      ed.setMetricsJson(e.getMetricsJson());
      ed.setDate(e.getDate().toString());
      ed.setStatus(e.getStatus());
      return ed;
    }).collect(Collectors.toList()));
    return d;
  }

  @Override public OutbreakDto.EpiDataDto addEpiData(Long outbreakId, OutbreakDto.EpiDataDto d) {
    var o = repo.findById(outbreakId).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"outbreak"));
    EpidemiologyData e = new EpidemiologyData();
    e.setOutbreak(o);
    e.setMetricsJson(d.getMetricsJson());
    e.setStatus(d.getStatus());
    EpidemiologyData saved = epiRepo.save(e);
    
    d.setId(saved.getId());
    d.setDate(saved.getDate().toString());
    return d;
  }
}
