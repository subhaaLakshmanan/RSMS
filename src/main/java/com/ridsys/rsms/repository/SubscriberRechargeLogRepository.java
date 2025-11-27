package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SubscriberRechargeLogDTO;
import com.ridsys.rsms.models.SubscriberRechargeLog;




@Repository
public interface SubscriberRechargeLogRepository extends JpaRepository<SubscriberRechargeLog, Long> {
	@Query(value = "select count(id) as count from subscriber_recharge_log where extra1=:transactionid", nativeQuery = true)
	Integer countbytransactionid(String transactionid);

	@Query(value = "select count(id) as count from subscriber_recharge_log where sub_id=:subid and transaction_group_type=1 and lco_amount=:amount and extra1 like :remarks", nativeQuery = true)
	int checkExistingTransaction(int subid, BigDecimal amount, String remarks);
	
	@Query(nativeQuery = true)
	List<SubscriberRechargeLogDTO> getUserRecharge(String fromdate,String todate,String userid,String useragent);
	
	@Query(nativeQuery = true)
	List<SubscriberRechargeLogDTO> getUserRechargeRecep(String fromdate,String todate,String userid,String useragent);
	
//
//	@Query(value="select * from subscriber_recharge_log where smartcard=:smartcard  and extra2=:userid and cas_response='Payment Success' order by id desc limit 1",nativeQuery = true)
//	SubscriberRechargeLog getSubscriberRechargeLogLast(String smartcard,String userid);
	
	@Query(value = "select * from subscriber_recharge_log where smartcard=:smartcard  and extra2=:user_id and cas_response=:response order by id desc limit 1", nativeQuery = true)
	SubscriberRechargeLog get_Last_record(String smartcard, String user_id,String response);
	
	@Query(value="select  sm.operator_id as operatorid,op.operator_name as operatorname,u.mobile_no as mobileno,srl.lco_amount as lcoamount,sub_id as subid,srl.smartcard,product_name as productname,days,customer_amt as customeramount,lco_commission as lcocommission,mso_commission as msocommission,extra2,log_date as logdate,extra1,srl.expiry_date as expirydate,sm.customer_name as customername,sm.mobile_no as submobileno from subscriber_recharge_log as srl join subscriber_mst as sm on sm.id=srl.sub_id join user as u on u.id=srl.extra2 join operator as op on op.operator_id=sm.operator_id where date(log_date)>=:fromdate and date(log_date)<=:todate and status=10 and srl.lco_id=:operatorid and transaction_id is not null",nativeQuery = true)
	List<Map<String, Object>>getUserRechargeReportByFrTodateOpid(String fromdate,String todate,int operatorid);
	
}
