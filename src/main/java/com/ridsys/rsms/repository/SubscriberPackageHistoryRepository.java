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
	List<SubscriberPackHistoryDTO> getSubscriberAddonPackHistoryByFromDateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<SubscriberPackHistoryDTO> getSubscriberAlacarteHistoryByFromDateTodate(String fromdate, String todate);

	@Query(value = "select count(id) as c from subscriber_package_history where id in(select max(id) from subscriber_package_history where date(created_date)<=:tdate group by smartcard) and smartcard in(select smartcard from subscriber_accounts) and date(created_date)<=:tdate and new_package_id=:id and date(expiry_date)>=:tdate", nativeQuery = true)
	int getbasepackagecount(int id, String tdate);
}
