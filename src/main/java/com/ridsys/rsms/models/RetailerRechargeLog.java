package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;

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

@NamedNativeQuery(name = "RetailerRechargeLog.getSublcoDetails", query = "select customer_amt as sublcoamount,old_balance as sublcooldbalance,new_balance as sublconewbalance from retailer_recharge_log where smartcard=:smartcard and days=:days and  log_date BETWEEN DATE_SUB(:date, INTERVAL 10 SECOND) AND DATE_ADD(:date, INTERVAL 20 SECOND) and product_type=:producttype and product_id=:packageid", resultSetMapping = "Mapping.GetSubLocDetails")
@SqlResultSetMapping(name = "Mapping.GetSubLocDetails", classes = {
		@ConstructorResult(targetClass = SublcoDetails.class, columns = {
				@ColumnResult(name = "sublcoamount", type = BigDecimal.class),
				@ColumnResult(name = "sublcooldbalance", type = BigDecimal.class),
				@ColumnResult(name = "sublconewbalance", type = BigDecimal.class),

		}) })

@NamedNativeQuery(name = "RetailerRechargeLog.sublcoofflinepayment", query = "SELECT rl.retailer_id as retailerid, UPPER(rm.retailer_name) AS retailername,rm.operator_id as operatorid, op.operator_name operatorname, SUM(rl.lco_amount) AS lcoamount, DATE_FORMAT(rl.log_date, '%d-%m-%Y %h:%i:%s') AS transactiondate, rm.contact_no as contact, coalesce(rl.transaction_remark,'-') as transactionremarks,rl.old_balance as oldbalance,rl.new_balance as newbalance,rl.transaction_group_type as transactiongrouptype,'' as tgroupname FROM retailer_recharge_log AS rl, retailer_master AS rm, operator AS op WHERE DATE(rl.log_date) >=:fromdate AND DATE(rl.log_date) <=:todate AND payment_mode = 4 AND (:lcoid=0 or rl.lco_id =:lcoid ) and (:retailerid=0 or rl.retailer_id=:retailerid) AND rm.operator_id = op.operator_id and rl.retailer_id =rm.retailer_id GROUP BY rl.retailer_id", resultSetMapping = "Mapping.subofflinerecharge")
@NamedNativeQuery(name = "RetailerRechargeLog.sublcoWalletShartereportByFrToDateOpid", query = "SELECT rl.retailer_id as retailerid, UPPER(rm.retailer_name) AS retailername,rm.operator_id as operatorid, op.operator_name operatorname, SUM(rl.lco_amount) AS lcoamount, DATE_FORMAT(rl.log_date, '%d-%m-%Y %h:%i:%s') AS transactiondate, rm.contact_no as contact, coalesce(rl.transaction_remark,'-') as transactionremarks,rl.old_balance as oldbalance,rl.new_balance as newbalance,rl.transaction_group_type as transactiongrouptype,'' as tgroupname FROM retailer_recharge_log AS rl, retailer_master AS rm, operator AS op WHERE DATE(rl.log_date) >=:fromdate AND DATE(rl.log_date) <=:todate AND payment_mode = 4 AND rl.lco_id =:lcoid AND rm.operator_id = op.operator_id and rl.retailer_id =rm.retailer_id and rl.transaction_group_type in(1,6) group by rl.retailer_id", resultSetMapping = "Mapping.subofflinerecharge")
@SqlResultSetMapping(name = "Mapping.subofflinerecharge", classes = {
		@ConstructorResult(targetClass = OfflinePaymentSublcoDTO.class, columns = {
				@ColumnResult(name = "retailerid", type = Integer.class),
				@ColumnResult(name = "retailername", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "transactiondate", type = String.class),
				@ColumnResult(name = "contact", type = String.class),
				@ColumnResult(name = "transactionremarks", type = String.class),
				@ColumnResult(name = "oldbalance", type = BigDecimal.class),
				@ColumnResult(name = "newbalance", type = BigDecimal.class),
				@ColumnResult(name = "transactiongrouptype", type = Integer.class),
				@ColumnResult(name = "tgroupname", type = String.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "retailer_recharge_log")
public class RetailerRechargeLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "lco_id", nullable = false)
	private int lcoid;
	@Column(name = "retailer_id", nullable = false)
	private int retailerid;
	private String smartcard;
	@Column(name = "old_balance")
	private double oldBalance = 0.00;

	@Column(name = "product_id")
	private int productid = 0;

	@Column(name = "product_name")
	private String productname;

	@Column(name = "product_type")
	private int producttype = 0;

	private int days = 0;

	@Column(name = "customer_amt")
	private double customeramt = 0.00;

	@Column(name = "cas_response")
	private String casresponse;
	@Column(name = "is_active")
	private boolean isactive = true;
	private String remarks;
	@Column(name = "transaction_remark")
	private String transactionremark;
	@Column(name = "transaction_type")
	private int transactiontype = 0;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "expiry_date")
	private String expirydate;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "log_date")
	private String logdate;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "update_date")
	private String updatedate;
	private int status = 0;

	@Column(name = "box_id")
	private String boxid;
	@Column(name = "extra1")
	private String extra1;

	@Column(name = "tax")
	private double tax = 0.00;

	@Column(name = "extra2")
	private String extra2;

	@Column(name = "mrp")
	private double mrp = 0.00;

	@Column(name = "lco_commission")
	private double lcocommission = 0.00;

	@Column(name = "lco_amount")
	private double lcoamount = 0.00;

	@Column(name = "new_balance")
	private double newbalance = 0.00;

	private int castype = 0;

	@Column(name = "payment_mode")
	private int payment_mode = 0;
	@Column(name = "transaction_group_type")
	private int transactiongrouptype = 0;

	@Column(name = "is_refund")
	private boolean isrefund = false;

	@Column(name = "transaction_id", unique = true)
	private String transactionid;

	public RetailerRechargeLog(int payment_mode, int transactiongrouptype, String remarks, String transactionremark,
			String extra1, int lcoid, int retailerid, double lcoamount, double oldBalance, double newbalance,
			String logdate, int status) {
		super();
		this.lcoid = lcoid;
		this.retailerid = retailerid;
		this.oldBalance = oldBalance;
		this.remarks = remarks;
		this.transactionremark = transactionremark;
		this.logdate = logdate;
		this.extra1 = extra1;
		this.lcoamount = lcoamount;
		this.newbalance = newbalance;
		this.payment_mode = payment_mode;
		this.transactiongrouptype = transactiongrouptype;
		this.status = status;

	}

	public RetailerRechargeLog(int transactiongrouptype, int retailerid, int transactiontype, double lcoamount,
			int lcoid, double oldBalance, double newbalance, String transactionremark, String remarks,
			String transactionid, double customeramt, String logdate) {
		super();
		this.retailerid = retailerid;
		this.oldBalance = oldBalance;
		this.customeramt = customeramt;
		this.remarks = remarks;
		this.transactionremark = transactionremark;
		this.transactiontype = transactiontype;
		this.logdate = logdate;
		this.lcoamount = lcoamount;
		this.newbalance = newbalance;
		this.transactiongrouptype = transactiongrouptype;
		this.transactionid = transactionid;
		this.lcoid = lcoid;
		this.customeramt = customeramt;
	}

}
