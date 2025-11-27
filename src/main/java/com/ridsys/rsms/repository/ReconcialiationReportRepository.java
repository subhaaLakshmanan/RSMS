package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.ReconcialiationDTO;
import com.ridsys.rsms.models.Reconciliationreport;

@Repository
public interface ReconcialiationReportRepository extends JpaRepository<Reconciliationreport,Integer>{

	@Query(nativeQuery = true)
	List<ReconcialiationDTO> getReconciliationreportByFromdateTodate(String fromdate,String todate);
	
}
