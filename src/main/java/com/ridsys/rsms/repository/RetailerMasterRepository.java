package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.DTO.OpDashboardRetailerDTO;
import com.ridsys.rsms.models.RetailerMaster;

import java.util.List;

import javax.transaction.Transactional;

public interface RetailerMasterRepository extends JpaRepository<RetailerMaster,Integer>{

	@Query(value="select count(retailer_id) as count from retailer_master where permission like '%29%' and retailer_id=:retailerid",nativeQuery = true)
	int CheckWalletBalance(int retailerid);
	
	@Query(value="select sublco_discount from retailer_master where retailer_id=:retailerid",nativeQuery = true)
	Integer checkIsSublcoDiscount(int retailerid);
	
	@Query(value="SELECT  CASE WHEN COUNT(retailer_id) = 1 THEN true ELSE false  END AS balance FROM retailer_master WHERE balance > :balance AND retailer_id = :retailerid",nativeQuery = true)
	boolean checkRetailerBalance(int retailerid,double balance);
	
	RetailerMaster getByRetailerId(int retailerid);
	
	@Query(nativeQuery = true)
	RetailerMaster getRetailerMasterByRetailerId(int retailerid);
	
	@Query(nativeQuery = true)
	RetailerMaster getRetailerPermissionByRetailerId(int retailerid);

	@Modifying
	@Transactional
	@Query(value = "UPDATE retailer_master set balance=:amount WHERE retailer_id=:retailerid", nativeQuery = true)
	Integer CreditBalance(int retailerid, double amount);
	
	@Query(nativeQuery = true)
	List<RetailerMaster>getAllRetailerByOperatorId(int operatorid);
	
	@Query(value="SELECT  CASE WHEN area_id IS NULL OR area_id = '' THEN 0 ELSE area_id  END AS area_id FROM retailer_master WHERE isactive = true AND retailer_id = :retailerid",nativeQuery = true)
	String getAreaidByRetailerId(int retailerid);
	
	@Query(value="select count(contact_no)  as count from retailer_master where contact_no=:contactno",nativeQuery = true)
	Integer getCountByMobileno(String contactno);
	
	@Query(value="select count(password)  as passwordcount from retailer_master where password=:password and retailer_id !=:retailerid",nativeQuery = true)
	Integer getCountByPasswordRetailerid(String password,int retailerid);
	
	@Query(value="select count(password)  as passwordcount from retailer_master where password=:password",nativeQuery = true)
	Integer getCountByPassword(String password);
	
	@Query(value="select max(retailer_id)  as id from retailer_master",nativeQuery = true)
	Integer getMaxRetailerId();
	
	@Query(value="select count(contact_no)  as mobile_count from retailer_master where contact_no =:contactno and retailer_id !=:retailerid",nativeQuery = true)
	Integer getCountByMobilenoRetailerId(String contactno,int retailerid);
	
	@Modifying
	@Transactional
	@Query(value="update retailer_master set isactive=:isactive where retailer_id=:retailerid",nativeQuery = true)
	Integer updateIsactive(int retailerid,boolean isactive);
	
	@Modifying
	@Transactional
	@Query(value="update retailer_master set area_id=:arealist where retailer_id=:retailerid",nativeQuery = true)
	Integer UdpateAreaId(String arealist,int retailerid);
	
	@Modifying
	@Transactional
	@Query(value="update retailer_master set permission=:permission where retailer_id=:retailerid",nativeQuery = true)
	Integer UpdatePermission(String permission,int retailerid);
	
	@Modifying
	@Transactional
	@Query(value="update retailer_master set payment_id = :paymentid where retailer_id =:retailerid",nativeQuery = true)
	Integer UpdatePaymentId(int retailerid,int paymentid);
	
	@Query(value="select operator_id from retailer_master where retailer_id=:retailerid",nativeQuery = true)
	Integer getOperatorId(int retailerid);
	
	
	@Query(nativeQuery = true)
	List<OpDashboardRetailerDTO>getRetailerListByOperatorId(int operatorid);
	
	@Query(nativeQuery = true)
	List<RetailerMaster>getAllRetailerNameIdByOperatorId(int operatorid);
	
}
