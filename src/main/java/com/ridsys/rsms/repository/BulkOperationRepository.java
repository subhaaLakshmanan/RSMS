package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.BulkOperationDTO;
import com.ridsys.rsms.models.BulkOperation;

@Repository
public interface BulkOperationRepository extends JpaRepository<BulkOperation, Long> {
	@Query(nativeQuery = true)
	List<BulkOperationDTO> getAllSuccessPackageUpdationList();

	@Query(nativeQuery = true)
	List<BulkOperationDTO> getPackageBulkListByOperatoridAndStatus(int operatorid, int status);

	@Query(nativeQuery = true)
	List<BulkOperationDTO> getAllPackageBulkListByOperatoridAndStatus(int operatorid, int status);

	@Query(nativeQuery = true)
	List<BulkOperationDTO> getPackageBulkListByCreatedDateAndStatus(String fromdate, String todate, int status);
	
	@Query(nativeQuery = true)
	List<BulkOperationDTO> getAllPackageBulkListByCreatedDateAndStatus(String fromdate, String todate, int status);


	@Query(nativeQuery = true)
	List<BulkOperationDTO> getPackageBulkListBySearchnameAndStatus(String searchname, int status);
	
	@Query(nativeQuery = true)
	List<BulkOperationDTO> getAllPackageBulkListBySearchnamedAndStatus(String searchname, int status);

	@Query(value="select max(id) as id from bulk_operation",nativeQuery = true)
	Long getMaxBulkId();
}
