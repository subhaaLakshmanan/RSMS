package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.DTO.OpDashboardRetailerDTO;
import com.ridsys.rsms.models.RetailerMaster;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import javax.persistence.LockModeType;
import javax.transaction.Transactional;

public interface RetailerMasterRepository extends JpaRepository<RetailerMaster,Integer>{

	@Query(value="select count(retailer_id) as count from retailer_master where permission like '%29%' and retailer_id=:retailerid",nativeQuery = true)
	Integer CheckWalletBalance(int retailerid);
	
	@Query(value="select coalesce((select sublco_discount from retailer_master where retailer_id=:retailerid),0) as sublco_discount",nativeQuery = true)
	Integer checkIsSublcoDiscount(int retailerid);
	
//	@Query(value="SELECT  CASE WHEN COUNT(retailer_id) = 1 THEN true ELSE false  END AS balance FROM retailer_master WHERE balance > :balance AND retailer_id = :retailerid",nativeQuery = true)
//	boolean checkRetailerBalance(int retailerid,double balance);
	
	@Query(value="SELECT EXISTS (SELECT 1 FROM retailer_master WHERE balance > :balance AND retailer_id =:retailerid) AS balance",nativeQuery = true)
	Integer checkRetailerBalance(int retailerid,double balance);
	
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
	
	@Query(value="select coalesce((SELECT  if(area_id is null or area_id='NULL' or area_id = '',0,area_id)  AS area_id FROM retailer_master WHERE isactive = true AND retailer_id = :retailerid),'0') as area_id",nativeQuery = true)
	String getAreaidByRetailerId(int retailerid);
	
	@Query(value="select count(contact_no)  as count from retailer_master where contact_no=:contactno",nativeQuery = true)
	Integer getCountByMobileno(String contactno);
	
	@Query(value="select count(password)  as passwordcount from retailer_master where password=:password and retailer_id !=:retailerid",nativeQuery = true)
	Integer getCountByPasswordRetailerid(String password,int retailerid);
	
	@Query(value="select count(password)  as passwordcount from retailer_master where password=:password",nativeQuery = true)
	Integer getCountByPassword(String password);
	
	@Query(value="select count(username)  as usercount from retailer_master where username=:username",nativeQuery = true)
	Integer getCountByUsername(String username);
	
	@Query(value="select coalesce(max(retailer_id),0)  as id from retailer_master",nativeQuery = true)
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
	
	
	@Query(value="select pm.id as pmId,rm.isgst,p.package_id as pack_id,p.order_id,p.package_rate,round((pm.mso_amount+ lc.commission_value),2) +rm.sublco_rate as  sublco_rate,lc.commission_value as lco_commission,lc.id, lc.product_id,pm.product_name, round((pm.mso_amount+ lc.commission_value),2) as mso_amount, rm.sublco_rate as lco_commission_amount,pm.customer_amount,( pm.rate + pm.tax ) as taxwithrate,0 as discount_value from package_master as pm,lco_commission_master as lc,packages as p,sublco_rate as rm where lc.isDistributor=true and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=rm.package_id and rm.operator_id=:operatorid and rm.retailer_id=:retailerid  group by lc.id  union select pm.id as pmId,0 as isgst,p.package_id as pack_id,p.order_id,p.package_rate,round((pm.mso_amount+ lc.commission_value),2) as  sublco_rate,lc.commission_value as lco_commission,lc.id, lc.product_id,pm.product_name,round((pm.mso_amount+ lc.commission_value),2) as mso_amount,0 as lco_commission_amount,pm.customer_amount,( pm.rate + pm.tax ) as taxwithrate,0 as discount_value from lco_commission_master as lc,package_master as pm,packages as p  where  lc.isDistributor=true and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid and pm.is_delete =0 and pm.is_active=1 and  p.order_id=pm.reference_id and pm.type=1  and  p.package_id not in (select package_id from sublco_rate where operator_id=:operatorid and retailer_id=:retailerid)  group by lc.id",nativeQuery = true)
	List<Map<String, Object>>getSublcoDiscountByOpidRetailidLcogroupidDis(int operatorid,int retailerid,int lcogroupid);
	
	
	@Query(value="select pm.id as pmId,rm.isgst,p.package_id as pack_id,p.order_id,p.package_rate,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) +rm.sublco_rate as  sublco_rate,lc.commission_value as lco_commission,lc.id, lc.product_id,pm.product_name, if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount, rm.sublco_rate as lco_commission_amount,pm.customer_amount,( pm.rate + pm.tax ) as taxwithrate,0 as discount_value from package_master as pm,lco_commission_master as lc,packages as p,sublco_rate as rm where lc.isDistributor=false and pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=rm.package_id and rm.operator_id= :operatorid and rm.retailer_id=:retailerid group by lc.id  union select pm.id as pmId,0 as isgst,p.package_id as pack_id,p.order_id,p.package_rate,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as sublco_rate,lc.commission_value as lco_commission,lc.id, lc.product_id,pm.product_name, if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount,0 as lco_commission_amount,pm.customer_amount,( pm.rate + pm.tax ) as taxwithrate,0 as discount_value from lco_commission_master as lc,package_master as pm,packages as p  where lc.isDistributor=false and pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid and pm.is_delete =0 and pm.is_active=1 and  p.order_id=pm.reference_id and pm.type=1  and  p.package_id not in (select package_id from sublco_rate where operator_id=:operatorid and retailer_id=:retailerid)  group by lc.id",nativeQuery = true)
	List<Map<String, Object>>getSublcoDiscountByOpidRetailidLcogroupid(int operatorid,int retailerid,int lcogroupid);
	
