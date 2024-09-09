package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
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
	
	@Query(value="SELECT IF(id >= 1, true, false) AS result FROM smartcard_recharge WHERE smartcard = :smartcard ORDER BY id DESC LIMIT 1",nativeQuery = true)
	boolean checkIsExistsSmartcard(String smartcard);
	
	@Query(value="select * from smartcard_recharge where smartcard=:smartcard order by id desc limit 1",nativeQuery = true)
	smartcardRecharge getSmartcardLastRecord(String smartcard);
	
	@Query(value="select if(log_date<new_expiry_date,true,false)  as result from smartcard_recharge where smartcard=:smartcard order by id desc limit 1",nativeQuery = true)
	boolean checSmartcardPackDate(String smartcard);
	
	@Query(value="SELECT  COALESCE(updated_date, created_date) AS date FROM smartcard_package WHERE smartcard = :smartcard",nativeQuery = true)
	String getUpdatedDateBySmartcard(String smartcard);
	
	
	

}
