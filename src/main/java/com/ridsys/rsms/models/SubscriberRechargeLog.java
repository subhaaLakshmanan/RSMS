package com.ridsys.rsms.models;

import java.math.BigDecimal;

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

}
