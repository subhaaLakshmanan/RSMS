package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.LcoMembershipFUPDTO;
import com.ridsys.rsms.models.operatorMembershipFUP;

import jakarta.transaction.Transactional;
@Repository
public interface operatorMembershipFUPRepository extends JpaRepository<operatorMembershipFUP, Integer>{
operatorMembershipFUP findByOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<LcoMembershipFUPDTO> getlcoMembershipFUPList();

	@Modifying
	@Transactional
	@Query(value = "update operator_membership_FUP set usedCount =(usedCount + :sharecount),updated_date = now()  where operator_id=:operatorid", nativeQuery = true)
	int addUsedCount(int operatorid, int sharecount);

	@Query(value="select id,operator_id,usedCount,shareCount,createdate,updatedate from operator_membership_FUP where id=:id",nativeQuery = true)
	operatorMembershipFUP getLcoMembershipFUPById(int id);
	
	@Modifying
	@Transactional
	@Query(value="update operator_membership_FUP set shareCount=:sharecount,updatedate = now() where operator_id =:operatorid",nativeQuery = true)
	int updateSharecount(int sharecount,int operatorid);
	
}
