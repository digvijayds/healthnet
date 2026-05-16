package com.healthnet.repository;
import com.healthnet.entity.Immunization;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ImmunizationRepository extends JpaRepository<Immunization,Long>{}
