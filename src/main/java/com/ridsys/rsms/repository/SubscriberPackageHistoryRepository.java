package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.models.SubscriberPackageHistory;

@Repository
public interface SubscriberPackageHistoryRepository extends JpaRepository<SubscriberPackageHistory, Integer> {
	@Query(nativeQuery = true)
	List<SubscriberPackHistoryDTO> getSubscriberPackHistoryByFromDateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<SubscriberPackHistoryDTO> getSubscriberAllPackHistoryByFromDateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<SubscriberPackHistoryDTO> getSubscriberAddonPackHistoryByFromDateTodate(String fromdate,String todate);
	
	@Query(nativeQuery = true)
	List<SubscriberPackHistoryDTO> getSubscriberAlacarteHistoryByFromDateTodate(String fromdate,String todate);
}
