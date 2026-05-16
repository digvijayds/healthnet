package com.healthnet.mapper;
import com.healthnet.dto.CitizenDto;
import com.healthnet.entity.Citizen;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Component;

@Component
public class CitizenMapper {
  private final ObjectMapper objectMapper = new ObjectMapper();
  public CitizenDto toDto(Citizen c){
    if (c == null) return null;
    CitizenDto d = new CitizenDto();
    d.setId(c.getId());
    if (c.getUser() != null) {
      d.setUserId(c.getUser().getId());
      d.setFullName(c.getUser().getFullName());
    }
    d.setNationalId(c.getNationalId());
    d.setPhone(c.getPhone());
    d.setAddress(c.getAddress());
    d.setDob(c.getDob());
    d.setGender(c.getGender());
    d.setContactInfo(c.getContactInfo());
    d.setStatus(c.getStatus());
    try {
      if (c.getHealthProfileJson() != null && !c.getHealthProfileJson().isBlank()) {
        d.setHealthProfile(objectMapper.readValue(c.getHealthProfileJson(), CitizenDto.HealthProfileDto.class));
      }
    } catch (JsonProcessingException e) {
      // ignore invalid JSON stored in DB and leave healthProfile null
    }
    return d;
  }
}
