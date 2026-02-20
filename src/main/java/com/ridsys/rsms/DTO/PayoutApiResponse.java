package com.ridsys.rsms.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PayoutApiResponse {
	@JsonProperty("status")
    private String status;

	@JsonProperty("payouts_history_data")
    private List<Payout> payoutsHistoryData;
}
