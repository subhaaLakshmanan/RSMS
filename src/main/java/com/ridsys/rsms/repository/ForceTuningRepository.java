package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.ForceTuningDTO;
import com.ridsys.rsms.models.ForceTuning;
@Repository
public interface ForceTuningRepository extends JpaRepository<ForceTuning, Integer> {
@Query(nativeQuery = true)
List<ForceTuningDTO>getAllForceTuningData();
	
}
