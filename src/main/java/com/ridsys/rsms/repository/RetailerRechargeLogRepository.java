package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerRechargeLog;
import com.ridsys.rsms.models.SublcoDetails;

@Repository
public interface RetailerRechargeLogRepository extends JpaRepository<RetailerRechargeLog, Integer> {
	@Query(value = "select * from retailer_recharge_log where  retailer_id=:operatorid and smartcard=:smartcard and product_id=:packageid order by id desc limit 1", nativeQuery = true)
	RetailerRechargeLog getbysmartcard_package(String smartcard, int operatorid, int packageid);

	@Query(nativeQuery = true)
	SublcoDetails getSublcoDetails(String smartcard, int packageid, int producttype, String date, int days);

	@Query(value = "select count(id) as count from retailer_recharge_log where retailer_id=:retailerid and transaction_group_type=1 and customer_amt=:amount and (transaction_remark  like :remarks or transaction_id=:transactionid)", nativeQuery = true)
	int checkExistingTransaction(int retailerid, String transactionid, BigDecimal amount, String remarks);

	@Query(nativeQuery = true)
	List<OfflinePaymentSublcoDTO> sublcoofflinepayment(String fromdate, String todate, int lcoid, int retailerid);

	@Query(value = "select * from retailer_recharge_log where   payment_mode=:paymentmode and lco_id=:operatorid and retailer_id=:retailerid order by id desc limit 1", nativeQuery = true)
	RetailerRechargeLog getbyOpidRetailidPayMode(int paymentmode, int operatorid, int retailerid);

	@Query(value = "select coalesce(round(sum(rl.customer_amt),2),0) as customer_amount from retailer_recharge_log rl  where rl.retailer_id=:retailerid and transaction_group_type in (2,3,4) and is_refund=0 and date(rl.log_date)=date(date_add(now(),interval :days day))", nativeQuery = true)
	BigDecimal getTodayRechargeAmount(int retailerid, int days);

	@Query(nativeQuery = true)
	List<OfflinePaymentSublcoDTO> sublcoWalletShartereportByFrToDateOpid(String fromdate, String todate, int lcoid);

	@Query(value = "select rl.id,rl.is_refund as isupdate,rm.operator_id as operatorid,if(extra2=1,'DEBIT','CREDIT') as type,rl.transaction_date as transactiondate,rl.extra1,rm.retailer_name as retailername,rl.old_balance as oldbalance,rl.current_balance as currentbalance,lco_amount as lcoamount from recharge_log rl join retailer_master rm on rl.extra1=rm.retailer_id  where  rl.extra1=:retailerid and extra3=9 and date(transaction_date) between :fromdate and :todate", nativeQuery = true)
	List<Map<String, Object>> getRetailerWalletShareReporByFrToDateRetailerid(String fromdate, String todate,
			int retailerid);

	@Query(value = "select rl.id,rl.is_refund as isupdate,rm.operator_id as operatorid,if(extra2=1,'DEBIT','CREDIT') as type,rl.transaction_date as transactiondate,rl.extra1,rm.retailer_name as retailername,rl.old_balance as oldbalance,rl.current_balance as currentbalance,lco_amount as lcoamount from recharge_log rl join retailer_master rm on rl.extra1=rm.retailer_id  where  rl.extra3=9 and date(transaction_date) between :fromdate and :todate", nativeQuery = true)
	List<Map<String, Object>> getRetailerWalletShareReporByFrTodate(String fromdate, String todate);

	@Query(value = "select coalesce(round(new_balance,2),0) as openingbalance from retailer_recharge_log where retailer_id=:operatorid and date(log_date)<:fromdate order by id desc limit 1", nativeQuery = true)
	BigDecimal getOpeningBalance(String fromdate, int operatorid);

	@Query(value = "select coalesce(round(new_balance,2),0) as closingbalance from retailer_recharge_log where retailer_id=:operatorid and date(log_date)<=:todate order by id desc limit 1", nativeQuery = true)
	BigDecimal getClosingBalance(String todate, int operatorid);

