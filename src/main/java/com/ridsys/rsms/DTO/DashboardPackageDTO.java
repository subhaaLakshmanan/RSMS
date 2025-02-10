package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class DashboardPackageDTO {
		
	private int referenceid;
	private String productname;
	private double rate;
	private int casproductid;
	private String casname;
	private int packageid;
	public DashboardPackageDTO(int referenceid, String productname, double rate, int casproductid, String casname,int packageid) {
		super();
		this.referenceid = referenceid;
		this.productname = productname;
		this.rate = rate;
		this.casproductid = casproductid;
		this.casname = casname;
		this.packageid=packageid;
	}
	
	
	
}
