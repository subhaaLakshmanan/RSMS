package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import com.ridsys.rsms.DTO.ActiveExpiryCountDifferenceDTO;
import com.ridsys.rsms.DTO.AmountListDTO;
import com.ridsys.rsms.DTO.BillDTO;
import com.ridsys.rsms.DTO.LcoModelwiseActiveSubCountDTO;
import com.ridsys.rsms.DTO.OpDashboardCancelSubDTO;
import com.ridsys.rsms.DTO.OperatorDashboardRechargeDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.RechargeLogDeductionDTO;
import com.ridsys.rsms.DTO.RechargeLogHistoryDTO;
import com.ridsys.rsms.DTO.SublcoReportDTO;
import com.ridsys.rsms.models.RechargeLog;

import javax.transaction.Transactional;

public interface RechargeLogRepository extends JpaRepository<RechargeLog, Integer> {

	@Query(value = "SELECT * FROM recharge_log  WHERE reference_id=:smartcard order by id desc limit 1", nativeQuery = true)
	RechargeLog findRecentLogBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeDetailsForPieChart(int packageid, int operatorid);

	@Query(value = "select coalesce(round(sum(lco_amount),2),0) as amount from recharge_log where operator_id=:operatorid and transaction_group_type=:packageid and date(transaction_date)>=:firstday", nativeQuery = true)
	Double getTotalRechargeAmountByOpidAndPackidAndFirstday(int packageid, int operatorid, String firstday);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeDetailsforBarchart(int packageid, int operatorid);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeListByFromdateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeListByFromdateTodateOpid(String fromdate, String todate, int operatorid);

	@Query(value = "SELECT CASE WHEN MAX(bill_no) > 0 THEN MAX(bill_no) ELSE 0 END AS count FROM recharge_log  WHERE year(transaction_date) = :year AND (month(transaction_date) > 3 OR :month <= 3)", nativeQuery = true)
	int getMaxBillNo(int month, int year);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeDetaislByTransactionDateAndTransactionGroupType(String date, int type);

	@Query(value = "select coalesce(round(sum(lco_amount),2),0) as total from recharge_log as rl join operator op on rl.operator_id=op.operator_id where date(transaction_date)=:date and transaction_group_type=:type", nativeQuery = true)
	double getTotalRechargeAmountByTransactionDateAndTransactionGroupType(String date, int type);

	@Query(value = "SELECT COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE DATE(transaction_date) = :date AND transaction_group_type = :type AND is_refund = 1", nativeQuery = true)
	double getTotalDeductAmountByTransactionDateAndTransactionGroupType(String date, int type);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeDetailsByYearMonthAndTransactionGroupType(int month, int year, int type);

	@Query(value = "select COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on  rl.operator_id=op.Operator_ID where month(transaction_date)=:month and year(transaction_date)=:year and transaction_group_type=:type  and  is_refund=1", nativeQuery = true)
	double getTotalDeductAmountByMonthYearAndTransactionGroupType(int month, int year, int type);

	@Query(value = "select COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on rl.operator_id=op.Operator_ID  where month(rl.transaction_date)=:month  and year(rl.transaction_date)=:year and transaction_group_type=:type", nativeQuery = true)
	double getTotalRechargeAmountByMonthYearTransactionGrouptype(int month, int year, int type);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeDetailsByYearAndTransactionGroupType(int year, int type);

	@Query(value = "select COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on rl.operator_id=op.Operator_ID  where year(transaction_date)=:year and transaction_group_type=:type", nativeQuery = true)
	double getTotalRechargeAmountByYearAndTransactionGroupType(int year, int type);

	@Query(value = "select  COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on rl.operator_id=op.Operator_ID where year(transaction_date)=:year and transaction_group_type=:type and is_refund=1", nativeQuery = true)
	double getTotalDeductAmountByYearAndTransactionGroupType(int year, int type);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRefundDetailsByreferenceIdAndTransactionGroupTypeAndOperatorid(String referenceid, int type,
			int operatorid);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRefundDetailsByTransactionGroupTypeAndOperatorid(int operatorid, int type);

	@Query(value = "select*from recharge_log where id=:id", nativeQuery = true)
	RechargeLog getById(int id);

	@Modifying
	@Transactional
	@Query(value = "update recharge_log set is_refund=:isrefund,is_refund_type=:isrefundtype ,is_refund_remarks=:refundremarks,refund_date=now()  where id =:id", nativeQuery = true)
	int UpdateRechargeLogIsRefundAmount(boolean isrefund, String isrefundtype, String refundremarks, int id);

	@Query(value = "SELECT coalesce(rl.expiry_date,'0') FROM recharge_log rl JOIN package_master pm ON pm.id = rl.package_id WHERE rl.reference_id = :smartcard  AND pm.type = 1 AND rl.days > 0 AND rl.extra2 > 0 ORDER BY rl.id DESC LIMIT 1", nativeQuery = true)
	String getExpiryDateBySmartcard(String smartcard);

	@Query(value = "select CASE WHEN rl.extra1 IS NULL OR rl.extra1 = '' OR rl.extra1 = 'NULL' THEN 0 ELSE rl.extra1 end as extra1 from recharge_log rl,package_master pm where rl.reference_id=:smartcard and pm.id=rl.package_id and pm.type=:type and days > 0 order by rl.id desc limit 1", nativeQuery = true)
	String getRetailerIdBySmartcardType(String smartcard, int type);

	@Query(value = "SELECT GROUP_CONCAT(max_id ORDER BY max_id ASC SEPARATOR ',') AS idlist FROM (SELECT MAX(id) AS max_id FROM recharge_log WHERE  reference_id = :referenceid and is_refund=false AND find_in_set(package_id,:productlist) GROUP BY package_id) AS subquery", nativeQuery = true)
	String getMaxIdBySmartcardAndProductList(String referenceid, String productlist);

	@Query(value = "SELECT coalesce(GROUP_CONCAT(max_id ORDER BY max_id ASC SEPARATOR ','),0) AS idlist FROM (SELECT MAX(id) AS max_id FROM recharge_log WHERE  reference_id = :referenceid and is_refund=false AND package_id in :productlist GROUP BY package_id) AS subquery", nativeQuery = true)
	String getMaxIdBySmartcardAndProductList(String referenceid, List<Integer> productlist);

	@Query(value = "SELECT max(rl.id) as id FROM recharge_log rl WHERE rl.reference_id = :smartcard AND find_in_set(rl.package_id,:channellist) and rl.is_refund=false GROUP BY rl.package_id", nativeQuery = true)
	List<Integer> findMaxIdsBySmartcard(String smartcard, String channellist);

	@Query(value = "SELECT max(rl.id) as id FROM recharge_log rl WHERE rl.reference_id = :smartcard AND rl.package_id in :channellist and rl.is_refund=false GROUP BY rl.package_id", nativeQuery = true)
	List<Integer> findMaxIdsBySmartcard(String smartcard, List<Integer> channellist);

	@Query(value = "select group_concat(id) as id from recharge_log where id in(SELECT max(rl.id) as id FROM recharge_log rl WHERE rl.reference_id = :smartcard AND find_in_set(rl.package_id,:channellist) and rl.is_refund=false GROUP BY rl.package_id)", nativeQuery = true)
	String findMaxIdsBySmartcardChanlist(String smartcard, String channellist);

