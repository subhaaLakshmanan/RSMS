package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SplitPayout {

	
	@JsonProperty("split_payout_id")
	private String splitPayoutId;
	
	@JsonProperty("payout_date")
	private String payoutDate;
	
	@JsonProperty("account_number")
	private Long accountNumber;
	
		
	@JsonProperty("account_label")
	private String accountLabel;

	@JsonProperty("bank_name")
	private String bankName;
	
	@JsonProperty("paid_out")
	private Boolean paidOut;
		
	@JsonProperty("payout_amount")
	private BigDecimal payoutAmount;
	
	@JsonProperty("bank_transaction_id")
	private String bankTransactionId;
	
		
}
