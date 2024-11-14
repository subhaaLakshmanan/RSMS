package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AdMaster;

@Repository
public interface AdMasterRepository extends JpaRepository<AdMaster, Integer> {
	@Query(nativeQuery = true)
	List<AdMaster> getAllAdMasterList();
	
	@Query(nativeQuery = true)
	AdMaster getAdMasterById(int id);
}
