package com.healthnet.repository;
import com.healthnet.entity.ComplianceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ComplianceRecordRepository extends JpaRepository<ComplianceRecord,Long>{}