	@Query(value="select retailer_id,retailer_name,operator_id from retailer_master where isactive=true and operator_id=:operatorid",nativeQuery = true)
	List<Map<String, Object>> getRetailerlistByopid(int operatorid);
	
	@Query(value="select coalesce(round(balance,2),0) as balance  from retailer_master where retailer_id=:retailerid",nativeQuery = true)
	BigDecimal getBalance(int retailerid);
	
	@Modifying
	@Transactional
	@Query(value="update retailer_master set balance=(balance + :amount),updated_date=now() where retailer_id =:retailerid",nativeQuery = true)
	Integer updateBalance(int retailerid,double amount);
	
	@Query(value="select * from retailer_master where username=:username",nativeQuery = true)
	RetailerMaster getRetailerByUsername(String username);
	
	@Query(value="select count(password)  as passwordcount from retailer_master where password=:password and retailer_id!=:retailerid",nativeQuery = true)
	Integer checkPassword(String password,int retailerid);
	
	@Query(value = "select retailer_name from retailer_master where retailer_id=:retailerid", nativeQuery = true)
	String getRetailerName(int retailerid);
	
	@Query(value="select round(balance,2) as balance from retailer_master where retailer_id=:retailerid",nativeQuery = true)
	BigDecimal getRetailerBalance(int retailerid);
	
	@Query(value="select*from retailer_master where retailer_id=:retailerid",nativeQuery = true)
	RetailerMaster getRetailerByRetailerid(int retailerid);
	
	@Query(value="select count(username)  as usercount from retailer_master where username=:username and retailer_id!=:id",nativeQuery = true)
	Integer checkUsernameId(String username,int id);
	
	@Query(value="select * from retailer_master where hybrid_id=:hybridid",nativeQuery = true)
	RetailerMaster getRetailerByHybridid(Long hybridid);
	
	@Query(value="select coalesce((select coalesce(count(distinct(reference_id)),0) as count from recharge_log where extra1=:retailerid and transaction_remarks2 like :type and date(transaction_date)=date(now()) and extra3='2'),0) as count",nativeQuery = true)
	Integer getRetailerRechargeLimit(int retailerid,String type);
	
	@Query(value="select coalesce((select coalesce(count(id),0) as count from recharge_log where extra1=:retailerid and transaction_remarks2 like :type and date(transaction_date)=date(now())  and extra3='2' and reference_id=:smartcard),0) as count",nativeQuery = true)
	Integer getSmartcardRecahrgeLimitcountByRetaileridType(int retailerid,String type,String smartcard);
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT r FROM RetailerMaster r WHERE r.retailerId = :id")
	RetailerMaster findByRetailerIdForUpdate(int id);
	
}
