package com.ridsys.rsms.repository;

import java.math.BigInteger;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.DTO.SmartcardRechargeDTO;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.smartcardRecharge;

public interface SmartcardRechargeRepository extends JpaRepository<smartcardRecharge, Long> {

	boolean existsBySmartcard(String smartcard);

	@Query(value = "select * from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	smartcardRecharge getBySmartcardLastRecord(String smartcard);

	@Query(nativeQuery = true)
	SmartcardRechargeDTO getBaseAddonAlacarte(String channellist);

	@Query(value = "SELECT COALESCE((IF(MAX(id) >= 1, 1, 0)), 0) AS result FROM smartcard_recharge WHERE smartcard = :smartcard", nativeQuery = true)
	int checkIsExistsSmartcard(String smartcard);

	@Query(value = "select * from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	smartcardRecharge getSmartcardLastRecord(String smartcard);

	@Query(value = "select log_date<new_expiry_date as result from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	Long checSmartcardPackDate(String smartcard);

	@Query(value = "select if(new_expiry_date>now(),1,0) as result from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	Integer checkSmartcardExpiryStatus(String smartcard);

	@Query(value = "select if(new_base=0,old_base,new_base) as base from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	String getBase(String smartcard);

	@Query(nativeQuery = true)
	smartcardRecharge getSmartcardRechargeBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	List<smartcardRecharge> getSmartcardRechargeDetails(String smartcard);

	@Query(value = "select new_expiry_date from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	String getExpiryDateBySmartcard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_recharge set smartcard=:newsmartcard,log_date=now(),remarks2=:remarks where smartcard=:oldsmartcard and new_expiry_date>now()", nativeQuery = true)
	Integer updateDefectiveStatus(String newsmartcard, String oldsmartcard, String remarks);
	
	@Query(value = "select coalesce(sub_id,0) as sub_id from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	BigInteger getBysubid(String smartcard);
	

}
