package com.healthnet.repository;
import com.healthnet.entity.EpidemiologyData;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EpidemiologyDataRepository extends JpaRepository<EpidemiologyData, Long> {
    List<EpidemiologyData> findByOutbreakIdOrderByDateDesc(Long outbreakId);
}
