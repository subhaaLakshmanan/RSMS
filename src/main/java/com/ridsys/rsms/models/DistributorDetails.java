package com.ridsys.rsms.models;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DistributorDetails {
	private BigDecimal disamount;
	private BigDecimal disoldbalance;
	private BigDecimal disnewbalance;
	public DistributorDetails(BigDecimal disamount, BigDecimal disoldbalance, BigDecimal disnewbalance) {
		super();
		this.disamount = disamount;
		this.disoldbalance = disoldbalance;
		this.disnewbalance = disnewbalance;
	}
	

}
