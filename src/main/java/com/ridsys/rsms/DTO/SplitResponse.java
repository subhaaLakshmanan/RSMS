package com.ridsys.rsms.DTO;

import java.util.List;

import lombok.Data;

@Data
public class SplitResponse {
	private List<LcoPayoutResult> splitPayout;
    private List<LcoPayoutResult> splitTransaction;
}
