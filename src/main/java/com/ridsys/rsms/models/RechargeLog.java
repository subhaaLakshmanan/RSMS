package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.ActiveExpiryCountDifferenceDTO;
import com.ridsys.rsms.DTO.AmountListDTO;
import com.ridsys.rsms.DTO.BillDTO;
import com.ridsys.rsms.DTO.LcoModelwiseActiveSubCountDTO;
import com.ridsys.rsms.DTO.OpDashboardCancelSubDTO;
import com.ridsys.rsms.DTO.OperatorDashboardRechargeDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.RechargeLogDeductionDTO;
import com.ridsys.rsms.DTO.RechargeLogHistoryDTO;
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
				@ColumnResult(name = "amount", type = BigDecimal.class),
				@ColumnResult(name = "month", type = String.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class),

		}) })
@NamedNativeQuery(name = "RechargeLog.getRechargeDetailsforBarchart", query = "select count(id) as count,month(transaction_date) as month, CASE WHEN transaction_group_type = 2 THEN 'Base Package'WHEN transaction_group_type = 3 THEN 'Addon Package' ELSE 'Alacarte' END AS packagename from recharge_log where operator_id=:operatorid and transaction_group_type=:packageid AND YEAR(transaction_date) = YEAR(NOW()) group  by month(transaction_date)", resultSetMapping = "Mapping.GetRechargelogDetailsForBarChart")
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
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "oldbalance", type = BigDecimal.class),
				@ColumnResult(name = "currentbalance", type = BigDecimal.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "transactionremarks", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getRechargeDetaislByTransactionDateAndTransactionGroupType", query = "SELECT rl.operator_id as operatorid,op.Operator_Name as operatorname,rl.lco_amount AS amount,rl.transaction_remarks1 as transactionremarks,rl.transaction_date as transactiondate,op.Address,op.Contact_Number1 as contactnumber FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE DATE(rl.transaction_date) = :date AND rl.transaction_group_type = :type order by rl.transaction_date desc", resultSetMapping = "Mapping.GetRechargeDetailsByDate")
@NamedNativeQuery(name = "RechargeLog.getRechargeDetailsByYearMonthAndTransactionGroupType", query = "SELECT rl.operator_id as operatorid,op.Operator_Name as operatorname,rl.lco_amount AS amount,rl.transaction_remarks1 as transactionremarks,rl.transaction_date as transactiondate,op.Address,op.Contact_Number1 as contactnumber FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE month(rl.transaction_date) =:month AND year(transaction_date)=:year and rl.transaction_group_type = :type order by rl.transaction_date desc", resultSetMapping = "Mapping.GetRechargeDetailsByDate")
@NamedNativeQuery(name = "RechargeLog.getRechargeDetailsByYearAndTransactionGroupType", query = "SELECT rl.operator_id as operatorid,op.Operator_Name as operatorname,rl.lco_amount AS amount,rl.transaction_remarks1 as transactionremarks,rl.transaction_date as transactiondate,op.Address,op.Contact_Number1 as contactnumber FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE year(transaction_date)=:year and rl.transaction_group_type = :type order by rl.transaction_date desc", resultSetMapping = "Mapping.GetRechargeDetailsByDate")
@SqlResultSetMapping(name = "Mapping.GetRechargeDetailsByDate", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "amount", type = BigDecimal.class),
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
				@ColumnResult(name = "amount", type = BigDecimal.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "referenceid", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "balance", type = BigDecimal.class),
				@ColumnResult(name = "operatorname", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getRechargeLogBySmartcardProductList", query = "SELECT rl.id, pm.id as packageid,rl.reference_id as referenceid, rl.transaction_group_type as transactiongrouptype,tgm.transaction_group AS transactiongroupname, ROUND(rl.tax, 2) AS tax,rl.transaction_date as transactiondate, pm.product_name as packagename, rl.days, rl.lco_amount as lcoamount,ROUND(rl.mrp, 2) AS mrp, rl.customer_amount as customeramount, rl.expiry_date AS expirydate FROM recharge_log rl JOIN package_master pm ON rl.package_id = pm.id JOIN transaction_group_master tgm ON rl.transaction_group_type = tgm.id WHERE rl.reference_id = :smartcard AND rl.id IN (SELECT MAX(id) FROM recharge_log WHERE reference_id = :smartcard AND find_in_set(package_id,:productlist) GROUP BY package_id) ORDER BY rl.transaction_date", resultSetMapping = "Mapping.MappingRechargeLogBySmartcardProductList")
@NamedNativeQuery(name = "RechargeLog.getRechargeLogListByMonthYearSmartcard", query = "SELECT recharge_log.id,package_master.id AS packageid,recharge_log.reference_id as referenceid,recharge_log.transaction_group_type as transactiongrouptype,transaction_group_master.transaction_group AS transactiongroupname,ROUND(recharge_log.tax, 2) AS tax,recharge_log.transaction_date as transactiondate,package_master.product_name as packagename,recharge_log.days,recharge_log.lco_amount as lcoamount,ROUND(recharge_log.mrp, 2) AS mrp,recharge_log.customer_amount as customeramount,recharge_log.expiry_date AS expirydate FROM recharge_log JOIN package_master ON recharge_log.package_id = package_master.id JOIN  transaction_group_master ON recharge_log.transaction_group_type = transaction_group_master.id WHERE recharge_log.reference_id = :smartcard AND YEAR(recharge_log.transaction_date) = :year AND MONTH(recharge_log.transaction_date) = :month", resultSetMapping = "Mapping.MappingRechargeLogBySmartcardProductList")
@NamedNativeQuery(name = "RechargeLog.getRechargeLogBySmartcardreportRecep", query = "select recharge_log.id as id,package_master.id as packageid,recharge_log.reference_id as referenceid,recharge_log.transaction_group_type as transactiongrouptype,transaction_group_master.transaction_group as transactiongroupname,round(recharge_log.tax,2) as tax,recharge_log.transaction_date  as transactiondate,package_master.product_name as packagename,recharge_log.days as days,recharge_log.lco_amount as lcoamount,round(recharge_log.mrp,2) as mrp,recharge_log.customer_amount as customeramount,recharge_log.expiry_date as expirydate from recharge_log,package_master,transaction_group_master where recharge_log.reference_id=:smartcard and year(transaction_date)=:year and month(transaction_date)=:month and transaction_group_type=transaction_group_master.id and package_id=package_master.id", resultSetMapping = "Mapping.MappingRechargeLogBySmartcardProductList")
@NamedNativeQuery(name = "RechargeLog.getRechargeLogBySmartcardreport", query = "select recharge_log.id as id,package_master.id as packageid,recharge_log.reference_id as referenceid,recharge_log.transaction_group_type as transactiongrouptype,transaction_group_master.transaction_group as transactiongroupname,round(recharge_log.tax,2) as tax,recharge_log.transaction_date  as transactiondate,package_master.product_name as packagename,recharge_log.days as days,recharge_log.lco_amount as lcoamount,round(recharge_log.mrp,2) as mrp,recharge_log.customer_amount as customeramount,recharge_log.expiry_date as expirydate from recharge_log,package_master,transaction_group_master,smartcard_allocation as sal,cas_master as cm where recharge_log.reference_id=sal.smartcard and cm.id=sal.castype and cm.isactive=true and recharge_log.reference_id=:smartcard  and year(transaction_date)=:year and month(transaction_date)=:month and transaction_group_type=transaction_group_master.id and package_id=package_master.id", resultSetMapping = "Mapping.MappingRechargeLogBySmartcardProductList")
@SqlResultSetMapping(name = "Mapping.MappingRechargeLogBySmartcardProductList", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "referenceid", type = String.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "transactiongroupname", type = String.class),
				@ColumnResult(name = "tax", type = BigDecimal.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "mrp", type = BigDecimal.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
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

@NamedNativeQuery(name = "RechargeLog.getOpDashboardRechargeReportReceptionByOpidMonthAndYear", query = " select rl.operator_id as operatorid,upper(op.Operator_Name) as operatorname,rl.lco_amount as total,case WHEN rl.transaction_group_type=1 THEN 'RECHARGE' ELSE 'DETECTION' END as type,date_format(rl.transaction_date,'%d-%m-%Y %H:%i:%s') as transactiondate,op.Address,op.Contact_Number1 as mobileno,rl.transaction_remarks1 as remarks,rl.transaction_id as transactionid  from recharge_log as rl join operator as op on op.operator_id=rl.operator_id where month(rl.transaction_date)=:month and year(transaction_date)=:year and (transaction_group_type=1 or transaction_group_type=6) and  op.operator_id=:operatorid", resultSetMapping = "Mapping.GetOpDashboardRechargereport")
@NamedNativeQuery(name = "RechargeLog.getOpDashboardRechargeReportAllByOpidMonthAndYear", query = "select rl.operator_id as operatorid,upper(op.Operator_Name) as operatorname,rl.lco_amount as total,case WHEN rl.transaction_group_type=1 THEN 'RECHARGE' ELSE 'DETECTION' END as type,date_format(rl.transaction_date,'%d-%m-%Y %H:%i:%s') as transactiondate,op.Address,op.Contact_Number1 as mobileno,rl.transaction_remarks1 as remarks,rl.transaction_id as transactionid  from recharge_log as rl join operator as op on op.operator_id=rl.operator_id where month(rl.transaction_date)=:month and year(transaction_date)=:year and (transaction_group_type=1 or transaction_group_type=6) and  op.operator_id=:operatorid and op.isfcas=0", resultSetMapping = "Mapping.GetOpDashboardRechargereport")
@SqlResultSetMapping(name = "Mapping.GetOpDashboardRechargereport", classes = {
		@ConstructorResult(targetClass = OperatorDashboardRechargeDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "total", type = BigDecimal.class),
				@ColumnResult(name = "type", type = String.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = Long.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "transactionid", type = String.class),

		}) })

@NamedNativeQuery(name = "RechargeLog.getCancelsubReportByFromdateTodateOpId", query = "select rl.mrp,rl.tax,rl.lco_commission as lcocommission,((rl.mrp+rl.tax)-rl.lco_commission) as actualamt,rl.customer_amount as customeramount,rl.reference_id as referenceid,sm.customer_name as customername,rl.operator_id as operatorid,op.operator_name as operatorname,rl.lco_amount as lcoamount,rl.transaction_date as transactiondate,rl.expiry_date as expirydate,rl.days,pm.product_name as productname,rl.transaction_remarks1 as remarks1,rl.transaction_remarks2 as remarks2 from recharge_log rl join operator op on op.operator_id=rl.operator_id join package_master pm on pm.id=rl.package_id  join subscriber_accounts sa on sa.smartcard=rl.reference_id join subscriber_mst sm on sm.id=sa.sub_id where (rl.transaction_remarks1 like '%CANCEL%' or rl.transaction_remarks2 like '%CANCEL%') and  rl.operator_id=:operatorid  and date(rl.transaction_date) between :fromdate and :todate", resultSetMapping = "Mapping.GetOpDashboardCancelSubReport")
@SqlResultSetMapping(name = "Mapping.GetOpDashboardCancelSubReport", classes = {
		@ConstructorResult(targetClass = OpDashboardCancelSubDTO.class, columns = {
				@ColumnResult(name = "mrp", type = BigDecimal.class),
				@ColumnResult(name = "tax", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = BigDecimal.class),
				@ColumnResult(name = "actualamt", type = BigDecimal.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "referenceid", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "remarks1", type = String.class),
				@ColumnResult(name = "remarks2", type = String.class),

		}) })

@NamedNativeQuery(name = "RechargeLog.getRechargelogDeductionChequeByMonthYearOpidType", query = "SELECT rl.operator_id AS operatorid,UPPER(op.Operator_Name) AS operatorname,rl.transaction_date AS transactiondate, rl.payment_mode AS paymentmode,rl.lco_amount AS total,CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS type,op.Address AS address,op.Contact_Number1 AS mobileno,rl.transaction_remarks1 AS remarks1,rl.transaction_id AS transactionid FROM recharge_log AS rl JOIN operator AS op ON op.operator_id = rl.operator_id WHERE MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year AND rl.payment_mode = 0 AND ((rl.transaction_group_type IN (1, 6) AND :type = 3  AND (rl.transaction_id IS NULL OR rl.transaction_id = 'NULL')) OR (rl.transaction_group_type IN (1, 6) AND :type = 3 AND op.operator_id = :operatorid AND (rl.transaction_id IS NULL OR rl.transaction_id = 'NULL')) OR (rl.transaction_group_type = 1 AND :type = 1 AND op.operator_id = :operatorid AND (rl.transaction_id IS NULL OR rl.transaction_id = 'NULL')) OR (rl.transaction_group_type = 6 AND :type = 2 AND op.operator_id = :operatorid)  OR (rl.transaction_group_type = 1 AND :type = 1 AND (rl.transaction_id IS NULL OR rl.transaction_id = 'NULL')) OR (rl.transaction_group_type = 6 AND  :type = 2)) ORDER BY rl.operator_id", resultSetMapping = "Mapping.GetRechargeLogDeductionReport")
@NamedNativeQuery(name = "RechargeLog.getRechargelogDeductionCashOrAccountReport", query = "SELECT rl.operator_id AS operatorid,UPPER(op.Operator_Name) AS operatorname,rl.transaction_date AS transactiondate, rl.payment_mode AS paymentmode,rl.lco_amount AS total,CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS type,op.Address AS address,op.Contact_Number1 AS mobileno,rl.transaction_remarks1 AS remarks1,rl.transaction_id AS transactionid FROM recharge_log AS rl JOIN operator AS op ON op.operator_id = rl.operator_id WHERE MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year AND rl.payment_mode = :paymenttype   AND (rl.extra1 = 0 or rl.extra1 is null) AND((rl.transaction_group_type IN (1, 6) AND :type = 3) OR (rl.transaction_group_type IN (1, 6) AND :type = 3 AND op.operator_id = :operatorid) OR (rl.transaction_group_type = 1 AND :type = 1 AND op.operator_id = :operatorid) OR (rl.transaction_group_type = 6 AND :type = 2 AND op.operator_id = :operatorid) OR (rl.transaction_group_type = 1 AND :type = 1) OR (rl.transaction_group_type = 6 AND  :type = 2)) ORDER BY rl.operator_id", resultSetMapping = "Mapping.GetRechargeLogDeductionReport")
@NamedNativeQuery(name = "RechargeLog.getRechargelogAccountTransferReport", query = "SELECT rl.operator_id AS operatorid,UPPER(op.Operator_Name) AS operatorname,rl.transaction_date AS transactiondate, rl.payment_mode AS paymentmode,rl.lco_amount AS total,CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS type,op.Address AS address,op.Contact_Number1 AS mobileno,rl.transaction_remarks1 AS remarks1,rl.transaction_id AS transactionid FROM recharge_log AS rl JOIN operator AS op ON op.operator_id = rl.operator_id WHERE MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year AND  rl.transaction_id is not null and transaction_remarks1 like '%lco portal%'  and opl.gateway_id=5 and opl.flag=0 AND ((rl.transaction_group_type IN (1, 6) AND :type = 3) OR (rl.transaction_group_type IN (1, 6) AND :type = 3 AND op.operator_id = :operatorid) OR (rl.transaction_group_type = 1 AND :type = 1 AND op.operator_id = :operatorid) OR (rl.transaction_group_type = 6 AND :type = 2 AND op.operator_id = :operatorid) OR       (rl.transaction_group_type = 1 AND :type = 1) OR (rl.transaction_group_type = 6 AND  :type = 2)) ORDER BY rl.operator_id", resultSetMapping = "Mapping.GetRechargeLogDeductionReport")
@NamedNativeQuery(name = "RechargeLog.getRechargelogAllReport", query = "SELECT rl.operator_id AS operatorid,UPPER(op.Operator_Name) AS operatorname,rl.transaction_date AS transactiondate,rl.payment_mode AS paymentmode,rl.lco_amount AS total,CASE rl.transaction_group_type WHEN 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS type,op.Address AS address,op.Contact_Number1 AS mobileno,rl.transaction_remarks1 AS remarks1,rl.transaction_id AS transactionid FROM recharge_log AS rl JOIN operator AS op ON op.operator_id = rl.operator_id WHERE MONTH(rl.transaction_date) = 4 AND YEAR(rl.transaction_date) = 2024  AND (rl.extra1 = 0 OR rl.extra1 IS NULL) AND rl.transaction_id is null  AND ((rl.transaction_group_type IN (1, 6) and :type=3) OR (rl.transaction_group_type IN (1, 6) AND :type=3 and op.operator_id=:operatorid) OR (rl.transaction_group_type=1 AND :type=1 and op.operator_id=:operatorid ) OR (rl.transaction_group_type=6 AND :type=2 and op.operator_id=:operatorid ) OR (rl.transaction_group_type=1 AND :type=1) OR (rl.transaction_group_type=6 AND :type=2)) UNION SELECT rl.operator_id AS operatorid,UPPER(op.Operator_Name) AS operatorname,rl.transaction_date AS transactiondate,rl.payment_mode AS paymentmode,rl.lco_amount AS total,CASE rl.transaction_group_type WHEN 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS type, op.Address AS address,op.Contact_Number1 AS mobileno,rl.transaction_remarks1 AS remarks1,rl.transaction_id AS transactionid FROM recharge_log AS rl JOIN operator AS op ON op.operator_id = rl.operator_id JOIN online_payment_log AS opl ON opl.transaction_id = rl.transaction_id WHERE MONTH(rl.transaction_date) = 4 AND YEAR(rl.transaction_date) = 2024 AND (rl.extra1 = 0 or rl.extra1 is null)  and opl.gateway_id=5  and opl.flag=0 AND ((rl.transaction_group_type IN (1, 6) and :type=3) OR (rl.transaction_group_type in(1,6) and :type=3 and op.operator_id=:operatorid) OR (rl.transaction_group_type=1 and :type=1 and op.operator_id=:operatorid) OR (rl.transaction_group_type=1 and :type=1) OR (rl.transaction_group_type=6 and :type=2 and op.operator_id=:operatorid) OR (rl.transaction_group_type=6 and :type=2)) ORDER BY rl.operator_id", resultSetMapping = "Mapping.GetRechargeLogDeductionReport")
@SqlResultSetMapping(name = "Mapping.GetRechargeLogDeductionReport", classes = {
		@ConstructorResult(targetClass = RechargeLogDeductionDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "paymentmode", type = String.class),
				@ColumnResult(name = "total", type = BigDecimal.class),
				@ColumnResult(name = "type", type = String.class), @ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = Long.class),
				@ColumnResult(name = "remarks1", type = String.class),
				@ColumnResult(name = "transactionid", type = String.class),

		}) })

