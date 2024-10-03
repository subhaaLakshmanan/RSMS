package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SmartcardSuspend;

import jakarta.transaction.Transactional;
@Repository
public interface SmartcardSuspendRepository extends JpaRepository<SmartcardSuspend, Integer>{
	@Query(value="select * from smartcard_suspend where smartcard=:smartcard and issuspend=1 order by id desc limit 1", nativeQuery = true)
	SmartcardSuspend getBySmartcard(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE smartcard_suspend set updated_date = now(),issuspend =0,resume_by =:resumeby,ip=:ip, extra1=:extra1,extra2=:extra2  where id =:id and smartcard =:smartcard", nativeQuery = true)
	void update(String smartcard,String ip,String resumeby,int id,String extra1,String extra2);
	
	
}
