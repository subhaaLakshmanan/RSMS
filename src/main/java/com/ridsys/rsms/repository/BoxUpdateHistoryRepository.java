package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.smartcardboxidchangeDTO;
import com.ridsys.rsms.models.BoxUpdateHistory;
@Repository
public interface BoxUpdateHistoryRepository extends JpaRepository<BoxUpdateHistory, Integer> {
	@Query(nativeQuery = true)
	List<smartcardboxidchangeDTO> getSmartcardList();
	
	@Query(nativeQuery = true)
	List<smartcardboxidchangeDTO> getBoxidList();
	
	
}
