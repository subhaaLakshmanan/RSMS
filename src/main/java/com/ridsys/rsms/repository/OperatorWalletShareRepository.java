package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.OperatorWalletShare;

@Repository
public interface OperatorWalletShareRepository extends JpaRepository<OperatorWalletShare, Integer> {
	@Query(nativeQuery = true)
	List<OperatorWalletShare> walletsharelistFromdateTodate(String fromdate, String todate, int operatorid);

	@Modifying
	@Transactional
	@Query(value = "INSERT INTO Operator_Wallet_Share (From_operatorId, To_operatorId, Amount, FR_OP_OB, FR_OP_NB, TO_OP_OB, TO_OP_NB, Log_Date, Updated_Date, isupdate, Remarks)VALUES (:fromopid, :toopid, :amount, :fromopoldbalance, :fromopnewbalance, :toopoldbalance, :toopnewbalance, :logdate, :updateddate, :isupdate, :Remarks)", nativeQuery = true)
	Integer saveOperatorWalletShare(int fromopid, int toopid, BigDecimal amount, BigDecimal fromopoldbalance,
			BigDecimal fromopnewbalance, BigDecimal toopoldbalance, BigDecimal toopnewbalance, String logdate,
			String updateddate, boolean isupdate, String Remarks);
	
	@Query(value="select 2 as mode,rl.is_refund as isupdate,rl.id,rl.transaction_date as logdate,rl.extra1 as operatorid,rm.operator_id as opid,rm.retailer_name as name,if(extra2=1,'DEBIT','CREDIT') as type,lco_amount as amount,rl.old_balance as oldbalance,rl.current_balance as newbalance from recharge_log rl,retailer_master rm where rl.extra1=rm.retailer_id  and rl.extra3=9 and date(transaction_date) between :fromdate and :todate union select 1 as mode,isupdate,id,Log_Date as logdate,if(From_operatorId=:operatorid,To_operatorId,From_operatorId) as operatorid,op.operator_id as opid,op.operator_name as name,if(From_operatorId=:operatorid,'DEBIT','CREDIT') as type,amount,if(From_operatorId=:operatorid,FR_OP_OB,TO_OP_OB) as oldbalance,if(From_operatorId=:operatorid,FR_OP_NB,TO_OP_NB) as newbalance from Operator_Wallet_Share,operator op where op.operator_id=(if(From_operatorId=:operatorid,To_operatorId,From_operatorId)) and (From_operatorId=:operatorid or To_operatorId=:operatorid) and date(Log_Date)>=:fromdate and date(Log_Date)<=:todate",nativeQuery = true)
	List<Map<String, Object>>getOpWalletShareReportByFrToDateOpid(String fromdate,String todate,int operatorid);
	
	@Query(value="select id,isupdate,Log_Date as logdate,if(From_operatorId=:operatorid,To_operatorId,From_operatorId) as operatorid,op.operator_name as operatorname,if(From_operatorId=:operatorid,'DEBIT','CREDIT') as type,amount,if(From_operatorId=:operatorid,FR_OP_OB,TO_OP_OB) as oldbalance,if(From_operatorId=:operatorid,FR_OP_NB,TO_OP_NB) as newbalance from Operator_Wallet_Share,operator op where op.operator_id=(if(From_operatorId=:operatorid,To_operatorId,From_operatorId)) and (From_operatorId=:operatorid or To_operatorId=:operatorid) and date(Log_Date)>=:fromdate and date(Log_Date)<=:todate and To_operatorId=:tooperatorid",nativeQuery = true)
	List<Map<String, Object>>getWalletSharReportByFrTodateOpTopid(String fromdate,String todate,int operatorid,int tooperatorid);
	
	@Query(value="select id,isupdate,Log_Date as logdate,if(From_operatorId=:operatorid,To_operatorId,From_operatorId) as operatorid,op.operator_name as operatorname,if(From_operatorId=:operatorid,'DEBIT','CREDIT') as type,amount,if(From_operatorId=:operatorid,FR_OP_OB,TO_OP_OB) as oldbalance,if(From_operatorId=:operatorid,FR_OP_NB,TO_OP_NB) as newbalance from Operator_Wallet_Share,operator op where op.operator_id=(if(From_operatorId=:operatorid,To_operatorId,From_operatorId)) and (From_operatorId=:operatorid or To_operatorId=:operatorid) and date(Log_Date)>=:fromdate and date(Log_Date)<=:todate",nativeQuery = true)
	List<Map<String, Object>>getWalletShareReportByFromdateTodateOpid(String fromdate,String todate,int operatorid);

}
