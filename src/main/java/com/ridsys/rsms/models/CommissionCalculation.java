package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class CommissionCalculation {
private double tax;
private double tax_amount;
private double mso_amount;
private double customer_amount;
private double commission_amount;

}
