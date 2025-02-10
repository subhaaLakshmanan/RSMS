package com.ridsys.rsms.models;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class SublcoDetails {
	private BigDecimal sublcoamount;
	private BigDecimal sublcooldbalance;
	private BigDecimal sublconewbalance;
	public SublcoDetails(BigDecimal sublcoamount, BigDecimal sublcooldbalance, BigDecimal sublconewbalance) {
		super();
		this.sublcoamount = sublcoamount;
		this.sublcooldbalance = sublcooldbalance;
		this.sublconewbalance = sublconewbalance;
	}

}
