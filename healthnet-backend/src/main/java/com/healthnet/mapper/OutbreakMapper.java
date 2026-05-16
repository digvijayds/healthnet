package com.healthnet.mapper;
import com.healthnet.dto.OutbreakDto;
import com.healthnet.entity.Outbreak;
import org.springframework.stereotype.Component;

@Component
public class OutbreakMapper {
  public OutbreakDto toDto(Outbreak o){
    if (o == null) return null;
    OutbreakDto d = new OutbreakDto();
    d.setId(o.getId());
    d.setDisease(o.getDisease());
    d.setDiseaseType(o.getDiseaseType());
    d.setLocation(o.getLocation());
    d.setStartDate(o.getStartDate());
    d.setEndDate(o.getEndDate());
    d.setStatus(o.getStatus());
    d.setMetricsJson(o.getMetricsJson());
    return d;
  }
  public Outbreak toEntity(OutbreakDto d){
    if (d == null) return null;
    Outbreak o = new Outbreak();
    o.setId(d.getId());
    o.setDisease(d.getDisease());
    o.setDiseaseType(d.getDiseaseType());
    o.setLocation(d.getLocation());
    o.setStartDate(d.getStartDate());
    o.setEndDate(d.getEndDate());
    o.setStatus(d.getStatus());
    o.setMetricsJson(d.getMetricsJson());
    return o;
  }
}