	@Query(value = "select coalesce(sum(rl.customer_amt),0) as totalcredit from retailer_recharge_log as rl where rl.retailer_id=:operatorid  and date(rl.log_date) >=:fromdate and   date(rl.log_date)<=:todate  and rl.is_refund=true", nativeQuery = true)
	BigDecimal gettotalCredit(String fromdate, String todate, int operatorid);

	@Query(value = "select  sum(rl.customer_amt) as DEBIT from retailer_recharge_log as rl where  rl.retailer_id=:operatorid  and date(rl.log_date) >=:fromdate and   date(rl.log_date)<=:todate and rl.is_refund=false", nativeQuery = true)
	BigDecimal gettotalDebit(String fromdate, String todate, int operatorid);

	@Query(value = "select distinct(rl.smartcard) as smartcard,sm.customer_name as customer_name,sm.mobile_no as mobile_no,sa.boxid as boxid,sm.address as address from retailer_recharge_log as rl,subscriber_accounts sa,subscriber_mst sm where rl.lco_id=:opid and sm.id=sa.sub_id and sa.smartcard=rl.smartcard and  date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and  retailer_id=:retailerid  order by rl.log_date desc", nativeQuery = true)
	List<Map<String, Object>> getRechargeLogDetailsByFrToDateOpidRetId(String fromdate, String todate, int opid,
			int retailerid);

	@Query(value = "select coalesce(round((sum(rl.lco_amount)),2),0) as lco_amount from retailer_recharge_log as rl join subscriber_accounts as sa on sa.smartcard=rl.smartcard join subscriber_mst as sm on sm.id=sa.sub_id  where   rl.lco_id=:opid and  date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and rl.is_refund=0 and retailer_id=:retailerid order by rl.log_date desc", nativeQuery = true)
	BigDecimal getTotalamountByFrToDateOpidRetId(String fromdate, String todate, int opid, int retailerid);

	@Query(value = "select coalesce(round((sum(rl.customer_amt)),2),0) as lco_amount from retailer_recharge_log as rl  join subscriber_accounts as sa on sa.smartcard=rl.smartcard join  subscriber_mst as sm on sm.id=sa.sub_id where rl.lco_id=:opid and date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and rl.transaction_group_type=:type  and rl.is_refund=0 and retailer_id=:retailerid order by rl.log_date desc", nativeQuery = true)
	BigDecimal getBaseAmountByFrToDateOpidRetId(String fromdate, String todate, int opid, int retailerid, int type);

	@Query(value = "select coalesce(round((sum(rl.customer_amt)),2),0) as tamt from retailer_recharge_log as rl where   rl.lco_id=:opid and date(rl.log_date) >=:fromdate and date(rl.log_date)<=:todate and rl.retailer_id=:retailerid", nativeQuery = true)
	BigDecimal getTotalCustomerAmountByFrTodateOpidRetId(String fromdate, String todate, int opid, int retailerid);

	@Query(value = "select distinct(rl.reference_id) as smartcard,sm.customer_name as customer_name,sm.mobile_no as mobile_no,sa.boxid as boxid,sm.address as address from recharge_log as rl join subscriber_accounts sa sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where rl.operator_id=:opid and  date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.is_refund=0 and extra1=:retailerid and extra3=4  order by rl.transaction_date desc", nativeQuery = true)
	List<Map<String, Object>> getRechargeDetailsByFrToDateOpidUserAgent(String fromdate, String todate, int opid,int retailerid);

	@Query(value="select coalesce(round((sum(rl.lco_amount)),2),0) as lco_amount from recharge_log as rl , subscriber_mst as sm,subscriber_accounts as sa where sa.smartcard=rl.reference_id and  rl.operator_id=:opid and sa.sub_id=sm.id and date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.is_refund=0 and extra1=:retailerid order by rl.transaction_date desc",nativeQuery = true)
	BigDecimal getTotalamountByFrToDateOpidRetIdUseragent(String fromdate,String todate,int opid,int retailerid);
	
