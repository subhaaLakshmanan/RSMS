package com.ridsys.rsms.models;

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

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.OnlinePaymentDTO;
import com.ridsys.rsms.DTO.OperatorOnlineDTO;
import com.ridsys.rsms.DTO.SublcoOnlineDTO;

import lombok.Data;

@NamedNativeQuery(name = "OnlinePaymentLog.getAllOperatorOnlineHistory", query = "select OPL.user_id as userid, OPL.t_start_time as logdate,OP.contact_number1 as mobileno,OPL.remarks as remarks,OPL.id as id,IF(OPL.extra1 is NULL,OPL.transaction_id,OPL.extra1) as orderid,OP.operator_name as operatorname,OPL.amount as amount,OPL.status as status, CASE WHEN OPL.resp_msg is NULL THEN 'PENDING' ELSE OPL.resp_msg END as response ,OPL.t_start_time as starttime,OPL.t_end_time as endtime from online_payment_log as OPL join operator as OP where OP.operator_id=OPL.user_id and OPL.user_type=1  and date(OPL.t_start_time)>=:fromdate and date(OPL.t_start_time)<=:todate", resultSetMapping = "Mapping.GetOnlineReport")
@NamedNativeQuery(name = "OnlinePaymentLog.getOperatorOnlineHistory", query = "select OPL.user_id as userid, OPL.t_start_time as logdate,OP.contact_number1 as mobileno,OPL.remarks as remarks,OPL.id as id,IF(OPL.extra1 is NULL,OPL.transaction_id,OPL.extra1) as orderid,OP.operator_name as operatorname,OPL.amount as amount,OPL.status as status, CASE WHEN OPL.resp_msg is NULL THEN 'PENDING' ELSE OPL.resp_msg END as response ,OPL.t_start_time as starttime,OPL.t_end_time as endtime from online_payment_log as OPL join operator as OP where OP.operator_id=OPL.user_id and OPL.user_type=1  and date(OPL.t_start_time)>=:fromdate and date(OPL.t_start_time)<=:todate and OPL.user_id=:operatorid", resultSetMapping = "Mapping.GetOnlineReport")
@SqlResultSetMapping(name = "Mapping.GetOnlineReport", classes = {
		@ConstructorResult(targetClass = OnlinePaymentDTO.class, columns = {
				@ColumnResult(name = "userid", type = Integer.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "mobileno", type = Long.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "id", type = Long.class),
				@ColumnResult(name = "orderid", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "amount", type = BigDecimal.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "response", type = String.class),
				@ColumnResult(name = "starttime", type = String.class),
				@ColumnResult(name = "endtime", type = String.class)

		}) })

@NamedNativeQuery(name = "OnlinePaymentLog.getSublcoOnlineReportByFromdateTodate", query = "select rm.operator_id as operatorid,OPL.user_agent as useragent,OPL.user_id as userid,OPL.t_start_time as logdate,rm.contact_no as mobileno,OPL.remarks as remarks,OPL.id as id,IF(OPL.extra1 is NULL,OPL.transaction_id,OPL.extra1) as orderid,coalesce(rm.retailer_name,'-') as retailername,OPL.amount as amount,OPL.status as status, CASE WHEN OPL.resp_msg is NULL THEN 'PENDING' ELSE OPL.resp_msg END as RESPONSE ,OPL.t_start_time as starttime,OPL.t_end_time as endtime from online_payment_log as OPL  join retailer_master as rm on rm.retailer_id=OPL.user_id join operator as op on op.operator_id=rm.operator_id where OPL.gateway_id=5 and date(OPL.t_start_time)>=:fromdate and date(OPL.t_start_time)<=:todate and user_agent=4", resultSetMapping = "Mapping.GetOnlineSublcoReport")
@NamedNativeQuery(name = "OnlinePaymentLog.getSublcoOnlineReportByFromdateTodateOpid", query = "select rm.operator_id as operatorid,OPL.user_agent as useragent,OPL.user_id as userid,OPL.t_start_time as logdate,rm.contact_no as mobileno,OPL.remarks as remarks,OPL.id as id,IF(OPL.extra1 is NULL,OPL.transaction_id,OPL.extra1) as orderid,coalesce(rm.retailer_name,'-') as retailername,OPL.amount as amount,OPL.status as status, CASE WHEN OPL.resp_msg is NULL THEN 'PENDING' ELSE OPL.resp_msg END as RESPONSE ,OPL.t_start_time as starttime,OPL.t_end_time as endtime from online_payment_log as OPL  join retailer_master as rm on rm.retailer_id=OPL.user_id join operator as op on op.operator_id=rm.operator_id where OPL.gateway_id=5 and date(OPL.t_start_time)>=:fromdate and date(OPL.t_start_time)<=:todate and user_agent=4 and reference_key=:operatorid", resultSetMapping = "Mapping.GetOnlineSublcoReport")
@NamedNativeQuery(name = "OnlinePaymentLog.getSublcoOnlineReportByFromTodateOpidRetailerId", query = "select rm.operator_id as operatorid,OPL.user_agent as useragent,OPL.user_id as userid,OPL.t_start_time as logdate,rm.contact_no as mobileno,OPL.remarks as remarks,OPL.id as id,IF(OPL.extra1 is NULL,OPL.transaction_id,OPL.extra1) as orderid,coalesce(rm.retailer_name,'-') as retailername,OPL.amount as amount,OPL.status as status, CASE WHEN OPL.resp_msg is NULL THEN 'PENDING' ELSE OPL.resp_msg END as RESPONSE ,OPL.t_start_time as starttime,OPL.t_end_time as endtime from online_payment_log as OPL  join retailer_master as rm on rm.retailer_id=OPL.user_id join operator as op on op.operator_id=rm.operator_id where OPL.gateway_id=5 and date(OPL.t_start_time)>=:fromdate and date(OPL.t_start_time)<=:todate and user_agent=4 and reference_key=:operatorid and OPL.user_id=:retailerid", resultSetMapping = "Mapping.GetOnlineSublcoReport")
@SqlResultSetMapping(name = "Mapping.GetOnlineSublcoReport", classes = {
		@ConstructorResult(targetClass = SublcoOnlineDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "useragent", type = String.class),
				@ColumnResult(name = "userid", type = Integer.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "mobileno", type = Long.class),
				@ColumnResult(name = "remarks", type = String.class), @ColumnResult(name = "id", type = Long.class),
				@ColumnResult(name = "orderid", type = BigDecimal.class),
				@ColumnResult(name = "retailername", type = String.class),
				@ColumnResult(name = "amount", type = BigDecimal.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "response", type = String.class),
				@ColumnResult(name = "starttime", type = String.class),
				@ColumnResult(name = "endtime", type = String.class)

		}) })

