package com.ridsys.rsms.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.DistributorCommission;
@Repository
public interface DistributorCommissionRepository extends JpaRepository<DistributorCommission, Integer>{

	@Query(value="SELECT CASE WHEN EXISTS (SELECT 1 FROM distributorCommission WHERE operatorid = :opid AND distributorid = :distributorid  AND packageid = :packageid) THEN TRUE  ELSE FALSE  END AS result",nativeQuery = true)
	Integer checkIsUsed(int opid,int distributorid,int packageid);
	
	@Query(value="select coalesce((select coalesce(commission,0.0) as commission  from distributorCommission where operatorid=:opid and distributorid=:distributorid and packageid=:packageid),0.00) as commission",nativeQuery = true)
	Double getDistributorCommission(int opid,int distributorid,int packageid);
	
	@Query(value="select * from distributorCommission where operatorid=:opid and distributorid=:distributorid and packageid=:packageid",nativeQuery = true)
	DistributorCommission getDistributorComm(int opid,int distributorid,int packageid);
	
	@Modifying
	@Transactional
	@Query(value = "update distributorCommission set commission=0.00,updateddate=now() where distributorid=:distributorid",nativeQuery = true)
	Integer UpdateDisCommission(int distributorid);
	
}
