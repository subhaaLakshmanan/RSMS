package com.ridsys.rsms.models;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "subscriber_online_payment_log")
public class SubscriberOnlinePaymentLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "transaction_id", nullable = false, length = 255)
	private String transactionId;

	@Column(name = "status", length = 255)
	private String status;

	@Column(name = "resp_msg", length = 255)
	private String respMsg;

	@Column(name = "response", columnDefinition = "TEXT")
	private String response;

	@Column(name = "user_type")
	private Integer userType = 0;

	@Column(name = "sub_id")
	private Integer subid = 0;

	@Column(name = "contact", columnDefinition = "MEDIUMTEXT")
	private String contact;

	private String smartcard;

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

	@Column(name = "operator_id")
	private Integer operatorid = 0;
	@Column(name = "gateway_id")
	private Long gatewayId = 0l;

	@Column(name = "cas_response", columnDefinition = "TEXT")
	private String casresponse;

	@Column(name = "mso_commission", precision = 10, scale = 2)
	private BigDecimal msocommission = BigDecimal.ZERO;
	@Column(name = "lco_commission", precision = 10, scale = 2)
	private BigDecimal lcocommission = BigDecimal.ZERO;

	public SubscriberOnlinePaymentLog(BigDecimal amount, int subid, Integer operatorid, String status, String contact,
			Integer userType, String smartcard, String remarks, String userAgent, String transactionId, Long gatewayId,
			String tStartTime) {
		super();
		this.transactionId = transactionId;
		this.status = status;
		this.userType = userType;
		this.smartcard = smartcard;
		this.amount = amount;
		this.tStartTime = tStartTime;
		this.userAgent = userAgent;
		this.operatorid = operatorid;
		this.gatewayId = gatewayId;
		this.subid = subid;
		this.contact = contact;
		this.remarks = remarks;
	}

}
