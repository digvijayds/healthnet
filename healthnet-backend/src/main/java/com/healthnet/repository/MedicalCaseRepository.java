package com.healthnet.repository;
import com.healthnet.entity.MedicalCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MedicalCaseRepository extends JpaRepository<MedicalCase,Long>{
  Page<MedicalCase> findByCitizenId(Long citizenId, Pageable pageable);
}
