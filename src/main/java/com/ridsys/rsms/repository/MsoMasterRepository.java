package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.MsoMaster;

@Repository
public interface MsoMasterRepository extends JpaRepository<MsoMaster, Integer> {
	@Query(value = "select*from mso_master", nativeQuery = true)
	MsoMaster getMsoMasterDetails();

	@Query(value = "select isemi from mso_master", nativeQuery = true)
	boolean checkEmi();
	
	@Query(value="select*from mso_master where mso_userid=:userid and mso_master_password=:password",nativeQuery = true)
	MsoMaster getMsoMasterDetailsByMsouseridAndMsomasterpassword(String userid,String password);

	
	@Query(value="select bulk_start as command from mso_master",nativeQuery = true)
	String getBulkStart();
	
	@Query(value="select bulk_stop as command from mso_master",nativeQuery = true)
	String getBulkStop();
}
