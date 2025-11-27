package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.TransactionGroupMaster;
@Repository
public interface TransactionGroupMasterRepository extends JpaRepository<TransactionGroupMaster, Integer> {

	@Query(value=" select * from transaction_group_master where user_note='ACTIVE' order by id",nativeQuery = true)
	List<TransactionGroupMaster>getAllActiveTransctionGroupList();
	
}
