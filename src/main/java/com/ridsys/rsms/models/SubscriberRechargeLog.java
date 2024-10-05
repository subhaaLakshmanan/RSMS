package com.ridsys.rsms.models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
	private Integer subId;

	@Column(name = "lco_id")
	private Integer lcoId;

	@Column(name = "smartcard", length = 25)
	private String smartcard;

	@Column(name = "product_id")
	private Integer productId;

	@Column(name = "product_name", length = 255)
	private String productName;

	@Column(name = "product_type")
	private Integer productType;

	@Column(name = "days")
	private Integer days;

	@Column(name = "customer_amt")
	private double customerAmt;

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
	private double mrp;

	@Column(name = "tax")
	private double tax;

	@Column(name = "lco_commission")
	private double lcoCommission;

	@Column(name = "lco_amount")
	private double lcoAmount;

	@Column(name = "old_balance")
	private double oldBalance;

	@Column(name = "new_balance")
	private double newBalance;

	@Column(name = "extra1", columnDefinition = "TEXT")
	private String extra1;

	@Column(name = "extra2", columnDefinition = "TEXT")
	private String extra2;

	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expiryDate;

	@Column(name = "castype")
	private Integer castype;

	@Column(name = "transaction_group_type")
	private Integer transactionGroupType;

	@Column(name = "mso_commission")
	private double msoCommission;

}
