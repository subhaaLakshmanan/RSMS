package com.ridsys.rsms.DTO;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class RemainingCardBalanceCalculation {
	private int remainingDays;
	private List<PackageInformation> mso;
	private List<PackageInformation> lco;
	private double customerpayrate;
	private double customerpaytax;
	private double sublcoamount;
	private double lcodeductamount;
	private double customerpayamount;
	private double msoamount;
	private List<PackageInformation> packinfo;
	private String productlist;
	private double withoutbaseamount;
	private int days;
	private double balance;
	private double rechargeamount;
	private double monthlyrental;
	private double dayperview;
	private double lastrechargeamount;
	private String lastrechargedate;
	private List<PackageInformation> removepackageinfo;
	private String removeproductlist;
	private double totalrefundtolco;
	private double cardoldbalance;
	private String ip;
	private double totalamountrecharge;
	private String remarks;
	private Integer suspendflag;
	private Integer suspendedby;
	private int resumeby;
	private String lastupdateddate;
	private double basepackcustomeramount;
	private double discountcustomeramount;
	private double mrpcustomeramount;
	private double lcocommissionamount;
	private String expirydate;
	private List<PackageInformation> sublcoIncomes;
	private String ProductListLog;
	private List<PackageInformation> logpackinfo;
	private double olddayperview;
	private String oldexpirydate;
	private double billbalance;
	

	
	
}
