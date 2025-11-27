package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class BulkPackageDTO {

	private String packagename;
	private double totallcoamount;
	private double totalcustamount;
	private double lcoprice;
	private double customeramount;
	private int days;
	private int count;
//	private double total_lcoamount;
//	private double totalcustomeramount;
//	private double lcobalance;
//	private boolean amountstatus;
	
}
