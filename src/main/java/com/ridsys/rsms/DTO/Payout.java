package com.ridsys.rsms.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties
public class Payout {

	@JsonProperty("paid_out")
	private Boolean paidOut;

	@JsonProperty("payout_actual_date")
	private String payoutActualDate;

	@JsonProperty("payout_amount")
	private Double payoutAmount;

		
	@JsonProperty("payout_id")
	private String payoutId;
	
//	@JsonProperty("peb_refunds")
//	private List<PebRefunds> pebRefunds;

	
	@JsonProperty("bank_name")
	private String bankName;

	@JsonProperty("account_number")
	private String accountNumber;
	
	@JsonProperty("service_charge_amount")
	private Double serviceChargeAmount;
	
	@JsonProperty("bank_transaction_id")
	private String bankTransactionId;
	
	@JsonProperty("peb_transactions")
	private List<PebTransaction> pebTransactions;

//	@JsonProperty("split_payout_id")
//	private String splitPayoutId;
//
//	@JsonProperty("payout_date")
//	private String payoutDate;
//
//	@JsonProperty("account_label")
//	private String accountLabel;

	
	@JsonProperty("split_payouts")
	private List<SplitPayout> splitPayouts;

	
}
