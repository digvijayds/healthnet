package com.healthnet.service.impl;
import com.healthnet.dto.CaseDto;
import com.healthnet.entity.*;
import com.healthnet.enums.CaseStatus;
import com.healthnet.exception.ApiException;
import com.healthnet.mapper.CaseMapper;
import com.healthnet.repository.*;
import com.healthnet.service.CaseService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class CaseServiceImpl implements CaseService {
  private final MedicalCaseRepository repo; 
  private final CitizenRepository citizens;
  private final UserRepository users; 
  private final CaseUpdateRepository updates; 
  private final CaseMapper map;
  private final com.healthnet.service.NotificationService notifications;

  public CaseServiceImpl(MedicalCaseRepository r, CitizenRepository c, UserRepository u, CaseUpdateRepository cu, CaseMapper m, com.healthnet.service.NotificationService n){
    this.repo=r; this.citizens=c; this.users=u; this.updates=cu; this.map=m; this.notifications=n;
  }

  @Override public CaseDto create(CaseDto d, String doctorEmail){
    var doc = users.findByEmail(doctorEmail).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"doctor"));
    var cit = citizens.findById(d.getCitizenId()).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"citizen"));
    
    MedicalCase c = new MedicalCase();
    c.setCitizen(cit);
    c.setDoctor(doc);
    c.setDisease(d.getDisease());
    c.setDiseaseType(d.getDiseaseType());
    c.setDiagnosis(d.getDiagnosis());
    if (d.getDiagnosisDate() != null) {
      try {
        c.setDiagnosisDate(LocalDate.parse(d.getDiagnosisDate().toString()));
      } catch (Exception e) {
        c.setDiagnosisDate(LocalDate.now()); // fallback to today
      }
    }
    c.setStatus(d.getStatus() != null ? d.getStatus() : CaseStatus.OPEN);
    
    MedicalCase saved = repo.save(c);
    
    // Auto-create first update
    CaseUpdate cu = new CaseUpdate();
    cu.setMedicalCase(saved);
    cu.setDoctor(doc);
    String initialNote = d.getNotes() != null && !d.getNotes().isBlank()
      ? d.getNotes()
      : "Case opened: " + d.getDiagnosis();
    cu.setNotes(initialNote);
    cu.setStatus(CaseStatus.OPEN);
    updates.save(cu);

    // Notify Epidemiologists (Mock role search for now, broadcast to all EPIs)
    users.findAll().stream()
      .filter(u -> u.getRole() == com.healthnet.enums.Role.EPIDEMIOLOGIST)
      .forEach(epi -> notifications.send(epi.getId(), com.healthnet.enums.NotificationCategory.CASE, "NEW_CASE", "New case reported: " + d.getDisease() + " for patient " + cit.getNationalId()));
    
    return map.toDto(saved);
  }

  @Override public CaseDto updateStatus(Long id, CaseStatus s, String note){
    var c = repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"case"));
    c.setStatus(s);
    
    CaseUpdate cu = new CaseUpdate();
    cu.setMedicalCase(c);
    cu.setDoctor(c.getDoctor());
    cu.setNotes(note);
    cu.setStatus(s);
    updates.save(cu);
    
    return map.toDto(repo.save(c));
  }

  @Override public CaseDto get(Long id){ 
    var c = repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"case"));
    CaseDto d = map.toDto(c);
    d.setUpdates(getHistory(id));
    return d;
  }

  @Override public Page<CaseDto> list(Pageable p){ return repo.findAll(p).map(map::toDto); }

  @Override public Page<CaseDto> listByCitizen(Long citizenId, Pageable p){ 
    return repo.findByCitizenId(citizenId, p).map(map::toDto); 
  }

  @Override public List<CaseDto.CaseUpdateDto> history(Long id){ return getHistory(id); }

  private List<CaseDto.CaseUpdateDto> getHistory(Long id) {
    return updates.findByMedicalCaseIdOrderByDateDesc(id).stream().map(u -> {
      CaseDto.CaseUpdateDto ud = new CaseDto.CaseUpdateDto();
      ud.setId(u.getId());
      if (u.getDoctor() != null) ud.setDoctorName(u.getDoctor().getFullName());
      ud.setNotes(u.getNotes());
      ud.setDate(u.getDate().toString());
      ud.setStatus(u.getStatus());
      return ud;
    }).collect(Collectors.toList());
  }
}
