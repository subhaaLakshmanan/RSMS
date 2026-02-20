package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.OperatorStreamData;

@Repository
public interface OperatorStreamDataRepository  extends JpaRepository<OperatorStreamData,Integer>{

	Boolean existsByOperatorid(int operatorid);
	
	@Query(value = "select if(count(id)=0,'true','false') as value from OperatorStreamData where streamurl=:streamurl and id!=:id", nativeQuery = true)
	boolean checkStreamUrl(String streamurl, int id);
	
	@Query(value = "select count(*) as count from OperatorStreamData where id=:id", nativeQuery = true)
	int existsById(int id);

	 @Query(value = "select os.id,os.operatorid as operatorid, os.streamurl, o.operator_name as  operatorname FROM OperatorStreamData os JOIN operator o ON os.operatorid = o.operator_id", nativeQuery = true)
	    List<Object[]> getOperatorStreamRawData();
}
