package com.healthnet.repository;
import com.healthnet.entity.CaseUpdate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CaseUpdateRepository extends JpaRepository<CaseUpdate, Long> {
    List<CaseUpdate> findByMedicalCaseIdOrderByDateDesc(Long caseId);
}
