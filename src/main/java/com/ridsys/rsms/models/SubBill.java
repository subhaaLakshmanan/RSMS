package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class SubBill {
	private String smartcard;
	private double basic_price;
	private double tax;
	private double customer_amount;
	private double base;
	private double addon;
	private double alacarte;
}
