package com.ridsys.rsms.responce;

import java.math.BigDecimal;

import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
public class RechargeLogHistoryResponse {

	private BigDecimal openingbalance;
	private BigDecimal closingbalance;
	private BigDecimal totalcredit;
	private BigDecimal totaldebit;
}
