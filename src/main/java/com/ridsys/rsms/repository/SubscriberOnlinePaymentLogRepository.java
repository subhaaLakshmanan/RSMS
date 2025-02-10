package com.ridsys.rsms.repository;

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
	boolean updatetransaction(String transactionid, int subid, String status, String resmsg, String response);
	
	@Query(value = "select mobile_no from subscriber_online_payment_log ol,user as u where u.id=ol.extra2 and ol.transaction_id=:transactionid", nativeQuery = true)
    String getMobileNo(String transactionid);

}
