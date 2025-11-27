package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.OnlinePaymentDTO;
import com.ridsys.rsms.DTO.OperatorOnlineDTO;
import com.ridsys.rsms.DTO.SublcoOnlineDTO;
import com.ridsys.rsms.models.OnlinePaymentLog;

@Repository
public interface OnlinePaymentLogRepository extends JpaRepository<OnlinePaymentLog, Long> {
	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getAllOperatorOnlineHistory(String fromdate, String todate);
	
	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getAllOperatorOnlineHistorySpecial(String fromdate, String todate,int gatewayid);

	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getOperatorOnlineHistory(String fromdate, String todate, int operatorid);
	
	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getOperatorOnlineHistorySpecial(String fromdate, String todate, int operatorid,int gatewayid);

	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getSublcoOnlineReportByFromTodateOpidRetailerId(String fromdate, String todate,
			int operatorid, int retailerid);
	
	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getSublcoOnlineReportByFromTodateOpidRetailerIdSpecial(String fromdate, String todate,
			int operatorid, int retailerid,int gatewayid);

	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getSublcoOnlineReportByFromdateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getSublcoOnlineReportByFromdateTodateSpecial(String fromdate, String todate,int gatewayid);
	
	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getSublcoOnlineReportByFromdateTodateOpid(String fromdate, String todate, int operatorid);
	
	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getSublcoOnlineReportByFromdateTodateOpidSpecial(String fromdate, String todate, int operatorid,int gatewayid);

	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getAllSubscriberOnlinePaymentHistoryRecep(String fromdate, String todate, int operatorid,
			int subid);

	@Query(nativeQuery = true)
	List<OnlinePaymentDTO> getAllSubscriberOnlinePaymentHistory(String fromdate, String todate, int operatorid,
			int subid);
	

	@Query(value = "select * from online_payment_log where transaction_id=:transactionid", nativeQuery = true)
	OnlinePaymentLog getbytxnid(String transactionid);

	@Modifying
	@Transactional
	@Query(value = "update online_payment_log set lco_wallet_updated=:status where transaction_id =:transactionid", nativeQuery = true)
	boolean updateWalletStatus(String transactionid, boolean status);

	
	@Modifying
	@Transactional
	@Query(value = "update online_payment_log set status =:status,resp_msg =:resmsg,error_msg =:errormsg,response =:response,t_end_time = now(),remarks=:remarks where user_id=:userid and transaction_id =:transactionid", nativeQuery = true)
	void updatetransaction(String transactionid, int userid, String status, String resmsg, String response, String errormsg, String remarks);
	
	@Modifying
	@Transactional
	@Query(value="update online_payment_log set extra1=:orderid where transaction_id = :transactionid",nativeQuery = true)
	void updateOrder(String orderid,String transactionid);
	
	@Query(value="select * from online_payment_log where extra1=:orderid",nativeQuery = true)
	OnlinePaymentLog getOnlinePaymentLogByOrderId(String orderid);
	
	@Query(value="select*from online_payment_log where transaction_id=:transactionid and (status='Created' or status='Attempted')",nativeQuery = true)
	OnlinePaymentLog getOnlinePaymentLogByTransactionIdStatus(String transactionid);
	
	@Query(value="select*from online_payment_log where user_id=:userid and extra1=:orderid",nativeQuery = true)
	OnlinePaymentLog getOnlinePaymentLogByUseridOrderid(String userid,String orderid);
	
	@Query(value = "select * from online_payment_log where transaction_id=:transactionid and user_id=:userid", nativeQuery = true)
	OnlinePaymentLog getOnlinePaymentLogByTransactionidUserid(String transactionid,String userid);
	
	@Query(value = "select * from online_payment_log where (transaction_id=:transactionid or extra1=:transactionid)", nativeQuery = true)
	OnlinePaymentLog getbyTrnOrOrderid(String transactionid);
	
}
