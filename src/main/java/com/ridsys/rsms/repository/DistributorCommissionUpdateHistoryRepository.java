package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.models.DistributorCommissionUpdateHistory;

public interface DistributorCommissionUpdateHistoryRepository extends JpaRepository<DistributorCommissionUpdateHistory, Integer>{

	@Query(value="select*from distributorCommissionUpdateHistory where distributorid=:distributorid",nativeQuery = true)
	List<Map<String, Object>> getDisCommListByDisId(int distributorid);
	
}
