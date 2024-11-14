package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PlanType;

@Repository
public interface PlanTypeRepository extends JpaRepository<PlanType, Integer> {
	@Query(nativeQuery = true)
	List<PlanType> getActivePlantypeList();
}