	@Query(value = "select group_concat(id) as id from recharge_log where id in(SELECT max(rl.id) as id FROM recharge_log rl WHERE rl.reference_id = :smartcard AND rl.package_id in :channellist and rl.is_refund=false GROUP BY rl.package_id)", nativeQuery = true)
	String findMaxIdsBySmartcardChanlist(String smartcard, List<Integer> channellist);

	@Query(value = "select sum(lco_amount/days) as msoamount from recharge_log where id in :idList", nativeQuery = true)
	Double getperdaymsoamount(List<Integer> idList);

	@Query(value = "select sum(lco_commission/days) as msoamount from recharge_log where id in :idList", nativeQuery = true)
	double getperdaylcoamount(List<Integer> idList);

//	@Query(value = "select coalesce((SELECT CASE WHEN rl.extra1 IS NULL OR rl.extra1 = '' OR rl.extra1 = 'NULL' THEN 0 ELSE rl.extra1 end as extra1 FROM recharge_log rl JOIN package_master pm ON pm.id = rl.package_id WHERE rl.reference_id = :smartcard AND pm.type = :type AND rl.days > 0 and rl.extra3=4 ORDER BY rl.id DESC  LIMIT 1),'0') as extra1", nativeQuery = true)
//	String getRetailerIdByRechargeDoneByRetailer(String smartcard, int type);
	
	@Query(value = "select coalesce((SELECT IF(rl.extra3 = 4,CASE WHEN rl.extra1 IS NULL OR rl.extra1 = '' OR rl.extra1 = 'NULL' THEN 0 ELSE rl.extra1 END, 0) AS extra1 FROM recharge_log rl JOIN package_master pm ON pm.id = rl.package_id WHERE rl.reference_id = :smartcard  AND pm.type = :type  AND rl.days > 0  ORDER BY rl.id DESC  LIMIT 1),0) as extra1", nativeQuery = true)
	String getRetailerIdByRechargeDoneByRetailer(String smartcard, int type);

	@Query(value = "SELECT * FROM recharge_log  WHERE  operator_id=:operatorid and reference_id=:smartcard and package_id=:packageid order by id desc limit 1", nativeQuery = true)
	RechargeLog getbysmartcard_package(String smartcard, int operatorid, int packageid);

	@Query(value = "select coalesce(operator_id,0)  as opid from recharge_log  where reference_id =:smartcard  and package_id=:packageid order by id desc limit 1 ", nativeQuery = true)
	int getByOperatoridInRechargelog(String smartcard, int packageid);

	@Query(value = "select coalesce((select expiry_date from recharge_log rl,package_master pm where rl.reference_id=:smartcard and pm.id=rl.package_id and pm.type=1 and rl.days>0 and rl.extra2>0 order by rl.id desc limit 1),0) as expiry_date", nativeQuery = true)
	String GetExpiryDateInRechargeLog(String smartcard);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeLogBySmartcardProductList(String smartcard, String productlist);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeLogListByMonthYearSmartcard(int month, int year, String smartcard);

	@Query(value = "SELECT r.reference_id, r.package_id, r.lco_amount,ROUND(SUM(r.customer_amount), 2) AS customeramount FROM recharge_log r WHERE r.reference_id = :smartcard AND MONTH(r.transaction_date) = :month AND YEAR(r.transaction_date) = :year AND r.transaction_group_type = 2 GROUP BY r.reference_id, r.package_id, r.lco_amount;", nativeQuery = true)
	RechargeLog getTotalPackageAmountByMonthYearSmartcard(int month, int year, String smartcard);

	@Query(value = "SELECT r.reference_id, r.package_id, r.lco_amount,ROUND(SUM(r.customer_amount), 2) AS customeramount FROM recharge_log r WHERE r.reference_id = :smartcard AND MONTH(r.transaction_date) = :month AND YEAR(r.transaction_date) = :year AND r.transaction_group_type = 3 GROUP BY r.reference_id, r.package_id, r.lco_amount;", nativeQuery = true)
	RechargeLog getTotalAddonamountByMonthYearSmartcard(int month, int year, String smartcard);

	@Query(value = "SELECT r.reference_id, r.package_id, r.lco_amount,ROUND(SUM(r.customer_amount), 2) AS customeramount FROM recharge_log r WHERE r.reference_id = :smartcard AND MONTH(r.transaction_date) = :month AND YEAR(r.transaction_date) = :year AND r.transaction_group_type = 4 GROUP BY r.reference_id, r.package_id, r.lco_amount", nativeQuery = true)
	RechargeLog getTotalAlacarteamountByMonthYearSmartcard(int month, int year, String smartcard);

	@Query(value = "SELECT coalesce(ROUND(SUM(rl.customer_amount)),0.00) AS mso_net_amount FROM recharge_log AS rl JOIN package_master AS pm ON rl.package_id = pm.id JOIN packages AS pk ON pm.reference_id = pk.order_id WHERE DATE(rl.transaction_date) >= :fromdate AND DATE(rl.transaction_date) <= :todate AND rl.transaction_group_type = :type AND rl.is_refund = 0 AND rl.operator_id = :operatorid AND pk.is_fta =:isfta", nativeQuery = true)
	Double getAllFtaBaseAmountByOperatorFromdateTodateIsFtaAndType(int operatorid, String fromdate, String todate,
			boolean isfta, int type);

	@Query(value = "select coalesce(round(sum(lco_amount)),0.00) as mso_net_amount from recharge_log as rl where  date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.transaction_group_type =:type and rl.is_refund=0  and rl.operator_id=:operatorid", nativeQuery = true)
	Double getFtaBaseAmountByOperatorFromdateTodateAndType(int operatorid, String fromdate, String todate, int type);

	@Query(nativeQuery = true)
	List<SublcoReportDTO> getRechargeListByFromdateTodateRetailerIdAndOperatorId(String fromdate, String todate,
			int retailerid, int operatorid);

	@Query(nativeQuery = true)
	List<SublcoReportDTO> getRechargeListByMonthYearRetailerIdAndOperatorId(int month, int year, int retailerid,
			int operatorid);

	@Query(value = "select sum(lco_amount/days) as msoamount from recharge_log where find_in_set(id,:idList)", nativeQuery = true)
	Double getperdaymsoamount(String idList);

	@Query(value = "select sum(lco_commission/days) as msoamount from recharge_log where find_in_set(id,:idList)", nativeQuery = true)
	Double getperdayLcoCommission(String idList);

	@Query(value = "select sum(lco_commission/days) as msoamount from recharge_log where id in :idList", nativeQuery = true)
	Double getperdayLcoCommission(List<Integer> idList);

