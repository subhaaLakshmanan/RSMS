package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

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

	@Column(name = "productname")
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

}
