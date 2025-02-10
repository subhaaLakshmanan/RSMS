package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;
import lombok.Data;

@Data
public class SmartcardPackageDTO {

	private int packageid;
	private String expirydate;
	private String productname;
	private int type;
	private String producttype;
	private int casproductid;
	private BigDecimal customeramount;
	private BigDecimal lcoamount;
	private int referenceid;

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

	public SmartcardPackageDTO(int packageid, String productname, int casproductid, BigDecimal customeramount,
			BigDecimal lcoamount, int referenceid, int type, String producttype) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.casproductid = casproductid;
		this.customeramount = customeramount;
		this.lcoamount = lcoamount;
		this.referenceid = referenceid;
		this.type = type;
		this.producttype = producttype;
	}

}