@NamedNativeQuery(name = "RechargeLog.getBillReport", query = "select rl.id as id,op.area as area ,rl.operator_id as operatorid,round(rl.lco_amount) as lcoamount,round(rl.old_balance) as oldbalance,round(rl.current_balance) as currentbalance ,UPPER(op.operator_name) as operatorname,op.name_header as nameheader,op.address as address,rl.bill_no as billno,rl.transaction_date as transactiondate from recharge_log  as rl join operator as op on op.operator_id=rl.operator_id where rl.id=:id", resultSetMapping = "Mapping.GetPrintBillReport")
@SqlResultSetMapping(name = "Mapping.GetPrintBillReport", classes = {
		@ConstructorResult(targetClass = BillDTO.class, columns = { @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "area", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "oldbalance", type = BigDecimal.class),
				@ColumnResult(name = "currentbalance", type = BigDecimal.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "nameheader", type = String.class),
				@ColumnResult(name = "address", type = String.class), @ColumnResult(name = "billno", type = Long.class),
				@ColumnResult(name = "transactiondate", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getAmountListByDateOpid", query = "select rl.operator_id as operatorid,rl.lco_amount as lcoamount,rl.transaction_date as transactiondate,rl.transaction_remarks1 as remarks,rl.is_refund_remarks as refundremarks from recharge_log as rl join operator as op on op.operator_id=rl.operator_id where date(rl.transaction_date)=:date and  transaction_group_type=1  and rl.operator_id=:operatorid", resultSetMapping = "Mapping.getAmountList")
@NamedNativeQuery(name = "RechargeLog.getAmountListByMonthYearOpid", query = "select rl.operator_id as operatorid,rl.lco_amount as lcoamount,rl.transaction_date as transactiondate,rl.transaction_remarks1 as remarks,rl.is_refund_remarks as refundremarks from recharge_log as rl join operator as op on op.operator_id=rl.operator_id where month(rl.transaction_date)=:month and year(transaction_date)=:year and  transaction_group_type=1  and rl.operator_id=:operatorid", resultSetMapping = "Mapping.getAmountList")
@NamedNativeQuery(name = "RechargeLog.getAmountListByYearOpid", query = "select rl.operator_id as operatorid,rl.lco_amount as lcoamount,rl.transaction_date as transactiondate,rl.transaction_remarks1 as remarks,rl.is_refund_remarks as refundremarks from recharge_log as rl join operator as op on op.operator_id=rl.operator_id where  year(transaction_date)=:year and  transaction_group_type=1  and rl.operator_id=:operatorid", resultSetMapping = "Mapping.getAmountList")
@NamedNativeQuery(name = "RechargeLog.getRefundListByDateOpid", query = "select rl.operator_id as operatorid,rl.lco_amount as lcoamount,rl.transaction_date as transactiondate,coalesce(rl.transaction_remarks1,'-') as remarks,rl.is_refund_remarks as refundremarks from recharge_log as rl join  operator as op on op.operator_id=rl.operator_id where date(rl.transaction_date)=:date and  transaction_group_type=6  and rl.operator_id=:operatorid and is_refund=1", resultSetMapping = "Mapping.getAmountList")
@NamedNativeQuery(name = "RechargeLog.getRefundListByMonthYearOpid", query = "select rl.operator_id as operatorid,rl.lco_amount as lcoamount,rl.transaction_date as transactiondate,coalesce(rl.transaction_remarks1,'-') as remarks,rl.is_refund_remarks as refundremarks from recharge_log as rl join  operator as op on op.operator_id=rl.operator_id where month(rl.transaction_date)=:month and year(transaction_date)=:year and  transaction_group_type=6  and rl.operator_id=:operatorid and is_refund=1", resultSetMapping = "Mapping.getAmountList")
@NamedNativeQuery(name = "RechargeLog.getRefundListByYearOpid", query = "select rl.operator_id as operatorid,rl.lco_amount as lcoamount,rl.transaction_date as transactiondate,coalesce(rl.transaction_remarks1,'-') as remarks,rl.is_refund_remarks as refundremarks from recharge_log as rl join  operator as op on op.operator_id=rl.operator_id where year(transaction_date)=:year and  transaction_group_type=6  and rl.operator_id=:operatorid and is_refund=1", resultSetMapping = "Mapping.getAmountList")
@SqlResultSetMapping(name = "Mapping.getAmountList", classes = {
		@ConstructorResult(targetClass = AmountListDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "refundremarks", type = String.class),

		}) })

@NamedNativeQuery(name = "RechargeLog.getAllOperatorReLogByFromdateTodate", query = "select rl.isDistributor,rl.is_refund as isrefund,rl.transaction_group_type as transactiongrouptype,rl.extra2,pm.type,rl.package_id as packageid,if(rl.extra1='NULL',0,rl.extra1) as extra1,rl.comment,am.name as areaname,sm.address,rl.extra3,rl.transaction_remarks2 as remarks2,rl.transaction_type as transactiontype, sm.customer_name as customername,rl.reference_id as referenceid,pm.product_name as productname,rl.days,rl.expiry_date as expirydate,rl.transaction_date as transactiondate,rl.old_balance as oldbalance,rl.lco_amount as lcoamount,rl.current_balance as currentbalance,tg.transaction_group as transactiongroup,rl.transaction_remarks1 as remarks1,case when rl.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rl.transaction_type=3 then 'MSO AMOUNT CREDIT TO LCO WALLET' when rl.transaction_type=4 then 'LCO COMMISSION DEBIT FROM LCO WALLET' when rl.transaction_type=5 then 'LCO COMMISSION CREDIT TO WALLET' else 'Not Define' end  as remarks ,case when rl.extra3=1 then 'MSO' when rl.extra3=2 then 'LCO' when rl.extra3=3  then 'LCOWEB' when rl.extra3=4 then 'SUBLCO' when rl.extra3=5  then 'SUB APP' else '-' end as useragent,rl.operator_id as operatorid,op.operator_name as operatorname from  recharge_log rl join subscriber_accounts  sa on sa.smartcard=rl.reference_id join subscriber_mst  sm on sm.id=sa.sub_id join package_master as pm on pm.id=rl.package_id join transaction_group_master as tg on tg.id=rl.transaction_group_type join operator op on op.operator_id=rl.operator_id join smartcard_allocation sal on sal.smartcard=rl.reference_id join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id where  date(rl.transaction_date)>=:fromdate  and date(rl.transaction_date)<=:todate  order by rl.id", resultSetMapping = "Mapping.GetLcoRechargeHistoryReport")
@NamedNativeQuery(name = "RechargeLog.getOperatorReLogByFromdateTodateOpid", query = "select rl.isDistributor,rl.is_refund as isrefund,rl.transaction_group_type as transactiongrouptype,rl.extra2,pm.type,rl.package_id as packageid,if(rl.extra1='NULL',0,rl.extra1) as extra1,rl.comment,am.name as areaname,sm.address,rl.extra3,rl.transaction_remarks2 as remarks2,rl.transaction_type as transactiontype, sm.customer_name as customername,rl.reference_id as referenceid,pm.product_name as productname,rl.days,rl.expiry_date as expirydate,rl.transaction_date as transactiondate,rl.old_balance as oldbalance,rl.lco_amount as lcoamount,rl.current_balance as currentbalance,tg.transaction_group as transactiongroup,rl.transaction_remarks1 as remarks1,case when rl.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rl.transaction_type=3 then 'MSO AMOUNT CREDIT TO LCO WALLET' when rl.transaction_type=4 then 'LCO COMMISSION DEBIT FROM LCO WALLET' when rl.transaction_type=5 then 'LCO COMMISSION CREDIT TO WALLET' else 'Not Define' end  as remarks ,case when rl.extra3=1 then 'MSO' when rl.extra3=2 then 'LCO' when rl.extra3=3  then 'LCOWEB' when rl.extra3=4 then 'SUBLCO' when rl.extra3=5  then 'SUB APP' else '-' end as useragent,rl.operator_id as operatorid,op.operator_name as operatorname from recharge_log  rl join subscriber_accounts as sa on sa.smartcard=rl.reference_id join subscriber_mst as sm on sm.id=sa.sub_id join package_master as pm on pm.id=rl.package_id join transaction_group_master as tg on tg.id=rl.transaction_group_type join smartcard_allocation sal on sal.smartcard=rl.reference_id join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id join operator op on op.operator_id=rl.operator_id  where  date(rl.transaction_date)>=:fromdate  and date(rl.transaction_date)<=:todate and rl.operator_id=:operatorid  order by rl.id", resultSetMapping = "Mapping.GetLcoRechargeHistoryReport")
@SqlResultSetMapping(name = "Mapping.GetLcoRechargeHistoryReport", classes = {
		@ConstructorResult(targetClass = RechargeLogHistoryDTO.class, columns = {
				@ColumnResult(name = "isDistributor", type = Boolean.class),
				@ColumnResult(name = "isrefund", type = Boolean.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "extra2", type = String.class),
				@ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "extra1", type = String.class),
				@ColumnResult(name = "comment", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "extra3", type = String.class),
				@ColumnResult(name = "remarks2", type = String.class),
				@ColumnResult(name = "transactiontype", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "referenceid", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "oldbalance", type = BigDecimal.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "currentbalance", type = BigDecimal.class),
				@ColumnResult(name = "transactiongroup", type = String.class),
				@ColumnResult(name = "remarks1", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "useragent", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })

@NamedNativeQuery(name = "RechargeLog.getReLogReceptionByFromdateTodateOpidRetailer", query = "select sm.address,if(rel.extra1='NULL',0,rel.extra1) as extra1 ,am.name as areaname,rel.transaction_type as transactiontype , sm.customer_name as customeranme,rel.smartcard,pm.product_name as productname,rel.days,rel.expiry_date as expirydate,rel.log_date as logdate,rel.old_balance as oldbalance,rel.customer_amt as customeramount,rel.new_balance as newbalance,rel.remarks,case when rel.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rel.transaction_type=1 then 'MSO AMOUNT CREDIT TO LCO WALLET'  else 'Not Define' end  as transation_remarks,rel.lco_id as lcoid,op.operator_name as operatorname from  retailer_recharge_log as rel join operator op on op.operator_id=rel.lco_id join transaction_group_master as tg on tg.id=rel.transaction_group_type join retailer_master as r on r.retailer_id=rel.retailer_id join subscriber_accounts as sa on sa.smartcard=rel.smartcard join subscriber_mst as sm on  sm.id=sa.sub_id join package_master as pm  on pm.id=rel.product_id join smartcard_allocation sal on sal.smartcard=rel.smartcard join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id  where  rel.lco_id=:operatorid and r.retailer_id=:retailerid and date(rel.log_date)>=:fromdate and date(rel.log_date)<=:todate  order by rel.id", resultSetMapping = "Mapping.GetRechargeReport")
@NamedNativeQuery(name = "RechargeLog.getReLogAllByFromdateTodateOpidRetailer", query = "select sm.address,if(rel.extra1='NULL',0,rel.extra1) as extra1 ,am.name as areaname,rel.transaction_type as transactiontype , sm.customer_name as customeranme,rel.smartcard,pm.product_name as productname,rel.days,rel.expiry_date as expirydate,rel.log_date as logdate,rel.old_balance as oldbalance,rel.customer_amt as customeramount,rel.new_balance as newbalance,rel.remarks,case when rel.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rel.transaction_type=1 then 'MSO AMOUNT CREDIT TO LCO WALLET'  else 'Not Define' end  as transation_remarks,rel.lco_id as lcoid,op.operator_name as operatorname from  retailer_recharge_log as rel join operator op on op.operator_id=rel.lco_id join transaction_group_master as tg on tg.id=rel.transaction_group_type join retailer_master as r on r.retailer_id=rel.retailer_id join subscriber_accounts as sa on sa.smartcard=rel.smartcard join subscriber_mst as sm on  sm.id=sa.sub_id join package_master as pm  on pm.id=rel.product_id join smartcard_allocation sal on sal.smartcard=rel.smartcard join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id  where  rel.lco_id=:operatorid and r.retailer_id=:retailerid and date(rel.log_date)>=:fromdate and date(rel.log_date)<=:todate and cm.isactive=1  order by rel.id", resultSetMapping = "Mapping.GetRechargeReport")
@NamedNativeQuery(name = "RechargeLog.getReLogReceptionByFromdateTodate", query = "select sm.address,if(rel.extra1='NULL',0,rel.extra1) as extra1 ,am.name as areaname,rel.transaction_type as transactiontype , sm.customer_name as customeranme,rel.smartcard,pm.product_name as productname,rel.days,rel.expiry_date as expirydate,rel.log_date as logdate,rel.old_balance as oldbalance,rel.customer_amt as customeramount,rel.new_balance as newbalance,rel.remarks,case when rel.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rel.transaction_type=1 then 'MSO AMOUNT CREDIT TO LCO WALLET'  else 'Not Define' end  as transation_remarks,rel.lco_id as lcoid,op.operator_name as operatorname from  retailer_recharge_log as rel join operator op on op.operator_id=rel.lco_id join transaction_group_master as tg on tg.id=rel.transaction_group_type join retailer_master as r on r.retailer_id=rel.retailer_id join subscriber_accounts as sa on sa.smartcard=rel.smartcard join subscriber_mst as sm on  sm.id=sa.sub_id join package_master as pm  on pm.id=rel.product_id join smartcard_allocation sal on sal.smartcard=rel.smartcard join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id  where  date(rel.log_date)>=:fromdate and date(rel.log_date)<=:todate  order by rel.id", resultSetMapping = "Mapping.GetRechargeReport")
@NamedNativeQuery(name = "RechargeLog.getReLogAllByFromdateTodate", query = "select sm.address,if(rel.extra1='NULL',0,rel.extra1) as extra1 ,am.name as areaname,rel.transaction_type as transactiontype , sm.customer_name as customeranme,rel.smartcard,pm.product_name as productname,rel.days,rel.expiry_date as expirydate,rel.log_date as logdate,rel.old_balance as oldbalance,rel.customer_amt as customeramount,rel.new_balance as newbalance,rel.remarks,case when rel.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rel.transaction_type=1 then 'MSO AMOUNT CREDIT TO LCO WALLET'  else 'Not Define' end  as transation_remarks,rel.lco_id as lcoid,op.operator_name as operatorname from  retailer_recharge_log as rel join operator op on op.operator_id=rel.lco_id join transaction_group_master as tg on tg.id=rel.transaction_group_type join retailer_master as r on r.retailer_id=rel.retailer_id join subscriber_accounts as sa on sa.smartcard=rel.smartcard join subscriber_mst as sm on  sm.id=sa.sub_id join package_master as pm  on pm.id=rel.product_id join smartcard_allocation sal on sal.smartcard=rel.smartcard join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id  where  date(rel.log_date)>=:fromdate and date(rel.log_date)<=:todate and cm.isactive=1  order by rel.id", resultSetMapping = "Mapping.GetRechargeReport")
@NamedNativeQuery(name = "RechargeLog.getReLogReceptionByOperatorFromdateTodate", query = "select sm.address,if(rel.extra1='NULL',0,rel.extra1) as extra1 ,am.name as areaname,rel.transaction_type as transactiontype , sm.customer_name as customeranme,rel.smartcard,pm.product_name as productname,rel.days,rel.expiry_date as expirydate,rel.log_date as logdate,rel.old_balance as oldbalance,rel.customer_amt as customeramount,rel.new_balance as newbalance,rel.remarks,case when rel.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rel.transaction_type=1 then 'MSO AMOUNT CREDIT TO LCO WALLET'  else 'Not Define' end  as transation_remarks,rel.lco_id as lcoid,op.operator_name as operatorname from  retailer_recharge_log as rel join operator op on op.operator_id=rel.lco_id join transaction_group_master as tg on tg.id=rel.transaction_group_type join retailer_master as r on r.retailer_id=rel.retailer_id join subscriber_accounts as sa on sa.smartcard=rel.smartcard join subscriber_mst as sm on  sm.id=sa.sub_id join package_master as pm  on pm.id=rel.product_id join smartcard_allocation sal on sal.smartcard=rel.smartcard join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id  where  date(rel.log_date)>=:fromdate and date(rel.log_date)<=:todate and rel.lco_id=:operatorid   order by rel.id", resultSetMapping = "Mapping.GetRechargeReport")
@NamedNativeQuery(name = "RechargeLog.getReLogAllByOperatorFromdateTodate", query = "select sm.address,if(rel.extra1='NULL',0,rel.extra1) as extra1 ,am.name as areaname,rel.transaction_type as transactiontype , sm.customer_name as customeranme,rel.smartcard,pm.product_name as productname,rel.days,rel.expiry_date as expirydate,rel.log_date as logdate,rel.old_balance as oldbalance,rel.customer_amt as customeramount,rel.new_balance as newbalance,rel.remarks,case when rel.transaction_type=2 then ' MSO AMOUNT DEBIT FROM WALLET' when rel.transaction_type=1 then 'MSO AMOUNT CREDIT TO LCO WALLET'  else 'Not Define' end  as transation_remarks,rel.lco_id as lcoid,op.operator_name as operatorname from  retailer_recharge_log as rel join operator op on op.operator_id=rel.lco_id join transaction_group_master as tg on tg.id=rel.transaction_group_type join retailer_master as r on r.retailer_id=rel.retailer_id join subscriber_accounts as sa on sa.smartcard=rel.smartcard join subscriber_mst as sm on  sm.id=sa.sub_id join package_master as pm  on pm.id=rel.product_id join smartcard_allocation sal on sal.smartcard=rel.smartcard join cas_master cm on cm.id=sal.castype join area_mst as am on am.id=sm.area_id  where  date(rel.log_date)>=:fromdate and date(rel.log_date)<=:todate and rel.lco_id=:operatorid  and cm.isactive=1   order by rel.id", resultSetMapping = "Mapping.GetRechargeReport")
@SqlResultSetMapping(name = "Mapping.GetRechargeReport", classes = {
		@ConstructorResult(targetClass = RechargeLogHistoryDTO.class, columns = {
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "extra1", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "transactiontype", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "oldbalance", type = BigDecimal.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "newbalance", type = BigDecimal.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "transactionremarks", type = String.class),
				@ColumnResult(name = "lcoid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })

///

@NamedNativeQuery(name = "RechargeLog.excludingGSTMonthwiseOP", query = "SELECT rl.transaction_date as transactiondate,rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname,rl.lco_amount AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname,  op.Address as address, op.Contact_Number1 as contactnumber, rl.transaction_id as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype FROM recharge_log AS rl JOIN operator AS op ON rl.operator_id = op.Operator_ID WHERE month(rl.transaction_date)=:month AND year(rl.transaction_date) =:year AND (CASE WHEN :type= 3 THEN rl.transaction_group_type IN (1, 6)  ELSE rl.transaction_group_type = CASE  WHEN :type = 1 THEN 1 WHEN :type = 6 THEN 6 ELSE rl.transaction_group_type END END) AND op.operator_id =:operatorid  AND (CASE WHEN :reporttype = 1 THEN rl.transaction_id IS NOT NULL WHEN :reporttype= 2 THEN rl.transaction_id IS NULL ELSE TRUE END)", resultSetMapping = "Mapping.excludinggst")
@NamedNativeQuery(name = "RechargeLog.excludingGSTMonthwiseWithoutOP", query = "SELECT rl.transaction_date as transactiondate,rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname,SUM(rl.lco_amount) AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname,  op.Address as address, op.Contact_Number1 as contactnumber, rl.transaction_id as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype  FROM recharge_log AS rl JOIN operator AS op ON rl.operator_id = op.Operator_ID WHERE month(rl.transaction_date) =:month AND year(rl.transaction_date) =:year AND (CASE WHEN :type = 3 THEN rl.transaction_group_type IN (1, 6)  ELSE rl.transaction_group_type = CASE  WHEN :type = 1 THEN 1 WHEN :type= 6 THEN 6 ELSE rl.transaction_group_type END END)  AND (CASE WHEN :reporttype= 1 THEN rl.transaction_id IS NOT NULL WHEN :reporttype= 2 THEN rl.transaction_id IS NULL ELSE TRUE END) GROUP BY rl.operator_id, CASE WHEN :type= 3 THEN rl.transaction_group_type ELSE NULL END", resultSetMapping = "Mapping.excludinggst")
@NamedNativeQuery(name = "RechargeLog.excludingGSTDatewiseOP", query = "SELECT rl.transaction_date as transactiondate,rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname,rl.lco_amount AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname,  op.Address as address , op.Contact_Number1 as contactnumber, rl.transaction_id as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype  FROM recharge_log AS rl JOIN operator AS op ON rl.operator_id = op.Operator_ID WHERE DATE(rl.transaction_date) >=:fromdate AND DATE(rl.transaction_date) <=:todate AND (CASE WHEN  :type = 3 THEN rl.transaction_group_type IN (1, 6)  ELSE rl.transaction_group_type = CASE  WHEN  :type = 1 THEN 1 WHEN  :type= 6 THEN 6 ELSE rl.transaction_group_type END END) AND op.operator_id =:operatorid  AND (CASE WHEN :reporttype= 1 THEN rl.transaction_id IS NOT NULL WHEN :reporttype= 2 THEN rl.transaction_id IS NULL ELSE TRUE END);", resultSetMapping = "Mapping.excludinggst")
@NamedNativeQuery(name = "RechargeLog.excludingGSTDatewiseWithoutOP", query = "SELECT rl.transaction_date as transactiondate,rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname,SUM(rl.lco_amount) AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname,  op.Address as address, op.Contact_Number1 as contactnumber, rl.transaction_id as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype  FROM recharge_log AS rl JOIN operator AS op ON rl.operator_id = op.Operator_ID WHERE DATE(rl.transaction_date) >=:fromdate AND DATE(rl.transaction_date) <=:todate AND (CASE WHEN  :type = 3 THEN rl.transaction_group_type IN (1, 6)  ELSE rl.transaction_group_type = CASE  WHEN  :type= 1 THEN 1 WHEN  :type = 6 THEN 6 ELSE rl.transaction_group_type END END)  AND (CASE WHEN :reporttype = 1 THEN rl.transaction_id IS NOT NULL WHEN :reporttype= 2 THEN rl.transaction_id IS NULL ELSE TRUE END) GROUP BY rl.operator_id, CASE WHEN :type = 6 THEN rl.transaction_group_type ELSE NULL END ", resultSetMapping = "Mapping.excludinggst")
@SqlResultSetMapping(name = "Mapping.excludinggst", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "total", type = Double.class),
				@ColumnResult(name = "transactiongroupname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "contactnumber", type = String.class),
				@ColumnResult(name = "transactionid", type = String.class),
				@ColumnResult(name = "transactionremarks", type = String.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class)
		}) })

@NamedNativeQuery(name = "RechargeLog.includingGSTMonthwiseAll", query = "SELECT rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname, rl.transaction_date AS  transactiondate, rl.lco_amount AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname, op.Address as address, op.Contact_Number1 as contactnumber, coalesce(rl.transaction_id,'-') as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype, CASE WHEN rl.transaction_id IS NULL AND rl.payment_mode = 0 THEN 'Cheque' WHEN rl.payment_mode = 1 THEN 'Cash' WHEN rl.payment_mode = 2 THEN 'Account Transfer' ELSE 'Online' END AS packagename FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID LEFT JOIN online_payment_log opl ON rl.transaction_id = opl.transaction_id AND opl.gateway_id = 5 AND opl.flag = 0 WHERE  month(rl.transaction_date)=:month and year(transaction_date)=:year AND rl.transaction_group_type IN (1, 6) AND (rl.extra1 = 0 OR rl.extra1 IS NULL) AND (CASE WHEN :type = 3 THEN rl.transaction_group_type IN (1, 6) ELSE rl.transaction_group_type = CASE WHEN :type = 1 THEN 1 WHEN :type = 6 THEN 6 ELSE rl.transaction_group_type END END) AND (:operatorid = 0 OR op.operator_id = :operatorid) AND (rl.extra1 = 0 OR rl.extra1 IS NULL) AND (rl.transaction_id IS NULL OR opl.transaction_id IS NOT NULL) AND (CASE WHEN :reporttype = 3 THEN (rl.payment_mode = 0 AND rl.transaction_id IS NOT NULL) ELSE TRUE END) ORDER BY rl.operator_id", resultSetMapping = "Mapping.includinggst")
@NamedNativeQuery(name = "RechargeLog.includingGSTMonthwiseOffline", query = "SELECT rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname, rl.transaction_date as transactiondate, rl.lco_amount AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname,op.Address as address, op.Contact_Number1 as contactnumber, coalesce(rl.transaction_id,'-') as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype, CASE WHEN rl.transaction_id IS NULL AND rl.payment_mode = 0 THEN 'Cheque' WHEN rl.payment_mode = 1 THEN 'Cash' WHEN rl.payment_mode = 2 THEN 'Account Transfer' ELSE 'Online' END AS packagename FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE   month(rl.transaction_date)=:month and year(transaction_date)=:year  AND rl.transaction_group_type IN (1, 6) AND rl.payment_mode =:reporttype AND (rl.extra1 = 0 OR rl.extra1 IS NULL) AND (:type = 3 OR rl.transaction_group_type = CASE WHEN :type = 1 THEN 1 WHEN :type = 6 THEN 6 ELSE rl.transaction_group_type END) AND (:operatorid = 0 OR op.operator_id = :operatorid) AND  (CASE WHEN :reporttype= 0 THEN transaction_id IS NULL ELSE TRUE END) ORDER BY rl.operator_id", resultSetMapping = "Mapping.includinggst")
@NamedNativeQuery(name = "RechargeLog.includingGSTDatewiseAll", query = "SELECT rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname, rl.transaction_date as transactiondate, rl.lco_amount AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname, op.Address as address, op.Contact_Number1 as contactnumber, coalesce(rl.transaction_id,'-') as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype, CASE WHEN rl.transaction_id IS NULL AND rl.payment_mode = 0 THEN 'Cheque' WHEN rl.payment_mode = 1 THEN 'Cash' WHEN rl.payment_mode = 2 THEN 'Account Transfer' ELSE 'Online' END AS packagename FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID LEFT JOIN online_payment_log opl ON rl.transaction_id = opl.transaction_id AND opl.gateway_id = 5 AND opl.flag = 0 WHERE date(rl.transaction_date) >=:fromdate AND date(rl.transaction_date) <=:todate AND rl.transaction_group_type IN (1, 6) AND (rl.extra1 = 0 OR rl.extra1 IS NULL) AND (CASE WHEN :type = 3 THEN rl.transaction_group_type IN (1, 6) ELSE rl.transaction_group_type = CASE WHEN :type = 1 THEN 1 WHEN :type = 6 THEN 6 ELSE rl.transaction_group_type END END) AND (:operatorid = 0 OR op.operator_id = :operatorid) AND (rl.extra1 = 0 OR rl.extra1 IS NULL) AND (rl.transaction_id IS NULL OR opl.transaction_id IS NOT NULL) AND (CASE WHEN :reporttype = 3 THEN (rl.payment_mode = 0 AND rl.transaction_id IS NOT NULL) ELSE TRUE END) ORDER BY rl.operator_id", resultSetMapping = "Mapping.includinggst")
@NamedNativeQuery(name = "RechargeLog.includingGSTDatewiseOffline", query = " SELECT rl.operator_id as operatorid, UPPER(op.Operator_Name) AS operatorname, rl.transaction_date as transactiondate, rl.lco_amount AS total, CASE WHEN rl.transaction_group_type = 1 THEN 'RECHARGE' ELSE 'DETECTION' END AS transactiongroupname,op.Address as address, op.Contact_Number1 as contactnumber,coalesce(rl.transaction_id,'-') as transactionid, rl.transaction_remarks1 as transactionremarks,rl.transaction_group_type as transactiongrouptype, CASE WHEN rl.transaction_id IS NULL AND rl.payment_mode = 0 THEN 'Cheque' WHEN rl.payment_mode = 1 THEN 'Cash' WHEN rl.payment_mode = 2 THEN 'Account Transfer' ELSE 'Online' END AS packagename FROM recharge_log rl JOIN operator op ON rl.operator_id = op.Operator_ID WHERE  date(rl.transaction_date) >=:fromdate AND date(rl.transaction_date) <=:todate  AND rl.transaction_group_type IN (1, 6) AND rl.payment_mode =:reporttype AND (rl.extra1 = 0 OR rl.extra1 IS NULL) AND (:type = 3 OR rl.transaction_group_type = CASE WHEN :type = 1 THEN 1 WHEN :type = 6 THEN 6 ELSE rl.transaction_group_type END) AND (:operatorid = 0 OR op.operator_id = :operatorid) AND  (CASE WHEN :reporttype= 0 THEN transaction_id IS NULL ELSE TRUE END) ORDER BY rl.operator_id", resultSetMapping = "Mapping.includinggst")
@SqlResultSetMapping(name = "Mapping.includinggst", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "total", type = Double.class),
				@ColumnResult(name = "transactiongroupname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "contactnumber", type = String.class),
				@ColumnResult(name = "transactionid", type = String.class),
				@ColumnResult(name = "transactionremarks", type = String.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.PaymentdetailsAJK", query = "WITH cheque_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, IF(SUM(rl.lco_amount) IS NULL, 0.00, SUM(rl.lco_amount)) AS cheque_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND rl.transaction_id IS NULL AND rl.payment_mode = 0 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date)), cash_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, IF(SUM(rl.lco_amount) IS NULL, 0.00, SUM(rl.lco_amount)) AS cash_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND rl.transaction_id IS NULL AND rl.payment_mode = 1 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date)), account_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, SUM(rl.lco_amount) AS account_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND rl.payment_mode = 2 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date)), online_cte AS (SELECT transaction_date, SUM(total) AS online_total FROM (SELECT DATE(rl.transaction_date) AS transaction_date, SUM(rl.lco_amount) AS total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND (rl.transaction_id IS NOT NULL OR rl.transaction_id != 'NULL') AND rl.payment_mode IN (0, 3) AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date) UNION ALL SELECT DATE(rrl.log_date) AS transaction_date, SUM(rrl.lco_amount) AS total FROM retailer_recharge_log rrl INNER JOIN operator op ON op.operator_id = rrl.lco_id WHERE MONTH(rrl.log_date) = :month AND YEAR(rrl.log_date) = :year AND (rrl.transaction_id IS NOT NULL OR rrl.transaction_id != 'NULL')) subquery GROUP BY transaction_date), detection_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, SUM(rl.lco_amount) AS detection_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 6 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date)) SELECT transaction_date, COALESCE(MAX(cheque_total), 0) AS cheque, COALESCE(MAX(cash_total), 0) AS cash, COALESCE(MAX(account_total), 0) AS account, COALESCE(MAX(online_total), 0) AS online, COALESCE(MAX(detection_total), 0) AS detection, (COALESCE(MAX(cheque_total), 0) + COALESCE(MAX(cash_total), 0) + COALESCE(MAX(account_total), 0) + COALESCE(MAX(online_total), 0) + COALESCE(MAX(detection_total), 0)) AS total FROM (SELECT ch.transaction_date, ch.cheque_total, NULL AS cash_total, NULL AS account_total, NULL AS online_total, NULL AS detection_total FROM cheque_cte ch UNION ALL SELECT ca.transaction_date, NULL AS cheque_total, ca.cash_total, NULL AS account_total, NULL AS online_total, NULL AS detection_total FROM cash_cte ca UNION ALL SELECT ac.transaction_date, NULL AS cheque_total, NULL AS cash_total, ac.account_total, NULL AS online_total, NULL AS detection_total FROM account_cte ac UNION ALL SELECT onl.transaction_date, NULL AS cheque_total, NULL AS cash_total, NULL AS account_total, onl.online_total, NULL AS detection_total FROM online_cte onl UNION ALL SELECT de.transaction_date, NULL AS cheque_total, NULL AS cash_total, NULL AS account_total, NULL AS online_total, de.detection_total FROM detection_cte de) combined WHERE transaction_date IS NOT NULL GROUP BY transaction_date ORDER BY transaction_date", resultSetMapping = "Mapping.datewisepayment")
