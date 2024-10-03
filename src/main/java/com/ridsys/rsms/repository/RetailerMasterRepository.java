package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.models.RetailerMaster;

import jakarta.transaction.Transactional;

public interface RetailerMasterRepository extends JpaRepository<RetailerMaster,Integer>{

	@Query(value="select count(retailer_id) as count from retailer_master where permission like '%29%' and retailer_id=:retailerid",nativeQuery = true)
	int CheckWalletBalance(int retailerid);
	
	@Query(value="select sublco_discount from retailer_master where retailer_id=:retailerid",nativeQuery = true)
	Integer checkIsSublcoDiscount(int retailerid);
	
	@Query(value="SELECT  CASE WHEN COUNT(retailer_id) = 1 THEN true ELSE false  END AS balance FROM retailer_master WHERE balance > :balance AND retailer_id = :retailerid",nativeQuery = true)
	boolean checkRetailerBalance(int retailerid,double balance);
	
	RetailerMaster getByRetailerId(int retailerid);

	@Modifying
	@Transactional
	@Query(value = "UPDATE retailer_master set balance=:amount WHERE retailer_id=:retailerid", nativeQuery = true)
	void CreditBalance(int retailerid, double amount);
}
