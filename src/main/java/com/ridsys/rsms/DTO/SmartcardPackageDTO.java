package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;

@Data
public class SmartcardPackageDTO {

	
	private int packageid;
	private String expirydate;
	private String productname;
	private int type;
	private String producttype;
	private int casproductid;
	public SmartcardPackageDTO(int packageid, String expirydate, String productname, int type, String producttype,
			int casproductid) {
		super();
		this.packageid = packageid;
		this.expirydate = expirydate;
		this.productname = productname;
		this.type = type;
		this.producttype = producttype;
		this.casproductid = casproductid;
	}
	
	
	
}
