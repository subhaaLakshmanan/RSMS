package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.StreetDTO;
import com.ridsys.rsms.DTO.SublcoReportDTO;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "RechargeLog.getRechargeDetailsForPieChart", query = "SELECT CAST(ROUND(SUM(lco_amount), 2) AS DOUBLE) AS amount, MONTH(transaction_date) AS month,transaction_group_type as transactiongrouptype,CASE WHEN transaction_group_type = 2 THEN 'Base Package' WHEN transaction_group_type = 3 THEN 'Addon Package' ELSE 'Alacarte' END AS packagename FROM recharge_log  WHERE operator_id = :operatorid AND transaction_group_type = :packageid  AND YEAR(transaction_date) = YEAR(NOW()) GROUP BY month ORDER BY month", resultSetMapping = "Mapping.GetRechargelogDetailsForPieChart")
@SqlResultSetMapping(name = "Mapping.GetRechargelogDetailsForPieChart", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "amount", type = Double.class), @ColumnResult(name = "month", type = String.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class),

		}) })
@NamedNativeQuery(name = "RechargeLog.getRechargeDetailsforBarchart", query = "select count(id) as count,month(transaction_date) as month, CASE WHEN transaction_group_type = 2 THEN 'Base Package'WHEN transaction_group_type = 3 THEN 'Addon Package' ELSE 'Alacarte' END AS packagename from recharge_log where operator_id=:operatorid and transaction_group_type=:packageid group  by month(transaction_date)", resultSetMapping = "Mapping.GetRechargelogDetailsForBarChart")
@SqlResultSetMapping(name = "Mapping.GetRechargelogDetailsForBarChart", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "count", type = Integer.class), @ColumnResult(name = "month", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),

		}) })

