package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class AmountCalculationByPlan {
private double amount;
private int days;
private int viewabledays;
private double dayperview;
private int emidays;
}
