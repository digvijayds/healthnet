package com.healthnet.service.impl;
import com.healthnet.dto.CitizenDto;
import com.healthnet.entity.Citizen;
import com.healthnet.exception.ApiException;
import com.healthnet.mapper.CitizenMapper;
import com.healthnet.repository.*;
import com.healthnet.service.CitizenService;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

@Service
public class CitizenServiceImpl implements CitizenService {
  private final CitizenRepository repo; private final UserRepository users; private final CitizenMapper map;
  private final ObjectMapper objectMapper = new ObjectMapper();
  public CitizenServiceImpl(CitizenRepository r, UserRepository u, CitizenMapper m){ this.repo=r; this.users=u; this.map=m; }

  @Override public CitizenDto create(CitizenDto d, String email){
    var u = users.findByEmail(email).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"user"));
    var existing = repo.findByUserId(u.getId());
    if (existing.isPresent()) {
      var c = existing.get();
      updateCitizenFields(c, d);
      return map.toDto(repo.save(c));
    }
    Citizen c = new Citizen();
    c.setUser(u);
    updateCitizenFields(c, d);
    return map.toDto(repo.save(c));
  }

  @Override public CitizenDto update(Long id, CitizenDto d){
    var c = repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"citizen"));
    updateCitizenFields(c, d);
    return map.toDto(repo.save(c));
  }

  @Override public CitizenDto updateMe(CitizenDto d, String email) {
    var user = users.findByEmail(email).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "user"));
    var citizen = repo.findByUserId(user.getId()).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "citizen"));
    updateCitizenFields(citizen, d);
    return map.toDto(repo.save(citizen));
  }

  @Override public CitizenDto getMe(String email) {
    var user = users.findByEmail(email).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "user"));
    var citizen = repo.findByUserId(user.getId()).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "citizen"));
    return map.toDto(citizen);
  }

  private void updateCitizenFields(Citizen c, CitizenDto d) {
    c.setNationalId(d.getNationalId());
    c.setPhone(d.getPhone());
    c.setAddress(d.getAddress());
    c.setDob(d.getDob());
    c.setGender(d.getGender());
    c.setContactInfo(d.getContactInfo());
    if (d.getHealthProfile() != null) {
      try { c.setHealthProfileJson(objectMapper.writeValueAsString(d.getHealthProfile())); }
      catch (JsonProcessingException e) { throw new ApiException(HttpStatus.BAD_REQUEST, "Invalid health profile data"); }
    }
  }

  @Override public CitizenDto get(Long id){
    return map.toDto(repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"citizen")));
  }

  @Override public Page<CitizenDto> list(Pageable p){ return repo.findAll(p).map(map::toDto); }

  @Override public CitizenDto verifyCitizen(Long id, String status, String remarks) {
    var c = repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"citizen"));
    try {
      c.setStatus(com.healthnet.enums.Status.valueOf(status));
    } catch(Exception e) {
      throw new ApiException(HttpStatus.BAD_REQUEST, "Invalid status: " + status);
    }
    // Logic for remarks could be saved to a verification log if needed, for now just update status
    return map.toDto(repo.save(c));
  }
}