@NamedNativeQuery(name = "RechargeLog.getRechargeListByFromdateTodate", query = "SELECT rl.id AS id,tg.transaction_group as transactiongroupname,op.operator_name as operatorname,op.operator_id as operatorid, rl.lco_amount as lcoamount,rl.old_balance as oldbalance,rl.current_balance as currentbalance, rl.transaction_date as transactiondate,CASE WHEN rl.is_refund = TRUE THEN rl.is_refund_remarks ELSE rl.transaction_remarks1 END AS transactionremarks FROM recharge_log AS rl JOIN operator AS op ON rl.operator_id = op.operator_id JOIN transaction_group_master AS tg ON tg.id = rl.transaction_group_type WHERE DATE(rl.transaction_date) >= :fromdate AND DATE(rl.transaction_date) <= :todate AND rl.transaction_group_type IN (1, 6) ORDER BY rl.id DESC", resultSetMapping = "Mapping.GetRechargeList")
//@NamedNativeQuery(name = "RechargeLog.getRechargeListByFromdateTodate", query = "SELECT rl.id AS id,tg.transaction_group as transactiongroupname,op.operator_name as operatorname,op.operator_id as operatorid, rl.lco_amount as lcoamount,rl.old_balance as oldbalance,rl.current_balance as currentbalance, rl.transaction_date as transactiondate FROM recharge_log AS rl JOIN operator AS op ON rl.operator_id = op.operator_id JOIN transaction_group_master AS tg ON tg.id = rl.transaction_group_type", resultSetMapping = "Mapping.GetRechargeList")
@NamedNativeQuery(name = "RechargeLog.getRechargeListByFromdateTodateOpid", query = " SELECT rl.id AS id,tg.transaction_group as transactiongroupname,op.operator_name as operatorname,op.operator_id as operatorid, rl.lco_amount as lcoamount,rl.old_balance as oldbalance,rl.current_balance as currentbalance, rl.transaction_date as transactiondate,CASE WHEN rl.is_refund = TRUE THEN rl.is_refund_remarks ELSE rl.transaction_remarks1 END AS transactionremarks FROM recharge_log AS rl JOIN operator AS op ON rl.operator_id = op.operator_id JOIN transaction_group_master AS tg ON tg.id = rl.transaction_group_type WHERE DATE(rl.transaction_date) >= :fromdate AND DATE(rl.transaction_date) <= :todate AND rl.transaction_group_type IN (1, 6) and rl.operator_id=:operatorid ORDER BY rl.id DESC", resultSetMapping = "Mapping.GetRechargeList")
@SqlResultSetMapping(name = "Mapping.GetRechargeList", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "transactiongroupname", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "lcoamount", type = Double.class),
				@ColumnResult(name = "oldbalance", type = Double.class),
				@ColumnResult(name = "currentbalance", type = Double.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "transactionremarks", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getRechargeDetaislByTransactionDateAndTransactionGroupType", query = "SELECT rl.operator_id as operatorid,op.Operator_Name as operatorname,rl.lco_amount AS amount,rl.transaction_remarks1 as transactionremarks,rl.transaction_date as transactiondate,op.Address,op.Contact_Number1 as contactnumber FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE DATE(rl.transaction_date) = :date AND rl.transaction_group_type = :type", resultSetMapping = "Mapping.GetRechargeDetailsByDate")
@NamedNativeQuery(name = "RechargeLog.getRechargeDetailsByYearMonthAndTransactionGroupType", query = "SELECT rl.operator_id as operatorid,op.Operator_Name as operatorname,rl.lco_amount AS amount,rl.transaction_remarks1 as transactionremarks,rl.transaction_date as transactiondate,op.Address,op.Contact_Number1 as contactnumber FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE month(rl.transaction_date) =:month AND year(transaction_date)=:year and rl.transaction_group_type = :type", resultSetMapping = "Mapping.GetRechargeDetailsByDate")
@NamedNativeQuery(name = "RechargeLog.getRechargeDetailsByYearAndTransactionGroupType", query = "SELECT rl.operator_id as operatorid,op.Operator_Name as operatorname,rl.lco_amount AS amount,rl.transaction_remarks1 as transactionremarks,rl.transaction_date as transactiondate,op.Address,op.Contact_Number1 as contactnumber FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE year(transaction_date)=:year and rl.transaction_group_type = :type", resultSetMapping = "Mapping.GetRechargeDetailsByDate")
@SqlResultSetMapping(name = "Mapping.GetRechargeDetailsByDate", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "amount", type = double.class),
				@ColumnResult(name = "transactionremarks", type = String.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "contactnumber", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getRefundDetailsByreferenceIdAndTransactionGroupTypeAndOperatorid", query = "SELECT rl.id AS id,rl.operator_id AS operatorid, rl.transaction_group_type AS transactiongrouptype,rl.transaction_date AS transactiondate,rl.transaction_remarks1 AS transactionremarks,rl.transaction_remarks2 AS transactionremarks1,rl.castype AS castype,rl.lco_amount AS amount,rl.days AS days, rl.package_id AS packageid,rl.reference_id AS referenceid,pm.product_name as packagename,op.balance as balance,op.operator_name as operatorname FROM recharge_log rl JOIN operator op ON rl.operator_id = op.operator_id JOIN  package_master pm ON rl.package_id = pm.id WHERE  rl.operator_id = :operatorid AND rl.reference_id =:referenceid AND rl.transaction_group_type != :type AND rl.is_refund = 0", resultSetMapping = "Mapping.GetRefundDetails")
@NamedNativeQuery(name = "RechargeLog.getRefundDetailsByTransactionGroupTypeAndOperatorid", query = "select rl.id AS id,rl.operator_id AS operatorid, rl.transaction_group_type AS transactiongrouptype,rl.transaction_date AS transactiondate,rl.transaction_remarks1 AS transactionremarks,rl.transaction_remarks2 AS transactionremarks1,rl.castype AS castype,rl.lco_amount AS amount,rl.days AS days, rl.package_id AS packageid,rl.reference_id AS referenceid,pm.product_name as packagename,op.balance as balance,op.operator_name as operatorname FROM recharge_log rl  join operator op on  rl.operator_id=op.operator_id join package_master pm on (rl.package_id=pm.id || rl.package_id!=pm.id) where  rl.operator_id=:operatorid and rl.transaction_group_type=:type and rl.transaction_group_type!=5 and rl.is_refund=0 group by rl.id", resultSetMapping = "Mapping.GetRefundDetails")
@SqlResultSetMapping(name = "Mapping.GetRefundDetails", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "transactionremarks", type = String.class),
				@ColumnResult(name = "transactionremarks1", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "amount", type = Double.class), @ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "referenceid", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "balance", type = Double.class),
				@ColumnResult(name = "operatorname", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getRechargeLogBySmartcardProductList", query = "SELECT rl.id, pm.id as packageid,rl.reference_id as referenceid, rl.transaction_group_type as transactiongrouptype,tgm.transaction_group AS transactiongroupname, ROUND(rl.tax, 2) AS tax,rl.transaction_date as transactiondate, pm.product_name as packagename, rl.days, rl.lco_amount as lcoamount,ROUND(rl.mrp, 2) AS mrp, rl.customer_amount as customeramount, rl.expiry_date AS expirydate FROM recharge_log rl JOIN package_master pm ON rl.package_id = pm.id JOIN transaction_group_master tgm ON rl.transaction_group_type = tgm.id WHERE rl.reference_id = :smartcard AND rl.id IN (SELECT MAX(id) FROM recharge_log WHERE reference_id = :smartcard AND find_in_set(package_id,:productlist) GROUP BY package_id) ORDER BY rl.transaction_date", resultSetMapping = "Mapping.MappingRechargeLogBySmartcardProductList")
@NamedNativeQuery(name = "RechargeLog.getRechargeLogListByMonthYearSmartcard", query = "SELECT recharge_log.id,package_master.id AS packageid,recharge_log.reference_id as referenceid,recharge_log.transaction_group_type as transactiongrouptype,transaction_group_master.transaction_group AS transactiongroupname,ROUND(recharge_log.tax, 2) AS tax,recharge_log.transaction_date as transactiondate,package_master.product_name as packagename,recharge_log.days,recharge_log.lco_amount as lcoamount,ROUND(recharge_log.mrp, 2) AS mrp,recharge_log.customer_amount as customeramount,recharge_log.expiry_date AS expirydate FROM recharge_log JOIN package_master ON recharge_log.package_id = package_master.id JOIN  transaction_group_master ON recharge_log.transaction_group_type = transaction_group_master.id WHERE recharge_log.reference_id = :smartcard AND YEAR(recharge_log.transaction_date) = :year AND MONTH(recharge_log.transaction_date) = :month", resultSetMapping = "Mapping.MappingRechargeLogBySmartcardProductList")
@SqlResultSetMapping(name = "Mapping.MappingRechargeLogBySmartcardProductList", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "referenceid", type = String.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "transactiongroupname", type = String.class),
				@ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "lcoamount", type = Double.class),
				@ColumnResult(name = "mrp", type = Double.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "expirydate", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getRechargeListByFromdateTodateRetailerIdAndOperatorId", query = "SELECT sm.customer_name AS customername, sa.boxid AS boxid,sm.mobile_no AS mobileno, sa.smartcard AS smartcard,rl.castype AS castype,cas.cas_name as casname, rl.transaction_group_type AS transactiongrouptype, rl.old_balance AS oldbalance,rl.current_balance AS currentbalance,rl.transaction_remarks2 AS transactionremarks2,rl.transaction_date AS transactiondate,ROUND(rl.customer_amount, 2) AS customeramount, ROUND(rl.lco_amount, 2) AS lcoamount,rl.days AS days, pm.product_name AS productname,ROUND(rl.tax, 2) AS tax,ROUND(rl.mrp, 2) AS mrp FROM recharge_log AS rl JOIN subscriber_accounts AS sa ON sa.smartcard = rl.reference_id JOIN subscriber_mst AS sm ON sa.sub_id = sm.id JOIN package_master AS pm ON pm.id = rl.package_id join cas_master as cas on cas.id=rl.castype WHERE rl.operator_id = :operatorid AND date(rl.transaction_date) BETWEEN :fromdate AND :todate AND rl.extra1 = :retailerid AND rl.is_refund = 0 ORDER BY  rl.transaction_date DESC", resultSetMapping = "Mapping.GetSublcoReports")
@NamedNativeQuery(name = "RechargeLog.getRechargeListByMonthYearRetailerIdAndOperatorId", query = "SELECT sm.customer_name AS customername, sa.boxid AS boxid,sm.mobile_no AS mobileno, sa.smartcard AS smartcard,rl.castype AS castype,cas.cas_name as casname, rl.transaction_group_type AS transactiongrouptype, rl.old_balance AS oldbalance,rl.current_balance AS currentbalance,rl.transaction_remarks2 AS transactionremarks2,rl.transaction_date AS transactiondate,ROUND(rl.customer_amount, 2) AS customeramount, ROUND(rl.lco_amount, 2) AS lcoamount,rl.days AS days, pm.product_name AS productname,ROUND(rl.tax, 2) AS tax,ROUND(rl.mrp, 2) AS mrp FROM recharge_log AS rl JOIN subscriber_accounts AS sa ON sa.smartcard = rl.reference_id JOIN subscriber_mst AS sm ON sa.sub_id = sm.id JOIN package_master AS pm ON pm.id = rl.package_id join cas_master as cas on cas.id=rl.castype where   rl.operator_id=:operatorid  and month(rl.transaction_date)=:month and year(rl.transaction_date)=:year and rl.extra1=:retailerid and is_refund=0 order by rl.transaction_date desc", resultSetMapping = "Mapping.GetSublcoReports")
@SqlResultSetMapping(name = "Mapping.GetSublcoReports", classes = {
		@ConstructorResult(targetClass = SublcoReportDTO.class, columns = {
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "oldbalance", type = BigDecimal.class),
				@ColumnResult(name = "currentbalance", type = BigDecimal.class),
				@ColumnResult(name = "transactionremarks2", type = String.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "tax", type = BigDecimal.class),
				@ColumnResult(name = "mrp", type = BigDecimal.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "recharge_log")

public class RechargeLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "operator_id", nullable = false)
	private int operatorId;

	@Column(name = "reference_id")
	private String referenceId;

	@Column(name = "old_balance")
	private double oldBalance = 0.00;

	@Column(name = "transaction_type")
	private int transactionType = 0;

	@Column(name = "payment_mode")
	private int paymentMode = 0;

	@Column(name = "lco_amount")
	private double lcoAmount = 0.00;

	@Column(name = "transaction_group_type")
	private int transactionGroupType = 0;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "expiry_date")
	private String expiryDate;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "transaction_date")
	private String transactionDate;

	@Column(name = "transaction_remarks1")
	private String transactionRemarks1;

	@Column(name = "transaction_remarks2")
	private String transactionRemarks2;

	@Column(name = "current_balance")
	private double currentBalance = 0.00;

	@Column(name = "is_refund")
	private boolean isRefund = false;

	@Column(name = "is_refund_remarks")
	private String isRefundRemarks;

	@Column(name = "is_refund_type")
	private String isRefundType;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "refund_date")
	private String refundDate;

	@Column(name = "package_id")
	private int packageId = 0;

	@Column(name = "days")
	private int days = 0;

	@Column(name = "customer_amount")
	private double customerAmount;

	@Column(name = "ip")
	private String ip;

	@Column(name = "lco_commission")
	private double lcoCommission = 0.00;

	@Column(name = "castype")
	private int castype;

	@Column(name = "extra1")
	private String extra1;

	@Column(name = "tax")
	private double tax = 0.00;

	@Column(name = "extra2")
	private String extra2;

	@Column(name = "mrp")
	private double mrp = 0.00;

	@Column(name = "extra3")
	private String extra3;

	@Column(name = "bill_no")
	private long billNo = 0l;

	@Column(name = "lco_discount", columnDefinition = "decimal(10,2) default '0.00'")
	private double lcoDiscount = 0.00;

	@Column(name = "transaction_id", unique = true)
	private String transactionId;

	@Column(name = "submsocomission")
	private double submsocommission = 0.00;

	@Column(name = "subscriber_discount")
	private Double subscriberDiscount = 0.00;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "collection_date")
	private String collectionDate;

	@Column(name = "iscollected", columnDefinition = "tinyint(1) default '1'")
	private boolean isCollected = false;

	@Column(name = "lco_group_id")
	private int lcoGroupId = 0;

	@Column(name = "comment", length = 150, columnDefinition = "varchar(150) default 'NO COMMENT'")
	private String comment;

	@Column(name = "isDistributor")
	private boolean isdistributor = false;

}
