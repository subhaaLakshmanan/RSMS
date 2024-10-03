package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.models.BulkServiceHistory;

@Repository
public interface BulkServiceHistoryRepository extends JpaRepository<BulkServiceHistory, Integer> {
	@Query(nativeQuery = true)
	List<BulkServiceDTO> getFirstimeActivationFilterlist(String remarks, String date);

	@Query(nativeQuery = true)
	List<BulkServiceDTO> getFirstTimeActivationRefresh(String remarks);

	@Query(nativeQuery = true)
	List<BulkServiceDTO> getDeactivationFilterlist(String remarks, String date);

	@Query(nativeQuery = true)
	List<BulkServiceDTO> getDeactivationRefresh(String remarks);
}
