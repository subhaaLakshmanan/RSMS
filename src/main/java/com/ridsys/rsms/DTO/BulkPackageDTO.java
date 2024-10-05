package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class BulkPackageDTO {

	private String packagename;
	private double lcoamount;
	private double mrp;
	private double lcocommission;
	private double customeramount;
	private int days;
	private int count;
	private double totallcoamount;
	private double totalcustomeramount;
	private double lcobalance;
	private boolean amountstatus;
	
}
