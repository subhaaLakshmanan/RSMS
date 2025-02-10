package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SubscriberRechargeLogDTO;
import com.ridsys.rsms.models.SubscriberRechargeLog;




@Repository
public interface SubscriberRechargeLogRepository extends JpaRepository<SubscriberRechargeLog, Long> {
	@Query(value = "select count(id) as count from subscriber_recharge_log where extra1=:transactionid", nativeQuery = true)
	int countbytransactionid(String transactionid);

	@Query(value = "select count(id) as count from subscriber_recharge_log where sub_id=:subid and transaction_group_type=1 and lco_amount=:amount and extra1 like :remarks", nativeQuery = true)
	int checkExistingTransaction(int subid, BigDecimal amount, String remarks);
	
	@Query(nativeQuery = true)
	List<SubscriberRechargeLogDTO> getUserRecharge(String fromdate,String todate,String userid,String useragent);
	
	@Query(nativeQuery = true)
	List<SubscriberRechargeLogDTO> getUserRechargeRecep(String fromdate,String todate,String userid,String useragent);
	

}