	@Query(value = "select rl.bill_no as count from recharge_log rl,package_master pm where rl.reference_id=:smartcard and pm.id=rl.package_id and pm.type=1 and days > 0 and isDistributor=true order by rl.id desc limit 1", nativeQuery = true)
	Integer getCountBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	List<OperatorDashboardRechargeDTO> getOpDashboardRechargeReportReceptionByOpidMonthAndYear(int month, int year,
			int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardRechargeDTO> getOpDashboardRechargeReportAllByOpidMonthAndYear(int month, int year,
			int operatorid);

	@Query(nativeQuery = true)
	List<OpDashboardCancelSubDTO> getCancelsubReportByFromdateTodateOpId(String fromdate, String todate,
			int operatorid);

	@Query(nativeQuery = true)
	List<RechargeLogDeductionDTO> getRechargelogDeductionChequeByMonthYearOpidType(int month, int year, int operatorid,
			int type);

	@Query(nativeQuery = true)
	List<RechargeLogDeductionDTO> getRechargelogDeductionCashOrAccountReport(int month, int year, int operatorid,
			int type, int paymenttype);

	@Query(nativeQuery = true)
	List<RechargeLogDeductionDTO> getRechargelogAccountTransferReport(int month, int year, int operatorid, int type);

	@Query(nativeQuery = true)
	List<RechargeLogDeductionDTO> getRechargelogAllReport(int month, int year, int operatorid, int type);

	@Query(nativeQuery = true)
	BillDTO getBillReport(int id);

	@Query(nativeQuery = true)
	List<AmountListDTO> getAmountListByDateOpid(String date, int operatorid);

	@Query(nativeQuery = true)
	List<AmountListDTO> getAmountListByMonthYearOpid(int month, int year, int operatorid);

	@Query(nativeQuery = true)
	List<AmountListDTO> getAmountListByYearOpid(int year, int operatorid);

	@Query(nativeQuery = true)
	List<AmountListDTO> getRefundListByDateOpid(String date, int operatorid);

	@Query(nativeQuery = true)
	List<AmountListDTO> getRefundListByMonthYearOpid(int month, int year, int operatorid);

	@Query(nativeQuery = true)
	List<AmountListDTO> getRefundListByYearOpid(int year, int operatorid);

	@Query(value = "select coalesce(round(sum(rl.lco_amount),2),0.00) as total from recharge_log as rl join operator as op where date(rl.transaction_date)=:date and  transaction_group_type=6 and  rl.operator_id=op.Operator_ID and rl.operator_id=:operatorid and is_refund=1;", nativeQuery = true)
	BigDecimal getRefundAmountByDateOpid(String date, int operatorid);

	@Query(value = "select coalesce(round(sum(rl.lco_amount),2),0.00) as total from recharge_log as rl join operator as op where month(rl.transaction_date)=:month and year(transaction_date)=:year and  transaction_group_type=6 and  rl.operator_id=op.Operator_ID and rl.operator_id=:operatorid and is_refund=1;", nativeQuery = true)
	BigDecimal getRefundAmountByMonthYearOpid(int month, int year, int operatorid);

	@Query(value = "select coalesce(round(sum(rl.lco_amount),2),0.00) as total from recharge_log as rl join operator as op where year(transaction_date)=:year and  transaction_group_type=6 and  rl.operator_id=op.Operator_ID and rl.operator_id=:operatorid and is_refund=1;", nativeQuery = true)
	BigDecimal getRefundAmountByYearOpid(int year, int operatorid);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getAllOperatorReLogByFromdateTodate(String fromdate, String todate);// all operator
																									// recharge log by
																									// fromdate todate

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getOperatorReLogByFromdateTodateOpid(String fromdate, String todate, int operatorid);// operatorwise
																														// formdate
																														// and
																														// todate

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogReceptionByFromdateTodateOpidRetailer(String fromdate, String todate,
			int operatorid, int retailerid);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByFromdateTodateOpidRetailer(String fromdate, String todate, int operatorid,
			int retailerid);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogReceptionByFromdateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByFromdateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogReceptionByOperatorFromdateTodate(String fromdate, String todate,
			int operatorid);
	
	

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByOperatorSubidFromdateTodate(String fromdate, String todate,
			int lcoid,int subid);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getSubReLogAllByOperatorFromdateTodate(String fromdate, String todate,
			int lcoid);
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByOperatorFromdateTodate(String fromdate, String todate, int operatorid);
	////

	@Query(nativeQuery = true)
	List<RechargeLogDTO> excludingGSTMonthwiseOP(int month, int year, int operatorid, int type, int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> excludingGSTMonthwiseWithoutOP(int month, int year, int type, int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> excludingGSTDatewiseOP(String fromdate, String todate, int operatorid, int type,
			int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> excludingGSTDatewiseWithoutOP(String fromdate, String todate, int type, int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTMonthwiseAll(int month, int year, int operatorid, int type, int reporttype);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTMonthwiseAllSpecial(int month, int year, int operatorid, int type, int reporttype);
	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTMonthwiseOffline(int month, int year, int operatorid, int type, int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTDatewiseAll(String fromdate, String todate, int operatorid, int type,
			int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTDatewiseAllSpecial(String fromdate, String todate, int operatorid, int type,
			int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTDatewiseOffline(String fromdate, String todate, int operatorid, int type,
			int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> Paymentdetails(int month, int year);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> PaymentdetailsAJK(int month, int year);
	
	@Query(name = "RechargeLog.PaymentdetailsYearlyAJK",nativeQuery =  true)
	List<RechargeLogDTO> PaymentdetailsYearlyAJK(@RequestParam("year") int year);
	
	@Query(name="RechargeLog.PaymentdetailsYearly",nativeQuery = true)
	List<RechargeLogDTO> PaymentdetailsYearly(@RequestParam("year")int year);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getallrechargeForReceptionOperator(String smartcard, String fromdate, String todate,
			String useragent, int operatorid);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getallrechargeForOperatorlist(String smartcard, String fromdate, String todate,
			String useragent, int operatorid);

	@Query(value = "select count(id) as count from recharge_log where operator_id=:operatorid and transaction_group_type=1 and lco_amount=:amount and (transaction_remarks1 like :remarks  or transaction_id=:transactionid)", nativeQuery = true)
	int checkExistingTransaction(int operatorid, String transactionid, BigDecimal amount, String remarks);

	@Query(value = "select max(bill_no) as count from recharge_log where year(transaction_date)=:year", nativeQuery = true)
	int getMaxBillNo(int year);

	@Query(value = "select max(bill_no) as count from recharge_log where month(transaction_date)>3 and year(transaction_date)=:year", nativeQuery = true)
	int getMaxBillNoWithinThreeMonth(int year);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeLogBySmartcardreportRecep(String month, int year, String smartcard);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> getRechargeLogBySmartcardreport(String month, int year, String smartcard);

	@Query(value = "SELECT COALESCE(ROUND(SUM(r.customer_amount), 2), 0.00) as customer_amount  from recharge_log r,smartcard_package s where r.reference_id=:smartcard and MONTH(r.transaction_date) =:month and YEAR(r.transaction_date)=:year and r.transaction_group_type =2", nativeQuery = true)
	double gettotalpackageamount(String smartcard, String month, String year);

	@Query(value = "SELECT COALESCE(ROUND(SUM(customer_amount), 2), 0.00) as customer_amount  from recharge_log where  reference_id=:smartcard and MONTH(transaction_date) =:month and YEAR(transaction_date)=:year and transaction_group_type =3", nativeQuery = true)
	double gettotalAddonamount(String smartcard, String year, String month);

	@Query(value = "SELECT COALESCE(ROUND(SUM(customer_amount), 2), 0.00) as customer_amount  from recharge_log where  reference_id=:smartcard and MONTH(transaction_date) =:month and YEAR(transaction_date)=:year and transaction_group_type =4", nativeQuery = true)
	double gettotalAlacarteamount(String smartcard, String year, String month);

	@Query(value = "select coalesce(round(sum(rl.customer_amount),2),0) as total from recharge_log as rl,subscriber_accounts as sa,subscriber_mst as sm  where rl.reference_id=sa.smartcard and sm.id=:subid and rl.transaction_group_type in (2,3,4,8,9,10) and sa.sub_id=sm.id and year(rl.transaction_date)=:year and month(rl.transaction_date)=:month", nativeQuery = true)
	double gettotalcustomeramountbysubid(String month, int year, int subid);

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBandwidthRcasBatch();

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBandwidthAllBatch();

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseopmodellistBatch(int opid);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseopmodelArealistDistBatch(int opid,String areaname);

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBandwidthRcas(String model);

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBandwidthAll(String model);

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseopmodellist(int opid, String model);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseopmodeAreallist(int opid, String model,String areaname);

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseAllOperatorModelwiseCount();

	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseAllOperatorBatchwiseCount();
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseAllOperatorAllModelCount();
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseAllOperatorAllModelAreawiseCount(String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseAllOperatorAllModelAllCaseAreawiseCount(String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseAllModelOperatorwiseCount(int operatorid,String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseModelwiseAllOperatorCount(String model);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseModeleAreawiseCount(String model,String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseModeleAreaAllcasewiseCount(String model,String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseModelOperatorwiseCount(String model,int operatorid,String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBatchwiseCount(String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBatchwiseAllcaswiseCount(String area);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBatchOperatorwiseCount(int operatorid);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcoAllmodelAreawise(String area);
	
	
	@Query(nativeQuery = true)
	List<ActiveExpiryCountDifferenceDTO> getActiveDeactiveDiffByOperatorId(String frommonth, String tomonth,
			String fromyear, String todate, String toyear);
	
	@Query(value="SELECT COUNT(id) AS count FROM recharge_log WHERE id IN (SELECT MAX(id) FROM recharge_log WHERE DATE(transaction_date) =date(date_add(now(),interval :days day)) AND operator_id = :operatorid GROUP BY reference_id ) AND transaction_group_type != 1 AND operator_id = :operatorid",nativeQuery = true)
	Integer getTodayRechargeCount(int operatorid,int days);
	
	@Query(value="SELECT coalesce(ROUND(SUM(customer_amount), 2),0) AS customeramount,coalesce(ROUND(SUM(lco_amount), 2),0) AS lcoamount,coalesce(ROUND(SUM(lco_commission * (days / 30)), 2),0) AS lcocommission,coalesce(ROUND(SUM(tax), 2),0) AS tax,COALESCE((SELECT ROUND(SUM(lco_amount), 2) FROM recharge_log WHERE operator_id = :operatorid AND month(transaction_date) = :month and year(transaction_date)=:year AND transaction_group_type = 5),0) AS refundamount,COALESCE((SELECT ROUND(SUM(lco_amount), 2) FROM recharge_log WHERE operator_id = :operatorid AND month(transaction_date) = :month and year(transaction_date)=:year AND transaction_group_type = 1) - (SELECT ROUND(SUM(lco_amount), 2) FROM recharge_log WHERE operator_id = :operatorid AND month(transaction_date) = :month and year(transaction_date)=:year AND transaction_group_type = 6), 0) AS rechargeamount FROM recharge_log WHERE operator_id = :operatorid AND month(transaction_date) =:month and year(transaction_date)=:year AND is_refund = 0 AND (transaction_group_type = 2 OR transaction_group_type = 3 OR transaction_group_type = 4)",nativeQuery = true)
	Map<String, Object>getRechargeAmountDetailsByDateOpid(int month,int year,int operatorid);
	
	@Query(value="SELECT COALESCE(COUNT(DISTINCT r.reference_id), 0) AS count FROM recharge_log r WHERE r.operator_id = :operatorid AND r.transaction_group_type = :grouptype AND month(r.transaction_date) = :month and year(transaction_date)=:year AND r.transaction_type = 2",nativeQuery = true)
	Integer getRechargeCountByOpidDateGroupType(int month,int year,int operatorid,int grouptype);
	
	@Query(value="SELECT IFNULL(ROUND(SUM(lco_amount), 2), 0) AS lco_amount FROM recharge_log WHERE operator_id = :operatorid  AND transaction_group_type in (2,3,4) and is_refund=0 AND DATE(transaction_date) = CURDATE()",nativeQuery = true)
	BigDecimal getMsoRechargeamount(int operatorid);
	
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,rl.transaction_remarks2 as transactionremarks2,coalesce(rl.is_refund,0) as isrefund,coalesce(rl.tax,0) as tax,coalesce(rl.package_id,0) as packageid,coalesce(round(rl.lco_commission,2),0) as lcocommission,coalesce(round(rl.customer_amount,2),0) as customeramount ,coalesce(round(rl.lco_amount,2),0) as lcoamount,rl.reference_id as smartcard,rl.transaction_date as transactiondate,coalesce(rl.days,0) as days,rl.transaction_group_type as transactiongrouptype,pm.product_name as productname,if(rl.expiry_date is null,'0000-00-00 00:00:00',rl.expiry_date) as expiry_date, case when rl.extra3=null or rl.extra3='' or rl.extra3='NULL' THEN 0 ELSE rl.extra3 end as extra3,case when rl.extra1=null or rl.extra1='' or rl.extra1='NULL' THEN 0 ELSE rl.extra1 end as extra1 from recharge_log as rl,package_master as pm where rl.reference_id=:smartcard and rl.operator_id=:operatorid and (date(rl.transaction_date) BETWEEN :fromdate and :todate) and pm.id=rl.package_id",nativeQuery = true)
	List<Map<String, Object>>getTodayRechargeDetailsByOpidFdateTdateSmartcard(int operatorid,String fromdate,String todate,String smartcard);
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,rl.transaction_remarks2 as transactionremarks2,coalesce(rl.is_refund,0) as isrefund,coalesce(rl.tax,0) as tax,coalesce(rl.package_id,0) as packageid,coalesce(round(rl.lco_commission,2),0) as lcocommission,coalesce(round(rl.customer_amount,2),0) as customeramount ,coalesce(round(rl.lco_amount,2),0) as lcoamount,rl.reference_id as smartcard,rl.transaction_date as transactiondate,rl.days,rl.transaction_group_type as transactiongrouptype,pm.product_name as productname,if(rl.expiry_date is null,'0000-00-00 00:00:00',rl.expiry_date) as expiry_date,case when rl.extra3=null or rl.extra3='' or rl.extra3='NULL' THEN 0 ELSE rl.extra3 end as extra3,case when rl.extra1=null or rl.extra1='' or rl.extra1='NULL' THEN 0 ELSE rl.extra1 end extra1 from recharge_log as rl,package_master as pm where rl.reference_id=:smartcard and rl.operator_id=:operatorid and (date(rl.transaction_date) BETWEEN :fromdate AND :todate) and pm.id=rl.package_id and find_in_set((case when rl.extra3=null or rl.extra3='' or rl.extra3='NULL' THEN 0 ELSE rl.extra3 end),:useragent)",nativeQuery = true)
	List<Map<String, Object>>getTodayRechargeDetailsByOpidFdateTdateSmartcardUseragent(int operatorid,String fromdate,String todate,String smartcard,String useragent);
		
	@Query(value="select distinct(rl.smartcard) as smartcard,sm.customer_name as customername,sm.mobile_no as mobileno,sa.boxid as boxid,sm.address as address from retailer_recharge_log as rl join subscriber_accounts sa on sa.smartcard=rl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where rl.lco_id=:operatorid and  date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and  retailer_id=:retailerid  order by rl.log_date desc;",nativeQuery = true)
	List<Map<String, Object>>getRetailerWalletRechargeList(String fromdate,String todate,int operatorid,int retailerid);
	
	@Query(value="select coalesce(round((sum(rl.lco_amount)),2),0) as lco_amount from retailer_recharge_log as rl  join subscriber_accounts as sa on sa.smartcard=rl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where   rl.lco_id=:operatorid and  date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and rl.is_refund=0 and retailer_id=:retailerid order by rl.log_date desc",nativeQuery = true)
	BigDecimal getRetailerRechargeWalletTotalAmount(String fromdate,String todate,int operatorid,int retailerid);
	
	@Query(value="select coalesce(round((sum(rl.customer_amt)),2),0) as lco_amount from retailer_recharge_log as rl join subscriber_accounts as sa on sa.smartcard=rl.smartcard join subscriber_mst sm on sm.id=sa.sub_id  where   rl.lco_id=:operatorid and date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and rl.transaction_group_type=:type and rl.is_refund=0 and retailer_id=:retailerid order by rl.log_date desc",nativeQuery = true)
	BigDecimal getRetailerRechargeWalletCustomeramount(String fromdate,String todate,int operatorid,int retailerid,int type);
	
	@Query(value="select coalesce(round((sum(rl.customer_amt)),2),0) as totalamt from retailer_recharge_log as rl where   rl.lco_id=:operatorid and date(rl.log_date) >=:fromdate and date(rl.log_date)<=:todate and rl.retailer_id=:retailerid",nativeQuery = true)
	BigDecimal getRetailerRechargeWalletTotalCustomeramount(String fromdate,String todate,int operatorid,int retailerid);
	
	@Query(value="select distinct(rl.reference_id) as smartcard,sm.customer_name as customername,sm.mobile_no as mobileno,sa.boxid as boxid,sm.address as address from recharge_log as rl join subscriber_accounts sa on sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where rl.operator_id=:operatorid and  date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.is_refund=0 and extra1=:retailerid and extra3=4  order by rl.transaction_date desc",nativeQuery = true)
	List<Map<String, Object>>getRetailerRechargeList(String fromdate,String todate,int operatorid,int retailerid);
	
	@Query(value="select coalesce(round((sum(rl.lco_amount)),2),0) as lco_amount from recharge_log as rl join subscriber_accounts as sa  on sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where  rl.operator_id=:operatorid  and date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.is_refund=0 and extra1=:retailerid order by rl.transaction_date desc",nativeQuery = true)
	BigDecimal getRetailerRechargeTotalamount(String fromdate,String todate,int operatorid,int retailerid);
	
	@Query(value="select coalesce(round((sum(rl.customer_amount)),2),0) as lco_amount from recharge_log as rl  join subscriber_accounts as sa on sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where   rl.operator_id=:operatorid and  date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.transaction_group_type=:type  and rl.is_refund=0 and extra1=:retailerid order by rl.transaction_date desc",nativeQuery = true)
	BigDecimal getRetailerRechargeCustomeramount(String fromdate,String todate,int operatorid,int retailerid,int type);
	
	@Query(value="select coalesce(round(SUM(round(rl.customer_amount-rl.subscriber_discount,2)),2),0) as totalamount from recharge_log as rl where rl.is_refund=0 and rl.operator_id=:operatorid and date(rl.transaction_date) >=:fromdate and date(rl.transaction_date)<=:todate and rl.extra1=:retailerid and  extra3=4",nativeQuery = true)
	BigDecimal getRetailerRechargeTotalcustomeramount(String fromdate,String todate,int operatorid,int retailerid);
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,rl.transaction_remark as transactionremarks2,rl.is_refund as isrefund,coalesce(rl.tax,0) as tax,coalesce(rl.product_id,0) as packageid,coalesce(rl.lco_commission,0) as lcocommission,coalesce(round(rl.customer_amt),0)  as customeramount ,coalesce(round(rl.lco_amount,2),0) as lcoamount,rl.smartcard as smartcard,rl.log_date as transactiondate,rl.days,rl.transaction_group_type as transactiongrouptype,pm.product_name as productname,rl.expiry_date as expiry_date,rl.extra2 as extra3,rl.extra1  from retailer_recharge_log as rl,package_master as pm where rl.smartcard=:smartcard and rl.lco_id=:operatorid and date(rl.log_date)>=:fromdate and date(rl.log_date)<=:todate and pm.id=rl.product_id and rl.retailer_id=:retailerid group by rl.smartcard",nativeQuery = true)
	List<Map<String, Object>>getRetailerRechargeListWalletBySmartOpRetaielridDate(String fromdate,String todate,int operatorid,int retailerid,String smartcard);
	
	@Query(value="select coalesce(round(rl.mrp,2),0) as mrp,rl.transaction_remarks2 as transactionremarks2,coalesce(rl.is_refund,0) as isrefund,coalesce(rl.tax,0) as tax,rl.package_id as packageid,coalesce(rl.lco_commission,0) as lcocommission,coalesce(round(rl.customer_amount-rl.subscriber_discount,2),0) as customeramount ,coalesce(round(rl.lco_amount,2),0) as lcoamount,rl.reference_id as smartcard,rl.transaction_date as transactiondate,rl.days,rl.transaction_group_type as transactiongrouptype,pm.product_name as productname,rl.expiry_date as expiry_date,case when rl.extra3=null or rl.extra3='' or rl.extra3='NULL' THEN 0 ELSE rl.extra3 end as extra3,case when rl.extra1=null or rl.extra1='' or rl.extra1='NULL' THEN 0 ELSE rl.extra1 end extra1   from recharge_log as rl,package_master as pm where rl.reference_id=:smartcard and rl.is_refund=0 and rl.operator_id=:operatorid and date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and pm.id=rl.package_id and rl.extra3=4 and rl.extra1=:retailerid group by rl.reference_id",nativeQuery = true)
	List<Map<String, Object>>getRetailerRecahrgeListBySmartOpRetaileridDate(String fromdate,String todate,int operatorid,int retailerid,String smartcard);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO> AJKPaymentDetails(int month, int year);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO> YearlyAJKPaymentDetails(int year);
	
	@Modifying
	@Transactional
	@Query(value="update recharge_log set reference_id=:newsmartcard,transaction_date=now(),transaction_remarks1=:remarks where expiry_date>now() and reference_id=:oldsmartcard",nativeQuery = true)
	Integer updateDefectiveStatus(String newsmartcard,String oldsmartcard,String remarks);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO>getSubPackRechReportByFrToDateOpid(String fromdate,String todate,int operatorid);
	
	@Query(value="select rl.reference_id as referenceid,case when length(rl.reference_id)>5 then sm.customer_name else '-' end as customername,sm.mobile_no as mobileno,case when rl.package_id>0 THEN (select product_name from package_master where id=rl.package_id) ELSE '-' END as productname,rl.days,rl.customer_amount as customeramount,rl.transaction_date as transactiondate,rl.expiry_date as expirydate,sm.address,am.name as areaname from recharge_log rl  join subscriber_accounts as sa on  sa.smartcard=rl.reference_id join subscriber_mst sm on  sm.id=sa.sub_id join area_mst am on am.id=sm.area_id where   rl.operator_id=:operatorid  and date(rl.transaction_date) >=:fromdate and date(rl.transaction_date)<=:todate",nativeQuery = true)
//	@Query(value="select rl.reference_id as referenceid,case when length(rl.reference_id)>5 then sm.customer_name else '-' end as customername,sm.mobile_no as mobileno,case when rl.package_id>0 THEN (select product_name from package_master where id=rl.package_id) ELSE '-' END as productname,rl.days,rl.customer_amount as customeramount,rl.transaction_date as transactiondate,rl.expiry_date as expirydate,sm.address from recharge_log rl  join subscriber_accounts as sa on  sa.smartcard=rl.reference_id join subscriber_mst sm on  sm.id=sa.sub_id where   rl.operator_id=:operatorid  and date(rl.transaction_date) >=:fromdate and date(rl.transaction_date)<=:todate",nativeQuery = true)
	List<Map<String, Object>>getAllSubPackRechReportByFrToDateOpid(String fromdate,String todate,int operatorid);
	@Query(value="select rl.reference_id as referenceid,case when length(rl.reference_id)>5 then sm.customer_name else '-' end as customername,sm.mobile_no as mobileno,case when rl.package_id>0 THEN (select product_name from package_master where id=rl.package_id) ELSE '-' END as productname,rl.days,rl.customer_amount as customeramount,rl.transaction_date as transactiondate,rl.expiry_date as expirydate,sm.address,am.name as areaname from recharge_log rl  join subscriber_accounts as sa on  sa.smartcard=rl.reference_id join subscriber_mst sm on  sm.id=sa.sub_id join area_mst am on am.id=sm.area_id where   rl.operator_id=:operatorid  and date(rl.transaction_date) >=:fromdate and date(rl.transaction_date)<=:todate and sm.area_id=:areaid",nativeQuery = true)
	List<Map<String, Object>>getAllSubPackRechReportByFrToDateOpidArea(String fromdate,String todate,int operatorid,int areaid);
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getOperatorReLogByFromdateTodateOpidTgroup(String fromdate, String todate, int operatorid,int tgrouptype);// 
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByOperatorSubidFromdateTodateTgroup(String fromdate, String todate,
			int lcoid,int subid,int tgrouptype);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getSubReLogAllByOperatorFromdateTodateTgroup(String fromdate, String todate,
			int lcoid,int tgrouptype);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogReceptionByFromdateTodateOpidRetailerTgroup(String fromdate, String todate,
			int operatorid, int retailerid,int tgrouptype);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByFromdateTodateOpidRetailerTgroup(String fromdate, String todate, int operatorid,
			int retailerid,int tgrouptype);
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogReceptionByFromdateTodateTgroup(String fromdate, String todate,int tgrouptype);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByFromdateTodateTgroup(String fromdate, String todate,int tgrouptype);
	
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogReceptionByOperatorFromdateTodateTgroup(String fromdate, String todate,
			int operatorid,int tgrouptype);

	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getReLogAllByOperatorFromdateTodateTgroup(String fromdate, String todate, int operatorid,int tgrouptype);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getallrechargeForOperatorlistTgroup(String smartcard, String fromdate, String todate,
			String useragent, int operatorid,int tgrouptype);

	
	@Query(value="select coalesce(round(current_balance,2),0) as openingbalance from recharge_log where operator_id=:operatorid and date(transaction_date)<:fromdate order by id desc limit 1",nativeQuery = true)
	BigDecimal getOpeningBalance(String fromdate,int operatorid);
	
	@Query(value="select coalesce(round(current_balance,2),0) as closingbalance from recharge_log where operator_id=:operatorid and date(transaction_date)<=:todate order by id desc limit 1",nativeQuery = true)
	BigDecimal getClosingBalance(String todate,int operatorid);
	
	@Query(value="select coalesce(sum(rl.lco_amount),0) as totalcredit from recharge_log as rl,transaction_group_master as tg where tg.id=rl.transaction_group_type and rl.operator_id=:operatorid  and date(rl.transaction_date) >=:fromdate and   date(rl.transaction_date)<=:todate  and (rl.transaction_type=3 or rl.transaction_type=5 or rl.transaction_type=1)",nativeQuery = true)
	BigDecimal gettotalCredit(String fromdate,String todate,int operatorid);
	
	
	@Query(value="select  sum(rl.lco_amount) as DEBIT from recharge_log as rl where  rl.operator_id=:operatorid  and date(rl.transaction_date) >=:fromdate and   date(rl.transaction_date)<=:todate and (rl.transaction_type=2 or rl.transaction_type=4)",nativeQuery = true)
	BigDecimal gettotalDebit(String fromdate,String todate,int operatorid);
	
	
	@Query(value="select rl.reference_id as smartcard,sm.customer_name as customer_name,sm.mobile_no as mobile_no,sa.boxid as boxid,sm.address as address,sm.area_id from recharge_log as rl join subscriber_accounts sa on sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where rl.operator_id=:operatorid and (rl.transaction_date BETWEEN :fromdate AND :todate) group by rl.reference_id order by rl.id desc",nativeQuery = true)
	List<Map<String, Object>>getLcoAccoutsReportByFrTodateOpid(String fromdate,String todate,int operatorid);
	
	@Query(value="select rl.reference_id as smartcard,sm.customer_name as customer_name,sm.mobile_no as mobile_no,sa.boxid as boxid,sm.address as address,sm.area_id from recharge_log as rl join subscriber_accounts sa on sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where rl.operator_id=:operatorid and (rl.transaction_date BETWEEN :fromdate AND :todate) and rl.extra3 in :useragent group by rl.reference_id order by rl.id desc",nativeQuery = true)
	List<Map<String, Object>>getLcoAccountsReportByFrTodateOpidUserAgent(String fromdate,String todate,int operatorid,List<Integer>useragent);
	
	
	@Query(value="select round(rl.mrp,2) as mrp,rl.transaction_remarks2,rl.is_refund,rl.tax,rl.package_id,round(rl.lco_commission,2)as lco_commission,round(rl.customer_amount,2) as customer_amount ,round(rl.lco_amount,2) as lco_amount,rl.reference_id as smartcard,rl.transaction_date as transactiondate,rl.days,rl.transaction_group_type,pm.product_name,if(rl.expiry_date is null,'0000-00-00 00:00:00',rl.expiry_date) as expiry_date,if(rl.extra3 is null,0,rl.extra3) as extra3,if(rl.extra1 is null,0,rl.extra1) extra1,case when rl.extra3=1 then 'By MSO' when rl.extra3=2 or rl.extra3=3 then 'By LCO' when rl.extra3=4 then 'By SUBLCO' when rl.extra3=5 then 'By CUS' end as doneby from recharge_log as rl join package_master as pm on pm.id=rl.package_id where rl.reference_id=:smartcard and rl.operator_id=:operatorid and (rl.transaction_date BETWEEN :fromdate AND :todate) ",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsByFrTodateSmartcardOpid(String fromdate,String todate,String smartcard,int operatorid);
	
	@Query(value="select round(rl.mrp,2) as mrp,rl.transaction_remarks2,rl.is_refund,rl.tax,rl.package_id,round(rl.lco_commission,2)as lco_commission,round(rl.customer_amount,2) as customer_amount ,round(rl.lco_amount,2) as lco_amount,rl.reference_id as smartcard,rl.transaction_date as transactiondate,rl.days,rl.transaction_group_type,pm.product_name,if(rl.expiry_date is null,'0000-00-00 00:00:00',rl.expiry_date) as expiry_date,if(rl.extra3 is null,0,rl.extra3) as extra3,if(rl.extra1 is null,0,rl.extra1) extra1,case when rl.extra3=1 then 'By MSO' when rl.extra3=2 or rl.extra3=3 then 'By LCO' when rl.extra3=4 then 'By SUBLCO' when rl.extra3=5 then 'By CUS' end as doneby from recharge_log as rl join package_master as pm on pm.id=rl.package_id where rl.reference_id=:smartcard and rl.operator_id=:operatorid and (rl.transaction_date BETWEEN :fromdate AND :todate) and  rl.extra3 in :useragent",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsByFrTodateSmartOpidUseragent(String fromdate,String todate,String smartcard,int operatorid,List<Integer> useragent);
	
	@Query(value="select round(rl.mrp,2) as mrp,rl.transaction_remarks2,rl.is_refund,rl.tax,rl.package_id,round(rl.lco_commission,2)as lco_commission,round(rl.customer_amount,2) as customer_amount ,round(rl.lco_amount,2) as lco_amount,rl.reference_id as smartcard,rl.transaction_date as transactiondate,rl.days,rl.transaction_group_type,pm.product_name,if(rl.expiry_date is null,'0000-00-00 00:00:00',rl.expiry_date) as expiry_date,if(rl.extra3 is null,0,rl.extra3) as extra3,if(rl.extra1 is null,0,rl.extra1) extra1,case when rl.extra3=1 then 'By MSO' when rl.extra3=2 or rl.extra3=3 then 'By LCO' when rl.extra3=4 then 'By SUBLCO' when rl.extra3=5 then 'By CUS' end as doneby from recharge_log as rl join package_master as pm on pm.id=rl.package_id where rl.reference_id=:smartcard and rl.operator_id=:operatorid and rl.is_refund=:status and (rl.transaction_date BETWEEN :fromdate AND :todate) ",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsByFrTodateSmartcardOpidStatus(String fromdate,String todate,String smartcard,int operatorid,boolean status);
	
	@Query(value="select round(rl.mrp,2) as mrp,rl.transaction_remarks2,rl.is_refund,rl.tax,rl.package_id,round(rl.lco_commission,2)as lco_commission,round(rl.customer_amount,2) as customer_amount ,round(rl.lco_amount,2) as lco_amount,rl.reference_id as smartcard,rl.transaction_date as transactiondate,rl.days,rl.transaction_group_type,pm.product_name,if(rl.expiry_date is null,'0000-00-00 00:00:00',rl.expiry_date) as expiry_date,if(rl.extra3 is null,0,rl.extra3) as extra3,if(rl.extra1 is null,0,rl.extra1) extra1,case when rl.extra3=1 then 'By MSO' when rl.extra3=2 or rl.extra3=3 then 'By LCO' when rl.extra3=4 then 'By SUBLCO' when rl.extra3=5 then 'By CUS' end as doneby from recharge_log as rl join package_master as pm on pm.id=rl.package_id where rl.reference_id=:smartcard and rl.operator_id=:operatorid and rl.is_refund=:status and (rl.transaction_date BETWEEN :fromdate AND :todate) and  rl.extra3 in :useragent",nativeQuery = true)
	List<Map<String, Object>>getRechargeDetailsByFrTodateSmartOpidUseragentStatus(String fromdate,String todate,String smartcard,int operatorid,List<Integer> useragent,boolean status);
	
	@Query(value="select coalesce((select coalesce(count(distinct(reference_id)),0) as count from recharge_log where operator_id=:operatorid and transaction_remarks2 like :type and date(transaction_date)=date(now()) and extra3='2'),0) as count",nativeQuery = true)
	Integer getRechargeLimitCountByOpidType(int operatorid,String type);
	
	@Query(value="select coalesce((select coalesce(count(id),0) as count from recharge_log where operator_id=:operatorid and transaction_remarks2 like :type and date(transaction_date)=date(now())  and extra3='2' and reference_id=:smartcard),0) as count",nativeQuery = true)
	Integer getSmartcardRechargeLimitCountByOpidType(int operatorid,String type,String smartcard);
	
	@Query(value = "select coalesce(lco_group_id,0)  as lco_group_id from recharge_log  where reference_id =:smartcard  and operator_id=:operatorid and transaction_remarks2 like '%BASE%' order by id desc limit 1", nativeQuery = true)
	Integer getRechargeLogLastLcogroupId(String smartcard, int operatorid);
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getOperatorUnderrechargeList(String smartcard, String fromdate, String todate,
			 int operatorid);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getRechargeForOperatorDateTgroup(String smartcard, String fromdate, String todate,
			 int operatorid,int tgrouptype);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getOperatorRechargeByDateTgroup(String fromdate, String todate,
			 int operatorid,int tgrouptype);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getOperatorWalletShareByDateOpid(String fromdate, String todate,
			 int operatorid);
	
	
	@Query(nativeQuery = true)
	List<RechargeLogHistoryDTO> getOperatorPCTRechargeByDateOpid(String fromdate, String todate,
			 int operatorid);
	
	@Query(value="SELECT COUNT(id) AS count FROM recharge_log WHERE id IN (SELECT MAX(id) FROM recharge_log WHERE DATE(transaction_date) =date(date_add(now(),interval :days day)) AND operator_id in :operatorid GROUP BY reference_id ) AND transaction_group_type != 1 AND operator_id in :operatorid",nativeQuery = true)
	Integer getTodayRechargeCountByDistributor(List<Integer> operatorid,int days);
	
	
	@Query(value="SELECT IFNULL(ROUND(SUM(lco_amount), 2), 0) AS lco_amount FROM recharge_log WHERE operator_id in :operatorid  AND transaction_group_type in (2,3,4) and is_refund=0 AND DATE(transaction_date) = CURDATE()",nativeQuery = true)
	BigDecimal getMsoRechargeamountByDistributor(List<Integer> operatorid);
	
	
	@Query(value = "select coalesce(extra3,0) as extra3 from recharge_log where reference_id=:smartcard and operator_id=:operatorid order by id desc limit 1", nativeQuery = true)
	String getLastrechargeUseragent(int operatorid, String smartcard);
	
	@Query(value="SELECT  agg.reference_id AS referenceid,  CASE WHEN LENGTH(agg.reference_id) > 5 THEN sm.customer_name  ELSE '-' END AS customername, sm.mobile_no AS mobileno, agg.productname,agg.days,agg.total_recharge_amount AS customeramount,agg.transaction_dates AS transactiondate, agg.expiry_dates AS expirydate, sm.address, am.name AS areaname, agg.packcusamount,  IFNULL(det.packdeductamount, '') AS packdeductamount,IFNULL(det.totaldeductamount, 0) AS totaldeductamount,(agg.total_recharge_amount - IFNULL(det.totaldeductamount, 0)) AS balance FROM (SELECT rl.reference_id, GROUP_CONCAT( CASE WHEN rl.package_id > 0 THEN pm.product_name ELSE '-' END  ORDER BY rl.id SEPARATOR ',') AS productname,GROUP_CONCAT(rl.days ORDER BY rl.id SEPARATOR ',') AS days,SUM(rl.customer_amount) AS total_recharge_amount,GROUP_CONCAT(rl.customer_amount  ORDER BY rl.id SEPARATOR ',') AS packcusamount, GROUP_CONCAT(rl.transaction_date ORDER BY rl.id SEPARATOR ',') AS transaction_dates,GROUP_CONCAT(rl.expiry_date  ORDER BY rl.id SEPARATOR ',') AS expiry_dates FROM recharge_log rl LEFT JOIN package_master pm  ON pm.id = rl.package_id WHERE rl.operator_id = :operatorid AND rl.transaction_date >=:fromdate AND rl.transaction_date <= :todate AND rl.is_refund = 0 GROUP BY rl.reference_id) agg LEFT JOIN (SELECT  rl.reference_id,SUM(rl.customer_amount) AS totaldeductamount,GROUP_CONCAT(rl.customer_amount  ORDER BY rl.id SEPARATOR ',') AS packdeductamount  FROM recharge_log rl  WHERE rl.operator_id =:operatorid AND rl.transaction_date >= :fromdate AND rl.transaction_date <= :todate AND rl.is_refund = 1  GROUP BY rl.reference_id) det  ON det.reference_id = agg.reference_id JOIN subscriber_accounts sa  ON sa.smartcard = agg.reference_id JOIN subscriber_mst sm  ON sm.id = sa.sub_id JOIN area_mst am   ON am.id = sm.area_id",nativeQuery = true)
	List<Map<String, Object>>getAllSubPackRechReportByFrToDateOpidIndividual(String fromdate,String todate,int operatorid);

 
	@Query(value="SELECT  agg.reference_id AS referenceid,  CASE WHEN LENGTH(agg.reference_id) > 5 THEN sm.customer_name  ELSE '-' END AS customername, sm.mobile_no AS mobileno, agg.productname,agg.days,agg.total_recharge_amount AS customeramount,agg.transaction_dates AS transactiondate, agg.expiry_dates AS expirydate, sm.address, am.name AS areaname, agg.packcusamount,  IFNULL(det.packdeductamount, '') AS packdeductamount,IFNULL(det.totaldeductamount, 0) AS totaldeductamount,(agg.total_recharge_amount - IFNULL(det.totaldeductamount, 0)) AS balance FROM (SELECT rl.reference_id, GROUP_CONCAT( CASE WHEN rl.package_id > 0 THEN pm.product_name ELSE '-' END  ORDER BY rl.id SEPARATOR ',') AS productname,GROUP_CONCAT(rl.days ORDER BY rl.id SEPARATOR ',') AS days,SUM(rl.customer_amount) AS total_recharge_amount,GROUP_CONCAT(rl.customer_amount  ORDER BY rl.id SEPARATOR ',') AS packcusamount, GROUP_CONCAT(rl.transaction_date ORDER BY rl.id SEPARATOR ',') AS transaction_dates,GROUP_CONCAT(rl.expiry_date  ORDER BY rl.id SEPARATOR ',') AS expiry_dates FROM recharge_log rl LEFT JOIN package_master pm  ON pm.id = rl.package_id WHERE rl.operator_id = :operatorid AND rl.transaction_date >=:fromdate AND rl.transaction_date <= :todate AND rl.is_refund = 0 GROUP BY rl.reference_id) agg LEFT JOIN (SELECT  rl.reference_id,SUM(rl.customer_amount) AS totaldeductamount,GROUP_CONCAT(rl.customer_amount  ORDER BY rl.id SEPARATOR ',') AS packdeductamount  FROM recharge_log rl  WHERE rl.operator_id =:operatorid AND rl.transaction_date >= :fromdate AND rl.transaction_date <= :todate AND rl.is_refund = 1  GROUP BY rl.reference_id) det  ON det.reference_id = agg.reference_id JOIN subscriber_accounts sa  ON sa.smartcard = agg.reference_id JOIN subscriber_mst sm  ON sm.id = sa.sub_id JOIN area_mst am   ON am.id = sm.area_id where sm.area_id=:areaid",nativeQuery = true)
	List<Map<String, Object>>getAllSubPackRechReportByFrToDateOpidAreaIndividual(String fromdate,String todate,int operatorid,int areaid);
	
//	@Query(value="select if(rl.extra1='NULL',0,rl.extra1) as extra1,rl.comment,am.name,rl.extra3,sm.address,rl.transaction_remarks2,rl.transaction_type, sm.customer_name,rl.reference_id,pm.product_name,rl.days,rl.expiry_date,rl.transaction_date,rl.old_balance,rl.lco_amount,rl.current_balance,tg.transaction_group,rl.transaction_remarks1,case when rl.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rl.transaction_type=3 then 'MSO AMOUNT CREDIT TO LCO WALLET' when rl.transaction_type=4 then 'LCO COMMISSION DEBIT FROM LCO WALLET' when rl.transaction_type=5 then 'LCO COMMISSION CREDIT TO WALLET' else 'Not Define' end  as Remarks ,case when rl.extra3=1 then 'MSO' when rl.extra3=2 then 'LCO' when rl.extra3=3  then 'LCOWEB' when rl.extra3=4 then 'SUBLCO' when rl.extra3=5  then 'SUB APP' else '-' end as useragent,rl.operator_id,op.operator_name from  operator as op,recharge_log as rl,subscriber_accounts as sa,subscriber_mst as sm,package_master as pm,transaction_group_master as tg  ,smartcard_allocation sal,cas_master cm,area_mst as am  where am.id=sm.area_id and sal.smartcard=rl.reference_id and cm.id=sal.castype and cm.isactive=1 and  tg.id=rl.transaction_group_type and sm.id=sa.sub_id and sa.smartcard=rl.reference_id and rl.operator_id=:operatorid and pm.id=rl.package_id and date(rl.transaction_date)>=:fromdate  and date(rl.transaction_date)<=:todate and op.operator_id=rl.operator_id order by rl.id",nativeQuery = true)
//	List<Map<String, Object>>getAllSubPackRechReportByFrToDateOpid1(String fromdate,String todate,int operatorid);
//	
//	@Query(value="select if(rl.extra1='NULL',0,rl.extra1) as extra1,rl.comment ,am.name,sm.address,rl.extra3,rl.transaction_remarks2,rl.transaction_type, sm.customer_name,rl.reference_id,pm.product_name,rl.days,rl.expiry_date,rl.transaction_date,rl.old_balance,rl.lco_amount,rl.current_balance,tg.transaction_group,rl.transaction_remarks1,case when rl.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rl.transaction_type=3 then 'MSO AMOUNT CREDIT TO LCO WALLET' when rl.transaction_type=4 then 'LCO COMMISSION DEBIT FROM LCO WALLET' when rl.transaction_type=5 then 'LCO COMMISSION CREDIT TO WALLET'  else 'Not Define' end  as Remarks  ,case when rl.extra3=1 then 'MSO' when rl.extra3=2 then 'LCO' when rl.extra3=3  then 'LCOWEB' when rl.extra3=4 then 'SUBLCO' when rl.extra3=5  then 'SUB APP' else '-' end as useragent,rl.operator_id,op.operator_name from operator as op, recharge_log as rl,subscriber_accounts as sa,subscriber_mst as sm,package_master as pm,transaction_group_master as tg  ,smartcard_allocation sal,cas_master cm,area_mst as am  where am.id=sm.area_id and sal.smartcard=rl.reference_id and cm.id=sal.castype and cm.isactive=1 and  tg.id=rl.transaction_group_type and sm.id=sa.sub_id and sa.smartcard=rl.reference_id and rl.operator_id=:operatorid and pm.id=rl.package_id and date(rl.transaction_date)>=:fromdate  and date(rl.transaction_date)<=:todate and rl.extra3=5 and op.operator_id=rl.operator_id order by rl.id",nativeQuery = true)
//	List<Map<String, Object>>getSubPackRechReportByFrToDateOpid1(String fromdate,String todate,int operatorid);
}
