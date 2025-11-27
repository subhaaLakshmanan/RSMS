package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubscriberOnlinePaymentLog;

@Repository
public interface SubscriberOnlinePaymentLogRepository extends JpaRepository<SubscriberOnlinePaymentLog, Long> {
	@Query(value = "select ol.user_agent as user_agent from subscriber_online_payment_log ol,payment_gateway_master as pm where ol.gateway_id=pm.id and ol.transaction_id=:transactionid", nativeQuery = true)
	String getUseragentBytransactionId(String transactionid);

	@Query(value = "select * from subscriber_online_payment_log where transaction_id=:transactionid", nativeQuery = true)
	SubscriberOnlinePaymentLog getbytxnid(String transactionid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_online_payment_log set status =:status,resp_msg =:resmsg,cas_response=:status,response =:response,t_end_time = now() where sub_id=:subid and transaction_id =:transactionid", nativeQuery = true)
	void updatetransaction(String transactionid, int subid, String status, String resmsg, String response);
	
	
	@Modifying
	@Transactional
	@Query(value = "update subscriber_online_payment_log set status =:status,resp_msg =:resmsg,response =:response,t_end_time = now() where sub_id=:subid and transaction_id =:transactionid", nativeQuery = true)
	void updatetransactionDetails(String transactionid, int subid,String status, String resmsg, String response);
	
	@Query(value = "select mobile_no from subscriber_online_payment_log ol,user as u where u.id=ol.extra2 and ol.transaction_id=:transactionid", nativeQuery = true)
    String getMobileNo(String transactionid);
	
	@Query(value = "select extra2 from subscriber_online_payment_log ol where  ol.transaction_id=:transactionid", nativeQuery = true)
    String getUserid(String transactionid);
		
	@Modifying
	@Transactional
	@Query(value = "update subscriber_online_payment_log set status =:status,resp_msg =:respmsg,t_end_time=now(),response =:response_msg where transaction_id =:transaction_id and extra2=:user_id", nativeQuery = true)
	void updatetransactionUser(String transaction_id, String response_msg, int user_id, String respmsg, String status);
	
	@Query(value="select*from subscriber_online_payment_log where transaction_id=:transactionid and sub_id=:subid",nativeQuery = true)
	SubscriberOnlinePaymentLog getSubscriberOnlinePaymentByTransactionIdSubId(String transactionid,int subid);
	
	@Query(value="select * from subscriber_online_payment_log where extra1=:orderid",nativeQuery = true)
	SubscriberOnlinePaymentLog getSubscriberOnlinePaymentLogByOrderid(String orderid);
	
	@Query(value="select*from subscriber_online_payment_log where transaction_id=:transactionid and (status='Created' or status='Attempted')",nativeQuery = true)
	SubscriberOnlinePaymentLog getSubscriberOnlinePaymentLogByTransactionIdStatus(String transactionid);
	
	@Query(value="select amount from subscriber_online_payment_log where sub_id=:subid and transaction_id=:transactionid",nativeQuery = true)
	BigDecimal getAmount(int subid,String transactionid);
	
	@Query(value="select*from subscriber_online_payment_log where sub_id=:subid and extra1=:orderid",nativeQuery = true)
	SubscriberOnlinePaymentLog getSubscriberOnlinePaymentLogBySubidOrderid(int subid,String orderid);
	
	@Query(value="select id,transaction_id,user_agent from subscriber_online_payment_log where t_start_time >=now()-Interval 5 minute and status not like '%Success%'",nativeQuery = true)
	List<Map<String, Object>>getLast5MinutesSubscriberOnlinePaymentLog();
	
}
