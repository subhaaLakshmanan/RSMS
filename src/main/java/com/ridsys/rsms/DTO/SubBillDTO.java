package com.ridsys.rsms.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubBillDTO {
	private String smartcard;
	private double basic_price;
	private double tax;
	private double customer_amount;
	private double base;
	private double addon;
	private double alacarte;

}