@NamedNativeQuery(name = "RechargeLog.Paymentdetails", query = "WITH cheque_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, IF(SUM(rl.lco_amount) IS NULL, 0.00, SUM(rl.lco_amount)) AS cheque_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND rl.transaction_id IS NULL AND rl.payment_mode = 0 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date)), cash_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, IF(SUM(rl.lco_amount) IS NULL, 0.00, SUM(rl.lco_amount)) AS cash_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND rl.transaction_id IS NULL AND rl.payment_mode = 1 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date)= :year GROUP BY DATE(rl.transaction_date)), account_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, SUM(rl.lco_amount) AS account_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND rl.payment_mode = 2 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date)), online_cte AS (SELECT transaction_date, SUM(total) AS online_total FROM (SELECT DATE(rl.transaction_date) AS transaction_date, SUM(rl.lco_amount) AS total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 1 AND (rl.transaction_id IS NOT NULL OR rl.transaction_id != 'NULL') AND rl.payment_mode IN (0, 3) AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date) UNION ALL SELECT DATE(rrl.log_date) AS transaction_date, SUM(rrl.lco_amount) AS total FROM retailer_recharge_log rrl INNER JOIN operator op ON op.operator_id = rrl.lco_id WHERE MONTH(rrl.log_date) = :month AND YEAR(rrl.log_date) = :year AND (rrl.transaction_id IS NOT NULL OR rrl.transaction_id != 'NULL')) subquery GROUP BY transaction_date), detection_cte AS (SELECT DATE(rl.transaction_date) AS transaction_date, SUM(rl.lco_amount) AS detection_total FROM recharge_log rl INNER JOIN operator op ON rl.operator_id = op.operator_id WHERE rl.transaction_group_type = 6 AND MONTH(rl.transaction_date) = :month AND YEAR(rl.transaction_date) = :year GROUP BY DATE(rl.transaction_date)) SELECT transaction_date, COALESCE(MAX(cheque_total), 0) AS cheque, COALESCE(MAX(cash_total), 0) AS cash, COALESCE(MAX(account_total), 0) AS account, COALESCE(MAX(online_total), 0) AS online, COALESCE(MAX(detection_total), 0) AS detection, (COALESCE(MAX(cheque_total), 0) + COALESCE(MAX(cash_total), 0) + COALESCE(MAX(account_total), 0) + COALESCE(MAX(online_total), 0) + COALESCE(MAX(detection_total), 0)) AS total FROM (SELECT ch.transaction_date, ch.cheque_total, NULL AS cash_total, NULL AS account_total, NULL AS online_total, NULL AS detection_total FROM cheque_cte ch UNION ALL SELECT ca.transaction_date, NULL AS cheque_total, ca.cash_total, NULL AS account_total, NULL AS online_total, NULL AS detection_total FROM cash_cte ca UNION ALL SELECT ac.transaction_date, NULL AS cheque_total, NULL AS cash_total, ac.account_total, NULL AS online_total, NULL AS detection_total FROM account_cte ac UNION ALL SELECT onl.transaction_date, NULL AS cheque_total, NULL AS cash_total, NULL AS account_total, onl.online_total, NULL AS detection_total FROM online_cte onl UNION ALL SELECT de.transaction_date, NULL AS cheque_total, NULL AS cash_total, NULL AS account_total, NULL AS online_total, de.detection_total FROM detection_cte de) combined WHERE transaction_date IS NOT NULL GROUP BY transaction_date ORDER BY transaction_date;", resultSetMapping = "Mapping.datewisepayment")
@SqlResultSetMapping(name = "Mapping.datewisepayment", classes = {
		@ConstructorResult(targetClass = RechargeLogDTO.class, columns = {
				@ColumnResult(name = "transaction_date", type = String.class),
				@ColumnResult(name = "cheque", type = Double.class), @ColumnResult(name = "cash", type = Double.class),
				@ColumnResult(name = "account", type = Double.class),
				@ColumnResult(name = "online", type = Double.class),
				@ColumnResult(name = "detection", type = Double.class),
				@ColumnResult(name = "total", type = Double.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getallrechargeForOperatorlist", query = "SELECT 0 as customerno,0 as dummyarea, IF(rl.extra1 = 'NULL', 0, rl.extra1) AS extra1, rl.comment, sm.address, am.name as areaname, rl.extra3 as extra3, rl.transaction_remarks2 as remarks2, rl.transaction_type as transactiontype, sm.customer_name as customername, rl.reference_id as referenceid, pm.product_name as productname, rl.days as days, rl.expiry_date as expirydate, rl.transaction_date as transactiondate, rl.old_balance as oldbalance, rl.lco_amount as lcoamount, rl.current_balance as currentbalance, tg.transaction_group as transactiongroup, rl.transaction_remarks1 as remarks1, CASE WHEN rl.transaction_type = 2 THEN 'MSO AMOUNT DEBIT FROM WALLET' WHEN rl.transaction_type = 3 THEN 'MSO AMOUNT CREDIT TO LCO WALLET' WHEN rl.transaction_type = 4 THEN 'LCO COMMISSION DEBIT FROM LCO WALLET' WHEN rl.transaction_type = 5 THEN 'LCO COMMISSION CREDIT TO WALLET' ELSE 'Not Define' END AS remarks, CASE WHEN rl.extra3 = 1 THEN 'MSO' WHEN rl.extra3 = 2 THEN 'LCO' WHEN rl.extra3 = 3 THEN 'LCOWEB' WHEN rl.extra3 = 4 THEN 'SUBLCO' WHEN rl.extra3 = 5 THEN 'SUB APP' ELSE '-' END AS useragent, rl.operator_id as operatorid, op.operator_name as operatorname FROM operator AS op JOIN recharge_log AS rl ON op.operator_id = rl.operator_id JOIN subscriber_accounts AS sa ON sa.smartcard = rl.reference_id JOIN subscriber_mst AS sm ON sm.id = sa.sub_id JOIN package_master AS pm ON pm.id = rl.package_id JOIN transaction_group_master AS tg ON tg.id = rl.transaction_group_type JOIN smartcard_allocation AS sal ON sal.smartcard = rl.reference_id JOIN cas_master AS cm ON cm.id = sal.castype JOIN area_mst AS am ON sm.area_id = am.id WHERE (:smartcard='0' OR rl.reference_id = :smartcard) AND (:operatorid = 0 OR rl.operator_id = :operatorid) AND  DATE(rl.transaction_date) >= :fromdate AND DATE(rl.transaction_date) <= :todate AND (:useragent ='0' OR rl.extra3 = :useragent) AND op.operator_id = rl.operator_id and cm.isactive=1 ORDER BY rl.id", resultSetMapping = "Mapping.rechargereportlist")
@NamedNativeQuery(name = "RechargeLog.getallrechargeForReceptionOperator", query = "SELECT 0 as customerno,0 as dummyarea, IF(rl.extra1 = 'NULL', 0, rl.extra1) AS extra1, rl.comment, sm.address, am.name as areaname, rl.extra3 as extra3, rl.transaction_remarks2 as remarks2, rl.transaction_type as transactiontype, sm.customer_name as customername, rl.reference_id as referenceid, pm.product_name as productname, rl.days as days, rl.expiry_date as expirydate, rl.transaction_date as transactiondate, rl.old_balance as oldbalance, rl.lco_amount as lcoamount, rl.current_balance as currentbalance, tg.transaction_group as transactiongroup, rl.transaction_remarks1 as remarks1, CASE WHEN rl.transaction_type = 2 THEN 'MSO AMOUNT DEBIT FROM WALLET' WHEN rl.transaction_type = 3 THEN 'MSO AMOUNT CREDIT TO LCO WALLET' WHEN rl.transaction_type = 4 THEN 'LCO COMMISSION DEBIT FROM LCO WALLET' WHEN rl.transaction_type = 5 THEN 'LCO COMMISSION CREDIT TO WALLET' ELSE 'Not Define' END AS remarks, CASE WHEN rl.extra3 = 1 THEN 'MSO' WHEN rl.extra3 = 2 THEN 'LCO' WHEN rl.extra3 = 3 THEN 'LCOWEB' WHEN rl.extra3 = 4 THEN 'SUBLCO' WHEN rl.extra3 = 5 THEN 'SUB APP' ELSE '-' END AS useragent, rl.operator_id as operatorid, op.operator_name as operatorname FROM operator AS op JOIN recharge_log AS rl ON op.operator_id = rl.operator_id JOIN subscriber_accounts AS sa ON sa.smartcard = rl.reference_id JOIN subscriber_mst AS sm ON sm.id = sa.sub_id JOIN package_master AS pm ON pm.id = rl.package_id JOIN transaction_group_master AS tg ON tg.id = rl.transaction_group_type JOIN smartcard_allocation AS sal ON sal.smartcard = rl.reference_id JOIN cas_master AS cm ON cm.id = sal.castype JOIN area_mst AS am ON sm.area_id = am.id WHERE (:smartcard='0' OR rl.reference_id = :smartcard) AND (:operatorid = 0 OR rl.operator_id = :operatorid) AND  DATE(rl.transaction_date) >= :fromdate AND DATE(rl.transaction_date) <= :todate AND (:useragent ='0' OR rl.extra3 = :useragent) AND op.operator_id = rl.operator_id ORDER BY rl.id", resultSetMapping = "Mapping.rechargereportlist")
@SqlResultSetMapping(name = "Mapping.rechargereportlist", classes = {
		@ConstructorResult(targetClass = RechargeLogHistoryDTO.class, columns = {
				@ColumnResult(name = "customerno", type = Integer.class),
				@ColumnResult(name = "dummyarea", type = Integer.class),
				@ColumnResult(name = "extra1", type = String.class),
				@ColumnResult(name = "comment", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "extra3", type = String.class),
				@ColumnResult(name = "remarks2", type = String.class),
				@ColumnResult(name = "transactiontype", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "referenceid", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "oldbalance", type = BigDecimal.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "currentbalance", type = BigDecimal.class),
				@ColumnResult(name = "transactiongroup", type = String.class),
				@ColumnResult(name = "remarks1", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "useragent", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.lcowiseBandwidthAll", query = "SELECT  coalesce(op.operator_id,0) as operatorid,op.operator_name AS operatorname,coalesce(op.Contact_Number1,0) as mobileno,op.Area as areaname,COUNT(sa.id) AS total,coalesce(SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END),0) AS lcoend,coalesce(SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END),0) AS subscriberend,coalesce(SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END),0) AS active,coalesce(SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END),0) AS expiry FROM  operator op LEFT JOIN  smartcard_allocation sa ON op.operator_id = sa.operator_id LEFT JOIN subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN  smartcard_package sp ON sp.smartcard = sa.smartcard WHERE   (op.area LIKE '%DINDIGUL%' OR op.area LIKE '%Kanniyakumari%' OR op.area LIKE '%Madurai%' OR op.area LIKE '%PERAMBALUR%' OR op.area LIKE '%SALEM%' OR op.area LIKE '%Virudhunagar%' OR op.area LIKE '%THENKASI%' OR op.area LIKE '%Vellicode%' OR op.area LIKE '%Kaniyakumarai%') and (:model=0 or (SUBSTRING(sa.box_id, 5, 3) =:model))  GROUP BY area, op.operator_id, op.operator_name, op.Contact_Number1 UNION ALL SELECT  0 AS operatorid,NULL AS operatorname, 0 AS mobileno,'Total' AS areaname, COUNT(sa.id) AS total,coalesce(SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END),0) AS lcoend,coalesce(SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END),0) AS subscriberend,coalesce(SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END),0) AS active, coalesce(SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END),0) AS expiry FROM   smartcard_allocation sa LEFT JOIN  subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN   smartcard_package sp ON sp.smartcard = sa.smartcard WHERE   sa.operator_id IN (SELECT operator_id FROM operator op WHERE (op.area LIKE '%DINDIGUL%' OR op.area LIKE '%Kanniyakumari%' OR op.area LIKE '%Madurai%' OR op.area LIKE '%PERAMBALUR%' OR op.area LIKE '%SALEM%' OR op.area LIKE '%Virudhunagar%' OR op.area LIKE '%THENKASI%' OR op.area LIKE '%Vellicode%' OR op.area LIKE '%Kaniyakumarai%') and (:model=0 or (SUBSTRING(sa.box_id, 5, 3) =:model)))  GROUP BY  areaname ORDER BY CASE WHEN areaname = 'Total' THEN 1 ELSE 0 END, operatorid", resultSetMapping = "Mapping.lcowiseactivesub")
@NamedNativeQuery(name = "RechargeLog.lcowiseBandwidthRcas", query = "SELECT  coalesce(op.operator_id,0) as operatorid,op.operator_name AS operatorname,op.Contact_Number1 as mobileno,op.Area as areaname, COUNT(sa.id) AS total, SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend, SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend, SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active, SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM operator op LEFT JOIN smartcard_allocation sa ON op.operator_id = sa.operator_id AND sa.castype IN (1, 8) LEFT JOIN subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN smartcard_package sp ON sp.smartcard = sa.smartcard WHERE op.area LIKE '%DINDIGUL%' OR op.area LIKE '%Kanniyakumari%' OR op.area LIKE '%Madurai%' OR op.area LIKE '%PERAMBALUR%' OR op.area LIKE '%SALEM%' OR op.area LIKE '%Virudhunagar%' OR op.area LIKE '%THENKASI%' OR op.area LIKE '%Vellicode%' OR op.area LIKE '%Kaniyakumarai%'  and (:model=0 or (SUBSTRING(sa.box_id, 5, 3) =:model))   GROUP BY op.area, op.operator_id, op.operator_name, op.Contact_Number1 UNION ALL SELECT NULL AS operatorid, 'NULL' AS operatorname, NULL AS mobileno, 'Total' AS areaname, COUNT(sa.id) AS total, SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend, SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend, SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active, SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM smartcard_allocation sa LEFT JOIN subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN smartcard_package sp ON sp.smartcard = sa.smartcard WHERE sa.castype IN (1, 8) AND sa.operator_id IN (SELECT operator_id FROM operator WHERE area LIKE '%DINDIGUL%' OR area LIKE '%Kanniyakumari%' OR area LIKE '%Madurai%' OR area LIKE '%PERAMBALUR%' OR area LIKE '%SALEM%' OR area LIKE '%Virudhunagar%' OR area LIKE '%THENKASI%' OR area LIKE '%Vellicode%' OR area LIKE '%Kaniyakumarai%')  and (:model=0 or (SUBSTRING(sa.box_id, 5, 3) =:model))  GROUP BY areaname ORDER BY CASE WHEN areaname = 'Total' THEN 1 ELSE 0 END, operatorid", resultSetMapping = "Mapping.lcowiseactivesub")
@NamedNativeQuery(name = "RechargeLog.lcowiseopmodellist", query = "  SELECT  op.operator_id as operatorid,op.operator_name AS operatorname,op.Contact_Number1 as mobileno,op.Area as areaname,COUNT(sa.id) AS total,SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend,SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend,SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active,SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM operator op LEFT JOIN  smartcard_allocation sa ON op.operator_id = sa.operator_id LEFT JOIN  subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN   smartcard_package sp ON sp.smartcard = sa.smartcard WHERE  (:model=0 or (SUBSTRING(sa.box_id, 5, 3) =:model))  GROUP BY  op.operator_id, op.operator_name UNION ALL SELECT   0 AS operatorid, 'NULL' AS operatorname,0 AS  mobileno,'Total' AS areaname, COUNT(sa.id) AS total, coalesce(SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END),0) AS lcoend,coalesce(SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END),0) AS subscriberend,coalesce(SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END),0) AS active,coalesce(SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END),0) AS expiry FROM  smartcard_allocation sa LEFT JOIN  subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN  smartcard_package sp ON sp.smartcard = sa.smartcard WHERE (:opid=0 or sa.operator_id=:opid) and  (:model=0 or (SUBSTRING(sa.box_id, 5, 3) =:model))  ORDER BY  operatorid IS NULL,operatorid", resultSetMapping = "Mapping.lcowiseactivesub")
@NamedNativeQuery(name = "RechargeLog.lcowiseopmodellistBatch", query = " SELECT op.operator_id as operatorid,op.operator_name AS operatorname,op.Contact_Number1 as mobileno,op.Area as areaname,COUNT(sa.id) AS total,SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend,SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend,SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active,SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM operator op LEFT JOIN  smartcard_allocation sa ON op.operator_id = sa.operator_id LEFT JOIN  subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN   smartcard_package sp ON sp.smartcard = sa.smartcard WHERE  (:opid=0 or sa.operator_id=:opid) and  DATE(sa.created_date) BETWEEN '2024-03-13' AND '2024-03-14' AND SUBSTRING(sa.box_id, 5, 3) = '880' GROUP BY  op.operator_id, op.operator_name", resultSetMapping = "Mapping.lcowiseactivesub")
@NamedNativeQuery(name = "RechargeLog.lcowiseBandwidthRcasBatch", query = " SELECT op.operator_id as operatorid,op.operator_name AS operatorname,op.Contact_Number1 as mobileno,op.Area as areaname, COUNT(sa.id) AS total, SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend, SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend, SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active, SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM operator op LEFT JOIN smartcard_allocation sa ON op.operator_id = sa.operator_id AND sa.castype IN (1,8) AND DATE(sa.created_date) BETWEEN '2024-03-13' AND '2024-03-14' AND SUBSTRING(sa.box_id, 5, 3) = '880' LEFT JOIN subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN smartcard_package sp ON sp.smartcard = sa.smartcard WHERE op.area LIKE '%DINDIGUL%' OR op.area LIKE '%Kanniyakumari%' OR op.area LIKE '%Madurai%' OR op.area LIKE '%PERAMBALUR%' OR op.area LIKE '%SALEM%' OR op.area LIKE '%Virudhunagar%' OR op.area LIKE '%THENKASI%' OR op.area LIKE '%Vellicode%' OR op.area LIKE '%Kaniyakumarai%' GROUP BY op.area, op.operator_id, op.operator_name, op.Contact_Number1 UNION ALL SELECT NULL AS operatorid, 'NULL' AS operatorname, NULL AS mobileno, 'Total' AS areaname, COUNT(sa.id) AS total, SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend, SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend, SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active, SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM smartcard_allocation sa LEFT JOIN subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN smartcard_package sp ON sp.smartcard = sa.smartcard WHERE sa.castype IN (1,8) AND DATE(sa.created_date) BETWEEN '2024-03-13' AND '2024-03-14' AND SUBSTRING(sa.box_id, 5, 3) = '880' AND sa.operator_id IN (SELECT operator_id FROM operator WHERE area LIKE '%DINDIGUL%' OR area LIKE '%Kanniyakumari%' OR area LIKE '%Madurai%' OR area LIKE '%PERAMBALUR%' OR area LIKE '%SALEM%' OR area LIKE '%Virudhunagar%' OR area LIKE '%THENKASI%' OR area LIKE '%Vellicode%' OR area LIKE '%Kaniyakumarai%') GROUP BY areaname ORDER BY CASE WHEN areaname = 'Total' THEN 1 ELSE 0 END, operatorid", resultSetMapping = "Mapping.lcowiseactivesub")
@NamedNativeQuery(name = "RechargeLog.lcowiseBandwidthAllBatch", query = " SELECT op.operator_id as operatorid,op.operator_name AS operatorname,op.Contact_Number1 as mobileno,op.Area as areaname, COUNT(sa.id) AS total, SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend, SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend, SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active, SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM operator op LEFT JOIN smartcard_allocation sa ON op.operator_id = sa.operator_id  AND DATE(sa.created_date) BETWEEN '2024-03-13' AND '2024-03-14' AND SUBSTRING(sa.box_id, 5, 3) = '880' LEFT JOIN subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN smartcard_package sp ON sp.smartcard = sa.smartcard WHERE op.area LIKE '%DINDIGUL%' OR op.area LIKE '%Kanniyakumari%' OR op.area LIKE '%Madurai%' OR op.area LIKE '%PERAMBALUR%' OR op.area LIKE '%SALEM%' OR op.area LIKE '%Virudhunagar%' OR op.area LIKE '%THENKASI%' OR op.area LIKE '%Vellicode%' OR op.area LIKE '%Kaniyakumarai%' GROUP BY op.area, op.operator_id, op.operator_name, op.Contact_Number1 UNION ALL SELECT NULL AS operatorid, 'NULL' AS operatorname, NULL AS mobileno, 'Total' AS areaname, COUNT(sa.id) AS total, SUM(CASE WHEN sa.operator_id != 0 AND (sa.sub_id IS NULL OR sa.sub_id = 0) THEN 1 ELSE 0 END) AS lcoend, SUM(CASE WHEN ssa.status = 0 THEN 1 ELSE 0 END) AS subscriberend, SUM(CASE WHEN sp.expiry_date > NOW() THEN 1 ELSE 0 END) AS active, SUM(CASE WHEN sp.expiry_date < NOW() THEN 1 ELSE 0 END) AS expiry FROM smartcard_allocation sa LEFT JOIN subscriber_accounts ssa ON ssa.smartcard = sa.smartcard LEFT JOIN smartcard_package sp ON sp.smartcard = sa.smartcard WHERE DATE(sa.created_date) BETWEEN '2024-03-13' AND '2024-03-14' AND SUBSTRING(sa.box_id, 5, 3) = '880' AND sa.operator_id IN (SELECT operator_id FROM operator WHERE area LIKE '%DINDIGUL%' OR area LIKE '%Kanniyakumari%' OR area LIKE '%Madurai%' OR area LIKE '%PERAMBALUR%' OR area LIKE '%SALEM%' OR area LIKE '%Virudhunagar%' OR area LIKE '%THENKASI%' OR area LIKE '%Vellicode%' OR area LIKE '%Kaniyakumarai%') GROUP BY areaname ORDER BY CASE WHEN areaname = 'Total' THEN 1 ELSE 0 END, operatorid", resultSetMapping = "Mapping.lcowiseactivesub")
@SqlResultSetMapping(name = "Mapping.lcowiseactivesub", classes = {
		@ConstructorResult(targetClass = LcoModelwiseActiveSubCountDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "mobileno", type = Long.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "total", type = Integer.class),
				@ColumnResult(name = "lcoend", type = Integer.class),
				@ColumnResult(name = "subscriberend", type = Integer.class),
				@ColumnResult(name = "active", type = Integer.class),
				@ColumnResult(name = "expiry", type = Integer.class)

		}) })

