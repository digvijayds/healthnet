package com.healthnet.repository;
import com.healthnet.entity.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CitizenRepository extends JpaRepository<Citizen,Long>{
	java.util.Optional<Citizen> findByUserId(Long userId);
}
