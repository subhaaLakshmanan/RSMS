package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.OperatorWalletShare;
@Repository
public interface OperatorWalletShareRepository extends JpaRepository<OperatorWalletShare, Integer>{
	 @Query(nativeQuery = true)
	 List<OperatorWalletShare> walletsharelistFromdateTodate(String fromdate,String todate,int operatorid);






}
