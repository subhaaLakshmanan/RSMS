package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.DistributorCommission;
@Repository
public interface DistributorCommissionRepository extends JpaRepository<DistributorCommission, Integer>{

	@Query(value="SELECT CASE WHEN EXISTS (SELECT 1 FROM distributorCommission WHERE operatorid = :opid AND distributorid = :distributorid  AND packageid = :packageid) THEN TRUE  ELSE FALSE  END AS result",nativeQuery = true)
	Integer checkIsUsed(int opid,int distributorid,int packageid);
	
	@Query(value="select commission  from distributorCommission where operatorid=:opid and distributorid=:distributorid and packageid=:packageid",nativeQuery = true)
	Double getDistributorCommission(int opid,int distributorid,int packageid);
}
