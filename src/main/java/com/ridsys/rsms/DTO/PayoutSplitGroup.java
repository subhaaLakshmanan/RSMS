package com.ridsys.rsms.DTO;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class PayoutSplitGroup {
	private List<LcoPayoutResult> splitPayout = new ArrayList<>();
    private List<LcoPayoutResult> splitTransaction = new ArrayList<>();
}
