package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AlacarteDaysDTO;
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

	@Query(value = "select count(id) as count from alacarte where smartcard=:smartcard and expiry_date > now()", nativeQuery = true)
	Integer getActivealacarteCountbysmartcard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update alacarte set smartcard =:newsmartcard where smartcard=:oldsmartcard and expiry_date>now()", nativeQuery = true)
	Integer replace_smartcard(String newsmartcard, String oldsmartcard);
	
	
	@Query(nativeQuery = true)
	List<AlacarteSubscriptionDTO> getAsonDateReceptionActiveAlacarteSubscriptionReport(String date);

	@Query(nativeQuery = true)
	List<AlacarteSubscriptionDTO> getAsonDateReceptionDeactiveAlacarteSubscriptionReport(String date);

	@Query(nativeQuery = true)
	List<AlacarteDaysDTO>getAllDays(int channelid,int castype,String startdate);
	
	@Query(nativeQuery = true)
	List<AlacarteDaysDTO>getAllBaseDays(int packageid,String date,int castype,String startdate);
	
	@Query(nativeQuery = true)
	List<AlacarteDaysDTO>getAllAlacarteDays(int packageid,String date,int castype,String startdate);
	
	@Query(nativeQuery = true)
	List<AlacarteDaysDTO>getAllBasePackDays(int packageid,String startdate,String date);
	
	@Query(nativeQuery = true)
	List<AlacarteSubscriptionDTO> getAsonDateReceptionCaswiseActiveAlacarteSubscriptionReport(String date,int castype);
	
	@Query(nativeQuery = true)
	List<AlacarteSubscriptionDTO> getAsonDateReceptionCaswiseDeactiveAlacarteSubscriptionReport(String date,int castype);
	
	@Query(nativeQuery = true)
	List<AlacarteSubscriptionDTO> getAsonDateActiveCasewiseAlacarteSubscriptionReport(String date,int castype);
	
	@Query(nativeQuery = true)
	List<AlacarteSubscriptionDTO> getAsonDateDectiveCasewiseAlacarteSubscriptionReport(String date,int castype);

	@Query(nativeQuery = true)
	List<AlacarteDaysDTO>getAllAddonDays(int packageid,String date,String startdate);
	
	@Query(nativeQuery = true)
	List<AlacarteDaysDTO>getBasePackAllDays(int packageid,int castype,String startdate);
}