@NamedNativeQuery(name = "RechargeLog.getActiveDeactiveDiffByOperatorId", query = "WITH MonthlyTotals AS (SELECT op.operator_id, op.operator_name AS name, op.Contact_Number1 AS mobileno, op.Area, MONTH(sp.expiry_date) AS month, COUNT(sp.id) AS total FROM operator op LEFT JOIN smartcard_allocation sa ON op.operator_id = sa.operator_id LEFT JOIN smartcard_package sp ON sp.smartcard = sa.smartcard AND MONTH(sp.expiry_date) BETWEEN :frommonth AND  :tomonth AND YEAR(sp.expiry_date) = :fromyear AND DATE(sp.expiry_date) < :todate GROUP BY op.operator_id, op.operator_name, op.Contact_Number1, op.Area, MONTH(sp.expiry_date)), ActiveDeactiveCount AS (SELECT op.operator_id, COUNT(CASE WHEN sp.expiry_date > NOW() THEN 1 END) AS active, COUNT(CASE WHEN sp.expiry_date <= NOW() THEN 1 END) AS deactive FROM operator op JOIN smartcard_allocation sa ON op.operator_id = sa.operator_id JOIN smartcard_package sp ON sp.smartcard = sa.smartcard GROUP BY op.operator_id), AggregatedTotals AS (SELECT mt.operator_id, mt.name, mt.mobileno, mt.Area, COALESCE(SUM(CASE WHEN month = :frommonth THEN total ELSE 0 END), 0) AS expiryfrom, COALESCE(SUM(total), 0) AS expiryto, ac.active, ac.deactive FROM MonthlyTotals mt LEFT JOIN ActiveDeactiveCount ac ON mt.operator_id = ac.operator_id GROUP BY mt.operator_id, mt.name, mt.mobileno, mt.Area, ac.active , ac.deactive) SELECT operator_id, name, mobileno, Area, expiryfrom, coalesce(active,0) as active, coalesce(deactive,0) as deactive, expiryto, expiryfrom - expiryto AS difference FROM AggregatedTotals UNION ALL SELECT 0 AS operator_id, '' AS name, 0 AS mobileno, 'Total' AS Area, COALESCE(SUM(expiryfrom), 0) AS expiryfrom, COALESCE(SUM(active), 0) AS active, COALESCE(SUM(deactive), 0) AS deactive, COALESCE(SUM(expiryto), 0) AS expiryto, COALESCE(SUM(expiryfrom) - SUM(expiryto), 0) AS difference FROM AggregatedTotals ORDER BY operator_id", resultSetMapping = "Mapping.expirycountdiff")
@SqlResultSetMapping(name = "Mapping.expirycountdiff", classes = {
		@ConstructorResult(targetClass = ActiveExpiryCountDifferenceDTO.class, columns = {
				@ColumnResult(name = "operator_id", type = Integer.class),
				@ColumnResult(name = "name", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "Area", type = String.class),
				@ColumnResult(name = "expiryfrom", type = Integer.class),
				@ColumnResult(name = "active", type = Integer.class),
				@ColumnResult(name = "deactive", type = Integer.class),
				@ColumnResult(name = "expiryto", type = Integer.class),
				@ColumnResult(name = "difference", type = Integer.class)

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
	private String extra1="0";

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
