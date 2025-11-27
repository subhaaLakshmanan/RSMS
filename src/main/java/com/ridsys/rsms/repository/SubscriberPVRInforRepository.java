package com.ridsys.rsms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubscriberPvrInfo;

import javax.transaction.Transactional;

@Repository
public interface SubscriberPVRInforRepository extends JpaRepository<SubscriberPvrInfo, Integer> {
	@Query(value = "select*from  subscriber_pvr_info where smartcard=:smartcard", nativeQuery = true)
	SubscriberPvrInfo getPVRInfo(String smartcard);
	
	@Query(value="select count(id) as count from subscriber_pvr_info where smartcard=:smartcard",nativeQuery = true)
	int CheckPvrCountBySmartcard(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value="update  subscriber_pvr_info set pvr_support = :pvrstatus , updated_date = now() where smartcard=:smartcard",nativeQuery = true)
	int UpdatePvrstatus(String smartcard,boolean pvrstatus);

	@Query(value = "select coalesce((select coalesce(pvr_support,0) as pvr_support from  subscriber_pvr_info where smartcard=:smartcard),0) as pvr_support", nativeQuery = true)
	Integer  getPVRStatus(String smartcard);
	
	
}
