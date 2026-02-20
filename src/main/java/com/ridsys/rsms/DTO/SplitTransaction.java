package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SplitTransaction {
	@JsonProperty("amount")
	private BigDecimal amount;

	@JsonProperty("service_charge")
	private Double serviceCharge;

	@JsonProperty("service_tax")
	private Double serviceTax;

	@JsonProperty("split_payout_percentage")
	private Double splitPayoutPercentage;

	@JsonProperty("label")
	private String label;

	@JsonProperty("split_payout_id")
	private String splitPayoutId;

}
