package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.models.RechargeLog;

import jakarta.transaction.Transactional;

public interface RechargeLogRepository extends JpaRepository<RechargeLog, Integer> {

	@Query(value = "SELECT * FROM recharge_log  WHERE reference_id=:smartcard order by id desc limit 1", nativeQuery = true)
	RechargeLog findRecentLogBySmartcard(String smartcard);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeDetailsForPieChart(int packageid,int operatorid);
	
	@Query(value = "select round(sum(lco_amount),2) as amount from recharge_log where operator_id=:operatorid and transaction_group_type=:packageid and date(transaction_date)>=:firstday",nativeQuery = true)
    Double getTotalRechargeAmountByOpidAndPackidAndFirstday(int packageid,int operatorid,String firstday);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeDetailsforBarchart(int packageid,int operatorid);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeListByFromdateTodate(String fromdate,String todate);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeListByFromdateTodateOpid(String fromdate,String todate,int operatorid);
	
	@Query(value="SELECT CASE WHEN MAX(bill_no) > 0 THEN MAX(bill_no) ELSE 0 END AS count FROM recharge_log  WHERE year(transaction_date) = :year AND (month(transaction_date) > 3 OR :month <= 3)",nativeQuery = true)
	int getMaxBillNo(int month ,int year);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeDetaislByTransactionDateAndTransactionGroupType(String date,int type);
	
	@Query(value="select round(sum(lco_amount),2) as total from recharge_log as rl join operator op on rl.operator_id=op.operator_id where date(transaction_date)=:date and transaction_group_type=:type",nativeQuery = true)
	double getTotalRechargeAmountByTransactionDateAndTransactionGroupType(String date,int type);
	
	@Query(value="SELECT COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE DATE(transaction_date) = :date AND transaction_group_type = :type AND is_refund = 1",nativeQuery = true)
	double getTotalDeductAmountByTransactionDateAndTransactionGroupType(String date,int type);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeDetailsByYearMonthAndTransactionGroupType(int month,int year,int type);
	
	@Query(value="select COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on  rl.operator_id=op.Operator_ID where month(transaction_date)=:month and year(transaction_date)=:year and transaction_group_type=:type  and  is_refund=1",nativeQuery = true)
	double getTotalDeductAmountByMonthYearAndTransactionGroupType(int month,int year,int type);
	
	@Query(value="select COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on rl.operator_id=op.Operator_ID  where month(rl.transaction_date)=:month  and year(rl.transaction_date)=:year and transaction_group_type=:type",nativeQuery = true)
	double getTotalRechargeAmountByMonthYearTransactionGrouptype(int month,int year,int type);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRechargeDetailsByYearAndTransactionGroupType(int year,int type);
	
	@Query(value="select COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on rl.operator_id=op.Operator_ID  where year(transaction_date)=:year and transaction_group_type=:type",nativeQuery = true)
	double getTotalRechargeAmountByYearAndTransactionGroupType(int year,int type);
	
	@Query(value="select  COALESCE(ROUND(SUM(lco_amount), 2), 0) AS total from recharge_log as rl join operator op on rl.operator_id=op.Operator_ID where year(transaction_date)=:year and transaction_group_type=:type and is_refund=1",nativeQuery = true)
	double getTotalDeductAmountByYearAndTransactionGroupType(int year,int type);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRefundDetailsByreferenceIdAndTransactionGroupTypeAndOperatorid(String referenceid,int type,int operatorid);
	
	@Query(nativeQuery = true)
	List<RechargeLogDTO>getRefundDetailsByTransactionGroupTypeAndOperatorid(int operatorid,int type);
	
	@Query(value="select*from recharge_log where id=:id",nativeQuery = true)
	RechargeLog getById(int id);
	
	@Modifying
	@Transactional
	@Query(value="update recharge_log set is_refund=:isrefund,is_refund_type=:isrefundtype ,is_refund_remarks=:refundremarks,refund_date=now()  where id =:id",nativeQuery = true)
	int UpdateRechargeLogIsRefundAmount(boolean isrefund,String isrefundtype,String refundremarks,int id);
	
}
