package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;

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

	@Query(value = "select rl.extra1 from recharge_log rl,package_master pm where rl.reference_id=:smartcard and pm.id=rl.package_id and pm.type=:type and days > 0 order by rl.id desc limit 1", nativeQuery = true)
	String getRetailerIdBySmartcardType(String smartcard, int type);

	@Query(value = "SELECT GROUP_CONCAT(max_id ORDER BY max_id ASC SEPARATOR ',') AS idlist FROM (SELECT MAX(id) AS max_id FROM recharge_log WHERE  reference_id = :referenceid AND package_id IN (:productlist) GROUP BY package_id) AS subquery", nativeQuery = true)
	String getMaxIdBySmartcardAndProductList(String referenceid, String productlist);

	@Query(value = "SELECT max(rl.id) as id FROM recharge_log rl WHERE rl.reference_id = :smartcard AND find_in_set(rl.package_id,:channellist) and rl.is_refund=false GROUP BY rl.package_id", nativeQuery = true)
	List<Integer> findMaxIdsBySmartcard(String smartcard, String channellist);
	
	@Query(value = "select group_concat(id) as id from recharge_log where id in(SELECT max(rl.id) as id FROM recharge_log rl WHERE rl.reference_id = :smartcard AND find_in_set(rl.package_id,:channellist) and rl.is_refund=false GROUP BY rl.package_id)", nativeQuery = true)
	String findMaxIdsBySmartcardChanlist(String smartcard, String channellist);

	@Query(value = "select sum(lco_amount/days) as msoamount from recharge_log where id in (:idList)", nativeQuery = true)
	double getperdaymsoamount(List<Integer> idList);

	@Query(value = "select sum(lco_commission/days) as msoamount from recharge_log where id in (:idList)", nativeQuery = true)
	double getperdaylcoamount(List<Integer> idList);

	@Query(value = "SELECT COALESCE(rl.extra1, 0) AS extra1 FROM recharge_log rl JOIN package_master pm ON pm.id = rl.package_id WHERE rl.reference_id = :smartcard AND pm.type = :type AND rl.days > 0 ORDER BY rl.id DESC  LIMIT 1", nativeQuery = true)
	String getRetailerIdByRechargeDoneByRetailer(String smartcard, int type);

	@Query(value = "SELECT * FROM recharge_log  WHERE  operator_id=:operatorid and reference_id=:smartcard and package_id=:packageid order by id desc limit 1", nativeQuery = true)
	RechargeLog getbysmartcard_package(String smartcard, int operatorid, int packageid);

	@Query(value = "select coalesce(operator_id,0)  as opid from recharge_log  where reference_id =:smartcard  and package_id=:packageid order by id desc limit 1 ", nativeQuery = true)
	int getByOperatoridInRechargelog(String smartcard, int packageid);

	@Query(value = "select expiry_date from recharge_log rl,package_master pm where rl.reference_id=:smartcard and pm.id=rl.package_id and pm.type=1 and rl.days>0 and rl.extra2>0 order by rl.id desc limit 1", nativeQuery = true)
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
	List<RechargeLogDTO> includingGSTMonthwiseOffline(int month, int year, int operatorid, int type, int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTDatewiseAll(String fromdate, String todate, int operatorid, int type,
			int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> includingGSTDatewiseOffline(String fromdate, String todate, int operatorid, int type,
			int reporttype);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> Paymentdetails(int month, int year);

	@Query(nativeQuery = true)
	List<RechargeLogDTO> PaymentdetailsAJK(int month, int year);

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
	List<LcoModelwiseActiveSubCountDTO> lcowiseBandwidthRcas(String model);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseBandwidthAll(String model);
	
	@Query(nativeQuery = true)
	List<LcoModelwiseActiveSubCountDTO> lcowiseopmodellist(int opid,String model);
	
	@Query(nativeQuery = true)
	List<ActiveExpiryCountDifferenceDTO> getActiveDeactiveDiffByOperatorId(String frommonth,String tomonth,String fromyear,String todate);
}
