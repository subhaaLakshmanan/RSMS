package com.ridsys.rsms.DTO;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.ColumnResult;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PackageMasterDTO {
	private int id;
	private int packageid;
	private String productname;
	private String smartcard;
	private String expirydate;
	private int casproductid;
	private String ptype;
	private int type;
	private BigDecimal rate;
	private double tax;
	private BigDecimal customeramount;
	private double lcocommission;
	private boolean ispercentage;
	private int referenceid;
	private boolean isrecurring;
	private double lcoamount;
	private String slapdate;
	private double refundproductrate;
	private String validdate;
	private int count;
	private double packagerate;
	private int orderid;
	private String casname;
	private String operatorlist;
	private int noofdays;
	private int castype;
	private String expirystatus;
	private BigDecimal sublcocommission;
	

	public PackageMasterDTO(int packageid, int referenceid, String expirydate, boolean isrecurring, String productname,
			BigDecimal customeramount, int type, String ptype, int casproductid, BigDecimal rate, double lcocommission,
			double tax, double lcoamount) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.expirydate = expirydate;
		this.casproductid = casproductid;
		this.ptype = ptype;
		this.type = type;
		this.tax = tax;
		this.customeramount = customeramount;
		this.lcocommission = lcocommission;
		this.referenceid = referenceid;
		this.isrecurring = isrecurring;
		this.lcoamount = lcoamount;
	}

//	public PackageMasterDTO(int casproductid) {
//		super();
//		this.casproductid = casproductid;
//	}
	public PackageMasterDTO(int packageid, int count, String productname) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.count = count;
	}

	public PackageMasterDTO(int id, String productname, double packagerate, int orderid, int casproductid) {
		super();
		this.id = id;
		this.productname = productname;
		this.casproductid = casproductid;
		this.packagerate = packagerate;
		this.orderid = orderid;
	}

	public PackageMasterDTO(String productname, int packageid, String casname, int casproductid) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.casname = casname;
		this.casproductid = casproductid;
	}

	public PackageMasterDTO(int packageid, String productname, int orderid) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.orderid = orderid;
	}

	public PackageMasterDTO(String operatorlist) {
		super();
		this.operatorlist = operatorlist;
	}

	public PackageMasterDTO(int id, int referenceid, String productname, int casproductid, int type, String ptype,
			int days) {
		super();
		this.id = id;
		this.productname = productname;
		this.referenceid = referenceid;
		this.type = type;
		this.casproductid = casproductid;
		this.ptype = ptype;
		this.noofdays = days;
	}

	public PackageMasterDTO(int casproductid, int packageid, String smartcard, String expirydate) {
		super();
		this.packageid = packageid;
		this.smartcard = smartcard;
		this.expirydate = expirydate;
		this.casproductid = casproductid;
	}

	public PackageMasterDTO(String productname, int referenceid, int casproductid, String smartcard, String expirydate,
			int packageid) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.smartcard = smartcard;
		this.expirydate = expirydate;
		this.casproductid = casproductid;
		this.referenceid = referenceid;
	}

	public PackageMasterDTO(int packageid, String productname, int casproductid, int type, BigDecimal rate, double tax,
			BigDecimal customeramount, double lcocommission, boolean ispercentage, int referenceid) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.casproductid = casproductid;
		this.type = type;
		this.rate = rate;
		this.tax = tax;
		this.customeramount = customeramount;
		this.lcocommission = lcocommission;
		this.ispercentage = ispercentage;
		this.referenceid = referenceid;
	}

	
		
	
}