@NamedNativeQuery(name = "OnlinePaymentLog.getAllSubscriberOnlinePaymentHistoryRecep", query = "select sm.customer_name as customername,sm.mobile_no as mobileno,sa.smartcard,OPL.sub_id as userid,OPL.t_start_time as starttime,OPL.remarks as remarks,OPL.id, OPL.transaction_id as orderid,OP.operator_name as operatorname,OPL.amount as amount,OPL.status , CASE WHEN OPL.resp_msg is NULL THEN 'PENDING' ELSE OPL.resp_msg END as response ,OPL.t_end_time as endtime from subscriber_online_payment_log as OPL ,subscriber_mst as sm, subscriber_accounts as sa,operator as OP where OP.operator_id=OPL.operator_id  and sm.id=OPL.sub_id  and date(OPL.t_start_time)>=:fromdate and date(OPL.t_start_time)<=:todate and sa.status!=2 and isblock_box=0 AND (:operatorid = 0 OR OPL.operator_id = :operatorid) AND (:subid = 0 OR OPL.sub_id= :subid) and sa.sub_id=sm.id group by OPL.id", resultSetMapping = "Mapping.getsubscriberonline")
@NamedNativeQuery(name = "OnlinePaymentLog.getAllSubscriberOnlinePaymentHistory", query = "select sm.customer_name as customername,sm.mobile_no as mobileno,sa.smartcard,OPL.sub_id as userid,OPL.t_start_time as starttime,OPL.remarks as remarks,OPL.id, OPL.transaction_id as orderid,OP.operator_name as operatorname,OPL.amount as amount,OPL.status , CASE WHEN OPL.resp_msg is NULL THEN 'PENDING' ELSE OPL.resp_msg END as response ,OPL.t_end_time as endtime from subscriber_online_payment_log as OPL ,subscriber_mst as sm, subscriber_accounts as sa,operator as OP,smartcard_allocation as sal,cas_master as cm where sal.smartcard=sa.smartcard and cm.id=sal.castype and cm.isactive=1 and OP.operator_id=OPL.operator_id  and sm.id=OPL.sub_id  and  date(OPL.t_start_time)>=:fromdate and date(OPL.t_start_time)<=:todate and sa.status!=2 and isblock_box=0  AND (:operatorid = 0 OR OPL.operator_id = :operatorid) AND  (:subid = 0 OR OPL.sub_id= :subid) and sa.sub_id=sm.id group by OPL.id", resultSetMapping = "Mapping.getsubscriberonline")
@SqlResultSetMapping(name = "Mapping.getsubscriberonline", classes = {
		@ConstructorResult(targetClass = OnlinePaymentDTO.class, columns = {
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "mobileno", type = Long.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "userid", type = Integer.class),
				@ColumnResult(name = "starttime", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "id", type = Long.class),
				@ColumnResult(name = "orderid", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "amount", type = BigDecimal.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "response", type = String.class),
				@ColumnResult(name = "endtime", type = String.class)
				
		}) })




@Entity
@Data
@Table(name = "online_payment_log")
public class OnlinePaymentLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "transaction_id", nullable = false, length = 255)
	private String transactionId;

	@Column(name = "status", length = 255)
	private String status;

	@Column(name = "resp_msg", length = 255)
	private String respMsg;

	@Column(name = "error_msg", length = 255)
	private String errorMsg;

	@Column(name = "response", columnDefinition = "TEXT")
	private String response;

	@Column(name = "user_type")
	private Integer userType = 0;

	@Column(name = "user_id")
	private Integer userId = 0;

	@Column(name = "contact", columnDefinition = "MEDIUMTEXT")
	private String contact;

	@Column(name = "reference_key", columnDefinition = "TEXT")
	private String referenceKey;

	@Column(name = "amount", precision = 10, scale = 2)
	private BigDecimal amount = BigDecimal.ZERO;

	@Column(name = "t_start_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String tStartTime;

	@Column(name = "t_end_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String tEndTime;

	@Column(name = "remarks", columnDefinition = "TEXT")
	private String remarks;

	@Column(name = "user_agent", columnDefinition = "TEXT")
	private String userAgent;

	@Column(name = "extra1", length = 255)
	private String extra1;

	@Column(name = "extra2", length = 255)
	private String extra2;

	@Column(name = "gateway_id")
	private Long gatewayId = 0l;

	@Column(name = "lco_wallet_updated", columnDefinition = "TINYINT")
	private Boolean lcoWalletUpdated = false;

	@Column(name = "flag", columnDefinition = "TINYINT")
	private Boolean flag = false;

}
