package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerRechargeLog;
import com.ridsys.rsms.models.SublcoDetails;

@Repository
public interface RetailerRechargeLogRepository extends JpaRepository<RetailerRechargeLog, Integer> {
	@Query(value = "select * from retailer_recharge_log where  WHERE  retailer_id=:operatorid and smartcard=:smartcard and product_id=:packageid order by id desc limit 1", nativeQuery = true)
	RetailerRechargeLog getbysmartcard_package(String smartcard, int operatorid, int packageid);

	@Query(nativeQuery = true)
	SublcoDetails getSublcoDetails(String smartcard, int packageid, int producttype, String date, int days);

	@Query(value = "select count(id) as count from retailer_recharge_log where retailer_id=:retailerid and transaction_group_type=1 and customer_amt=:amount and (transaction_remark  like :remarks or transaction_id=:transactionid)", nativeQuery = true)
	int checkExistingTransaction(int retailerid, String transactionid, BigDecimal amount, String remarks);
	
	@Query(nativeQuery = true)
	List<OfflinePaymentSublcoDTO>  sublcoofflinepayment(String fromdate,String todate,int lcoid,int retailerid);
	
}
