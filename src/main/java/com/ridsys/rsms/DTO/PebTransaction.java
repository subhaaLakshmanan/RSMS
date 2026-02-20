package com.ridsys.rsms.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties
public class PebTransaction {
	@JsonProperty("peb_transaction_id")
	private String pebTransactionId;

	@JsonProperty("amount")
	private Double Amount;

	@JsonProperty("peb_service_charge")
	private Double pebServiceCharge;

	@JsonProperty("peb_service_tax")
	private Double pebServiceTax;

	@JsonProperty("peb_settlement_amount")
	private Double pebSettlementAmount;

	@JsonProperty("transaction_type")
	private String transactionType;

	@JsonProperty("split_transactions")
	private List<SplitTransaction> splitTransactions;

}
