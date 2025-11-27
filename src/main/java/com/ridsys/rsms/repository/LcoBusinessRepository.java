package com.ridsys.rsms.repository;

import java.util.List;

//import javax.validation.Valid;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.LcoBusiness;

@Repository
public interface LcoBusinessRepository extends JpaRepository<LcoBusiness, Integer> {

	@Query(value = "SELECT id FROM lco_business  WHERE name =:name", nativeQuery = true)
	Integer findIdByLcoBusinessName(String name);

	Boolean existsByName(String name);

	@Query(value = "select * from lco_business where isactive=true", nativeQuery = true)
	List<LcoBusiness> getAllActiveLcoBusiness();
	
	@Query(value="select id from lco_business limit 1",nativeQuery = true)
	Integer getOnelcoBusinessId();
	
	@Query(value="select id from lco_business where name=:businessname",nativeQuery = true)
	Integer getBusinessidByBusinessname(String businessname);
}
