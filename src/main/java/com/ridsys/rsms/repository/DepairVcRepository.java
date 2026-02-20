package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.DepairDTO;
import com.ridsys.rsms.models.DepairVc;

@Repository
public interface DepairVcRepository extends JpaRepository<DepairVc,Integer>{

	
	@Query(nativeQuery = true)
	List<DepairDTO> getDepairReport();
}
