package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.BulkRequestMaster;

@Repository
public interface BulkRequestMasterRepository extends JpaRepository<BulkRequestMaster, Integer>{
	@Query(value="select status from bulk_request_master  where operator_id =:operatorid and useragent=9 and status=1 order by id desc limit 1",nativeQuery = true)
	Integer getBulkServiceStatusByOperatorId(int operatorid);
}
