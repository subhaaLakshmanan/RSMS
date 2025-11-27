package com.ridsys.rsms.models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.SubscriberRechargeLogDTO;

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

@NamedNativeQuery(name = "SubscriberRechargeLog.getUserRechargeRecep", query = "SELECT sm.operator_id as operatorid, op.operator_name as operatorname, u.mobile_no AS mobileno,CASE WHEN srl.lco_amount = 0 THEN 'Bank Account' ELSE 'Wallet'  END sas mode, srl.sub_id as subid, srl.smartcard as smartcard, srl.product_name as packagename, srl.days as days, srl.customer_amt as customeramount, srl.lco_commission as lcocommission, srl.mso_commission as msoamount, srl.extra2 as userid, srl.log_date as logdate, srl.extra1 as action, srl.expiry_date as expirydate, sm.customer_name as customername FROM subscriber_recharge_log AS srl, subscriber_mst AS sm, cas_master AS cm, smartcard_allocation AS sa, user AS u, operator AS op WHERE op.operator_id = sa.operator_id AND u.id = srl.extra2 AND cm.id = sa.castype AND cm.isactive = 1 AND sa.smartcard = srl.smartcard AND sm.id = srl.sub_id AND (:userid=0 or srl.extra2 =:userid) AND DATE(srl.log_date) >=:fromdate AND DATE(srl.log_date) <=:todate AND srl.status =:useragent AND srl.transaction_id IS NOT NULL", resultSetMapping = "Mapping.userrechargedetails")
@NamedNativeQuery(name = "SubscriberRechargeLog.getUserRecharge", query = "SELECT sm.operator_id as operatorid, op.operator_name as operatorname, u.mobile_no AS mobileno,CASE WHEN srl.lco_amount = 0 THEN 'Bank Account' ELSE 'Wallet' END as mode, srl.sub_id as subid, srl.smartcard as smartcard, srl.product_name as packagename, srl.days as days, srl.customer_amt as customeramount, srl.lco_commission as lcocommission, srl.mso_commission as msoamount, srl.extra2 as userid, srl.log_date as logdate, srl.extra1 as action, srl.expiry_date as expirydate, sm.customer_name as customername FROM subscriber_recharge_log AS srl JOIN subscriber_mst AS sm ON sm.id = srl.sub_id JOIN user AS u ON u.id = srl.extra2 JOIN operator AS op ON sm.operator_id = op.operator_id WHERE  (:userid=0 or srl.extra2 =:userid)  AND DATE(srl.log_date) >=:fromdate AND DATE(srl.log_date) <=:todate AND srl.status =:useragent AND srl.transaction_id IS NOT NULL", resultSetMapping = "Mapping.userrechargedetails")
@SqlResultSetMapping(name = "Mapping.userrechargedetails", classes = {
		@ConstructorResult(targetClass = SubscriberRechargeLogDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "mode", type = String.class), @ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = BigDecimal.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "userid", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "action", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "customername", type = String.class), }) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "subscriber_recharge_log")
public class SubscriberRechargeLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "sub_id")
	private Integer subId = 0;

	@Column(name = "lco_id")
	private Integer lcoId = 0;

	@Column(name = "smartcard", length = 25)
	private String smartcard;

	@Column(name = "product_id")
	private Integer productId = 0;

	@Column(name = "product_name", length = 255)
	private String productName;

	@Column(name = "product_type")
	private Integer productType = 0;

	@Column(name = "days")
	private Integer days = 0;

	@Column(name = "customer_amt")
	private double customerAmt = 0.00;

	@Column(name = "cas_response", columnDefinition = "TEXT")
	private String casResponse;

	@Column(name = "is_active")
	private Boolean isActive = true;

	@Column(name = "remarks", length = 200)
	private String remarks;

	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logDate;

	@Column(name = "update_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updateDate;

	@Column(name = "status")
	private Integer status = 0;

	@Column(name = "box_id", columnDefinition = "TEXT")
	private String boxId;

	@Column(name = "mrp")
	private double mrp = 0.00;

	@Column(name = "tax")
	private double tax = 0.00;

	@Column(name = "lco_commission")
	private double lcoCommission = 0.00;

	@Column(name = "lco_amount")
	private double lcoAmount = 0.00;

	@Column(name = "old_balance")
	private double oldBalance = 0.00;

	@Column(name = "new_balance")
	private double newBalance = 0.00;

	@Column(name = "extra1", columnDefinition = "TEXT")
	private String extra1;

	@Column(name = "extra2", columnDefinition = "TEXT")
	private String extra2;

	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expiryDate;

	@Column(name = "castype")
	private Integer castype = 0;

	@Column(name = "transaction_group_type")
	private Integer transactionGroupType = 0;

	@Column(name = "mso_commission")
	private double msoCommission = 0.00;

	@Column(name = "transaction_id")
	private String transactionid;

	public SubscriberRechargeLog(Integer subId, double customerAmt, Integer transactionGroupType, String remarks,
			String extra1, Integer lcoId, double oldBalance, double newBalance, String logDate) {
		super();

		this.subId = subId;
		this.customerAmt = customerAmt;
		this.remarks = remarks;
		this.logDate = logDate;
		this.oldBalance = oldBalance;
		this.newBalance = newBalance;
		this.extra1 = extra1;
		this.transactionGroupType = transactionGroupType;
		this.lcoId = lcoId;
	}

}
