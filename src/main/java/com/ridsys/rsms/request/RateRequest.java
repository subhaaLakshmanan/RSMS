package com.ridsys.rsms.request;

import lombok.Data;

@Data
public class RateRequest {
	private double rate;
	private double customer_amount;
	private double mso_amount;
	private double tax;
	private double commission;
	private boolean ispercentage;

}
