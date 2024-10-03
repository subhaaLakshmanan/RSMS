package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;

@Data
public class LcoCommissionDTO {

	private int packageid;
	private String productname;
	private double rate;
	private int productid;
	private double customeramount;
	private double msoamount;
	private double commission;
	private boolean ispercentage;
	private int producttype;
	private int lcogroupid;
	public LcoCommissionDTO(int packageid, String productname, double rate, int productid, double customeramount,
			double msoamount,double commission,boolean ispercentage,int producttype) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.rate = rate;
		this.productid = productid;
		this.customeramount = customeramount;
		this.msoamount = msoamount;
		this.commission=commission;
		this.ispercentage=ispercentage;
		this.producttype=producttype;
	}
	
	
}