	@Query(value="select coalesce(round((sum(rl.customer_amount)),2),0) as lco_amount from recharge_log as rl join subscriber_accounts as sa on sa.smartcard=rl.reference_id join subscriber_mst as sm on sm.id=sa.sub_id where  rl.operator_id=:opid and  date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.transaction_group_type=:type  and rl.is_refund=0 and extra1=:retailerid order by rl.transaction_date desc",nativeQuery = true)
	BigDecimal getBaseAmountByFrToDateOpidRetIdUseragent(String fromdate,String todate,int opid,int retailerid,int type);
	
	@Query(value="select round(SUM(round(rl.customer_amount-rl.subscriber_discount,2)),2) as tamt from recharge_log as rl where rl.is_refund=0 and rl.operator_id=:opid and date(rl.transaction_date) >=:fromdate and date(rl.transaction_date)<=:todate and rl.extra1=:retailerid and  extra3=4",nativeQuery = true)
	BigDecimal getTotalCustomeramountbyFrToDateOpidRetIdUseragent(String fromdate,String todate,int opid,int retailerid);
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,coalesce(rl.tax,0) as tax,coalesce(rl.product_id,0) as product_id,coalesce(round(rl.customer_amt),0) as customer_amount,coalesce(rl.is_refund,0) as is_refund,coalesce(round(rl.lco_amount,2),0) as lco_amount,coalesce(rl.smartcard,'-') as smartcard,coalesce(rl.log_date,'-') as log_date,coalesce(rl.days,0) as days,coalesce(rl.lco_commission,0) as lco_commission,rl.transaction_group_type,coalesce(pm.product_name,'-') as product_name,coalesce(rl.expiry_date,'-') as expiry_date,coalesce(tgm.transaction_group,'-') as transaction_group  from retailer_recharge_log as rl,package_master as pm,transaction_group_master tgm where rl.smartcard=:smartcard and rl.lco_id=:opid and date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and pm.id=rl.product_id and rl.transaction_group_type=tgm.id and rl.retailer_id=:retailerid",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsBySmartOpidFrToDate(String fromdate,String todate,String smartcard,int opid,int retailerid);
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,coalesce(rl.tax,0) as tax,coalesce(rl.package_id,0) as product_id,coalesce(round(rl.customer_amount-rl.subscriber_discount,2),0) as customer_amount,coalesce(rl.is_refund,0) as is_refund,coalesce(round(rl.lco_amount,2),0) as lco_amount,coalesce(rl.reference_id,'-') as smartcard,coalesce(rl.transaction_date,'-') as log_date,coalesce(rl.days,0) as days,coalesce(rl.lco_commission,0) as lco_commission,rl.transaction_group_type,coalesce(pm.product_name,'-') as product_name,coalesce(rl.expiry_date,'-') as expiry_date,coalesce(tgm.transaction_group,'-') as transaction_group  from recharge_log as rl,package_master as pm,transaction_group_master tgm where rl.reference_id=:smartcard and rl.is_refund=0 and rl.operator_id=:opid and date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and pm.id=rl.package_id and rl.transaction_group_type=tgm.id and rl.extra3=4 and rl.extra1=:retailerid",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsBySmartOpidFrToDateUseragent(String fromdate,String todate,String smartcard,int opid,int retailerid);
	
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,coalesce(rl.tax,0) as tax,coalesce(rl.product_id,0) as product_id,coalesce(round(rl.customer_amt),0) as customer_amount,coalesce(rl.is_refund,0) as is_refund,coalesce(round(rl.lco_amount,2),0) as lco_amount,coalesce(rl.smartcard,'-') as smartcard,coalesce(rl.log_date,'-') as log_date,coalesce(rl.days,0) as days,coalesce(rl.lco_commission,0) as lco_commission,rl.transaction_group_type,coalesce(pm.product_name,'-') as product_name,coalesce(rl.expiry_date,'-') as expiry_date,coalesce(tgm.transaction_group,'-') as transaction_group  from retailer_recharge_log as rl,package_master as pm,transaction_group_master tgm where rl.smartcard=:smartcard and rl.lco_id=:opid and date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and pm.id=rl.product_id and rl.transaction_group_type=tgm.id and rl.retailer_id=:retailerid and rl.is_refund=:isrefund",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsBySmartOpidFrToDateStatus(String fromdate,String todate,String smartcard,int opid,int retailerid,boolean isrefund);
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,coalesce(rl.tax,0) as tax,coalesce(rl.package_id,0) as product_id,coalesce(round(rl.customer_amount-rl.subscriber_discount,2),0) as customer_amount,coalesce(rl.is_refund,0) as is_refund,coalesce(round(rl.lco_amount,2),0) as lco_amount,coalesce(rl.reference_id,'-') as smartcard,coalesce(rl.transaction_date,'-') as log_date,coalesce(rl.days,0) as days,coalesce(rl.lco_commission,0) as lco_commission,rl.transaction_group_type,coalesce(pm.product_name,'-') as product_name,coalesce(rl.expiry_date,'-') as expiry_date,coalesce(tgm.transaction_group,'-') as transaction_group  from recharge_log as rl,package_master as pm,transaction_group_master tgm where rl.reference_id=:smartcard and rl.is_refund=0 and rl.operator_id=:opid and date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and pm.id=rl.package_id and rl.transaction_group_type=tgm.id and rl.extra3=4 and rl.extra1=:retailerid and rl.is_refund=:isrefund",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsBySmartOpidFrToDateUseragentStatus(String fromdate,String todate,String smartcard,int opid,int retailerid,boolean isrefund);
	
