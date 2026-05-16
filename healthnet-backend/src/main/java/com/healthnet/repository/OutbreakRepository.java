package com.healthnet.repository;
import com.healthnet.entity.Outbreak;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OutbreakRepository extends JpaRepository<Outbreak,Long>{}
