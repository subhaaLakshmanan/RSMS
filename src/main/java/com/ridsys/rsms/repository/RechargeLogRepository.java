package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import com.ridsys.rsms.DTO.RechargeLogDTO;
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
	int getRetailerIdBySmartcardType(String smartcard, int type);

	@Query(value = "SELECT GROUP_CONCAT(max_id ORDER BY max_id ASC SEPARATOR ',') AS idlist FROM (SELECT MAX(id) AS max_id FROM recharge_log WHERE  reference_id = :referenceid AND package_id IN (:productlist) GROUP BY package_id) AS subquery", nativeQuery = true)
	String getMaxIdBySmartcardAndProductList(String referenceid, String productlist);

	@Query(value = "SELECT max(rl.id) as id FROM recharge_log rl WHERE rl.reference_id = :smartcard AND find_in_set(rl.package_id,:channellist) and rl.is_refund=false GROUP BY rl.package_id", nativeQuery = true)
	List<Integer> findMaxIdsBySmartcard(String smartcard, String channellist);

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
	List<RechargeLogDTO>getRechargeLogBySmartcardProductList(String smartcard,String productlist);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeLogListByMonthYearSmartcard(int month,int year,String smartcard);
	
	@Query(value="SELECT r.reference_id, r.package_id, r.lco_amount,ROUND(SUM(r.customer_amount), 2) AS customeramount FROM recharge_log r WHERE r.reference_id = :smartcard AND MONTH(r.transaction_date) = :month AND YEAR(r.transaction_date) = :year AND r.transaction_group_type = 2 GROUP BY r.reference_id, r.package_id, r.lco_amount;",nativeQuery = true)
	RechargeLog getTotalPackageAmountByMonthYearSmartcard(int month,int year,String smartcard);
	
	@Query(value="SELECT r.reference_id, r.package_id, r.lco_amount,ROUND(SUM(r.customer_amount), 2) AS customeramount FROM recharge_log r WHERE r.reference_id = :smartcard AND MONTH(r.transaction_date) = :month AND YEAR(r.transaction_date) = :year AND r.transaction_group_type = 3 GROUP BY r.reference_id, r.package_id, r.lco_amount;",nativeQuery = true)
	RechargeLog getTotalAddonamountByMonthYearSmartcard(int month,int year,String smartcard);
	
	@Query(value="SELECT r.reference_id, r.package_id, r.lco_amount,ROUND(SUM(r.customer_amount), 2) AS customeramount FROM recharge_log r WHERE r.reference_id = :smartcard AND MONTH(r.transaction_date) = :month AND YEAR(r.transaction_date) = :year AND r.transaction_group_type = 4 GROUP BY r.reference_id, r.package_id, r.lco_amount",nativeQuery = true)
	RechargeLog getTotalAlacarteamountByMonthYearSmartcard(int month,int year,String smartcard);
	
	@Query(value="SELECT coalesce(ROUND(SUM(rl.customer_amount)),0.00) AS mso_net_amount FROM recharge_log AS rl JOIN package_master AS pm ON rl.package_id = pm.id JOIN packages AS pk ON pm.reference_id = pk.order_id WHERE DATE(rl.transaction_date) >= :fromdate AND DATE(rl.transaction_date) <= :todate AND rl.transaction_group_type = :type AND rl.is_refund = 0 AND rl.operator_id = :operatorid AND pk.is_fta =:isfta",nativeQuery = true)
	Double getAllFtaBaseAmountByOperatorFromdateTodateIsFtaAndType(int operatorid,String fromdate,String todate,boolean isfta,int type);
	
	@Query(value="select coalesce(round(sum(lco_amount)),0.00) as mso_net_amount from recharge_log as rl where  date(rl.transaction_date)>=:fromdate and date(rl.transaction_date)<=:todate and rl.transaction_group_type =:type and rl.is_refund=0  and rl.operator_id=:operatorid",nativeQuery = true)
	Double getFtaBaseAmountByOperatorFromdateTodateAndType(int operatorid,String fromdate,String todate,int type);
	
	@Query(nativeQuery = true)
	List<SublcoReportDTO> getRechargeListByFromdateTodateRetailerIdAndOperatorId(String fromdate,String todate,int retailerid,int operatorid);
	
	@Query(nativeQuery = true)
	List<SublcoReportDTO> getRechargeListByMonthYearRetailerIdAndOperatorId(int month,int year,int retailerid,int operatorid);
	
	@Query(value = "select sum(lco_amount/days) as msoamount from recharge_log where find_in_set(id,:idList)", nativeQuery = true)
	Double getperdaymsoamount(String idList);
	
	@Query(value = "select sum(lco_commission/days) as msoamount from recharge_log where find_in_set(id,:idList)", nativeQuery = true)
	Double getperdayLcoCommission(String idList);
	
	@Query(value="select rl.bill_no as count from recharge_log rl,package_master pm where rl.reference_id=:smartcard and pm.id=rl.package_id and pm.type=1 and days > 0 and isDistributor=true order by rl.id desc limit 1",nativeQuery = true)
	Integer getCountBySmartcard(String smartcard);	

}