	@Query(value = "select distinct(rl.smartcard) as smartcard,sm.customer_name as customer_name,sm.mobile_no as mobile_no,sa.boxid as boxid,sm.address as address from retailer_recharge_log as rl,subscriber_accounts sa,subscriber_mst sm where rl.lco_id=:opid and sm.id=sa.sub_id and sa.smartcard=rl.smartcard and  date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and  retailer_id=:retailerid and rl.is_refund=:isrefund  order by rl.log_date desc", nativeQuery = true)
	List<Map<String, Object>> getRechargeLogDetailsByFrToDateOpidRetIdStatus(String fromdate, String todate, int opid,
			int retailerid,boolean isrefund);
	
	@Query(value = "select distinct(rl.reference_id) as smartcard,sm.customer_name as customer_name,sm.mobile_no as mobile_no,sa.boxid as boxid,sm.address as address from recharge_log as rl join subscriber_accounts sa sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where rl.operator_id=:opid and  date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.is_refund=0 and extra1=:retailerid and extra3=4  and rl.is_refund=:isrefund order by rl.transaction_date desc", nativeQuery = true)
	List<Map<String, Object>> getRechargeDetailsByFrToDateOpidUserAgentStatus(String fromdate, String todate, int opid,int retailerid,boolean isrefund);
	
	@Query(value = "SELECT coalesce(GROUP_CONCAT(max_id ORDER BY max_id ASC SEPARATOR ','),0) AS idlist FROM (SELECT MAX(id) AS max_id FROM retailer_recharge_log WHERE  smartcard = :referenceid and is_refund=false AND product_id in :productlist GROUP BY product_id) AS subquery", nativeQuery = true)
	String getMaxIdBySmartcardAndProductList(String referenceid, List<Integer> productlist);
	
	@Query(value = "select sum(customer_amt/days) as msoamount from retailer_recharge_log where id in :idList", nativeQuery = true)
	Double getperdaymsoamount(List<Integer> idList);
}
