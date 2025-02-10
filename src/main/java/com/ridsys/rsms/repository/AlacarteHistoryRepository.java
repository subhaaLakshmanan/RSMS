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

	@Query(value = "select count(id) as c from alacarte_history where id in(select max(id) from alacarte_history where date(log_date)<=:date and new_product_id=:id and castype=:castype group by smartcard) and smartcard in(select smartcard from subscriber_accounts) and date(log_date)<=:date and new_product_id=:id and castype=:castype and date(expiry_date)>=:date", nativeQuery = true)
	int getAlacarteCount(int id, String date, int castype);
}
