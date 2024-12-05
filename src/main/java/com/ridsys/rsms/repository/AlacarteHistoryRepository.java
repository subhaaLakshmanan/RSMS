package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AlacarteSubscriptionDTO;
import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.models.AlacarteHistory;
@Repository
public interface AlacarteHistoryRepository extends JpaRepository<AlacarteHistory, Integer> {
	
		@Query(nativeQuery = true)
		List<AlacarteSubscriptionDTO> getAsonDateActiveAlacarteSubscriptionReport(String date);
		
		@Query(nativeQuery = true)
		List<AlacarteSubscriptionDTO> getAsonDateDectiveAlacarteSubscriptionReport(String date);
}
