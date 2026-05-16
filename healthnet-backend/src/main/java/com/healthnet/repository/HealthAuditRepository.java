package com.healthnet.repository;
import com.healthnet.entity.HealthAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HealthAuditRepository extends JpaRepository<HealthAudit, Long> {
    List<HealthAudit> findByOfficerId(Long officerId);
}
