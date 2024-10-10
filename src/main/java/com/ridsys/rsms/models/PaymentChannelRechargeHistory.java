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
@Table(name="payment_channel_recharge_history")
public class PaymentChannelRechargeHistory {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "service_id")
    private int serviceId;

    @Column(name = "payment_channel_id", nullable = false)
    private Long paymentChannelId;

    @Column(name = "lco_id")
    private int lcoId;

    @Column(name = "old_balance", precision = 10, scale = 2)
    private BigDecimal oldBalance;

    @Column(name = "recharge_amount", precision = 10, scale = 2)
    private BigDecimal rechargeAmount;

    @Column(name = "new_balance", precision = 10, scale = 2)
    private BigDecimal newBalance;

    @Column(name = "recharge_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String rechargeDate;

    @Column(name = "expiry_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String expiryDate;

    @Column(name = "user_agent")
    private int userAgent;

    @Column(name = "transaction_id")
    private String transactionId;

    @Column(name = "remarks1")
    private String remarks1;

    @Column(name = "channel_id")
    private int channelId;

	public PaymentChannelRechargeHistory(int serviceId, Long paymentChannelId, int lcoId, BigDecimal oldBalance,
			BigDecimal rechargeAmount, BigDecimal newBalance, String rechargeDate, String expiryDate, int userAgent,int channelId,
			String transactionId, String remarks1) {
		super();
		this.serviceId = serviceId;
		this.paymentChannelId = paymentChannelId;
		this.lcoId = lcoId;
		this.oldBalance = oldBalance;
		this.rechargeAmount = rechargeAmount;
		this.newBalance = newBalance;
		this.rechargeDate = rechargeDate;
		this.expiryDate = expiryDate;
		this.userAgent = userAgent;
		this.transactionId = transactionId;
		this.remarks1 = remarks1;
		this.channelId = channelId;
	}
    
       
    
}
