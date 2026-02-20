package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.StreamDetails;

@Repository
public interface StreamDetailsRepository extends JpaRepository<StreamDetails,Integer>{

	Boolean existsByStreamurl(String streamurl);
	
	@Query(value = "select if(count(id)=0,'true','false') as value from StreamDetails where streamurl=:streamurl and id!=:id", nativeQuery = true)
	boolean checkStreamUrl(String streamurl, int id);
	
	@Query(value = "select count(*) as count from StreamDetails where id=:id", nativeQuery = true)
	int existsById(int id);
}
