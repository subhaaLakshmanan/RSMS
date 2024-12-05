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

@Entity
@Data
@Table(name = "smartcard_bill_payment")
public class SmartcardBillPayment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "sub_id", nullable = false)
	private Integer subId = 0;

	@Column(name = "operator_id", nullable = false)
	private Integer operatorId = 0;

	@Column(name = "smartcard", length = 255)
	private String smartcard;

	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-hh HH:mm:ss")
	private String logDate;

	@Column(name = "due_date")
	@JsonFormat(pattern = "yyyy-MM-hh HH:mm:ss")
	private String dueDate;

	@Column(name = "old_balance", precision = 10, scale = 2)
	private BigDecimal oldBalance = BigDecimal.ZERO;

	@Column(name = "due_amount", precision = 10, scale = 2)
	private BigDecimal dueAmount = BigDecimal.ZERO;

	@Column(name = "paid_amount", precision = 10, scale = 2)
	private BigDecimal paidAmount = BigDecimal.ZERO;

	@Column(name = "new_balance", precision = 10, scale = 2)
	private BigDecimal newBalance = BigDecimal.ZERO;

	@Column(name = "packages", columnDefinition = "text")
	private String packages;

	@Column(name = "status")
	private Integer status;

	@Column(name = "useragent", columnDefinition = "text")
	private String useragent;

	@Column(name = "remarks", columnDefinition = "text")
	private String remarks;

	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-hh HH:mm:ss")
	private String expiryDate;

	@Column(name = "user_agent_id", nullable = false, columnDefinition = "int default 0")
	private Integer userAgentId = 0;

	@Column(name = "collection_date")
	@JsonFormat(pattern = "yyyy-MM-hh HH:mm:ss")
	private String collectionDate;

}
