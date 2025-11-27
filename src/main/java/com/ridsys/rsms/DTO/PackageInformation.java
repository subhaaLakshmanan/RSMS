package com.ridsys.rsms.DTO;

import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PackageInformation {

	private int id;
	private int producttype;
	private int packageid;
	private int casproductid;
	private int referenceid;
	private String productname;
	private BigDecimal rate;
	private double tax;
	private double lcocommission;
	private BigDecimal msoamount;
	private BigDecimal customeramount;
	private int days;
	private int rechargetype;
	private String base;
	private String addon;
	private String alacarte;
	private String producttypename;
	private String expirydate;
	private int useragent;
	private int retailerid;
	private double sublcocommission;
	private int status;
	private String remarks;
	private String channelname;
	private int channelid;
	private int productid;
	private boolean ispercentage;
	private double lcoamount;
	private double refundproductrate;
	private double sublcorate;
	private boolean calendarrecharge = false;
	private BigDecimal lcocommissions;
	private String matchingType;
	private String statusdisplay;

	public PackageInformation(int channelid, int productid, String channelname, String matchingType,
			String statusdisplay) {
		super();
		this.channelname = channelname;
		this.channelid = channelid;
		this.productid = productid;
		this.matchingType = matchingType;
		this.statusdisplay = statusdisplay;
	}

	public PackageInformation(int packageid, String productname, int casproductid, BigDecimal msoamount,
			int producttype, BigDecimal rate, double tax, BigDecimal customeramount, double lcocommission,
			boolean ispercentage, int referenceid, int days, boolean calendarrecharge) {
		super();

//			System.out.println("customeramount:"+customeramount+"productname:"+productname+"lcocommission:"+lcocommission);
		this.packageid = packageid;
		this.productname = productname;
		this.casproductid = casproductid;
		this.msoamount = msoamount;
		this.producttype = producttype;
		this.rate = rate;
		this.tax = tax;
		this.customeramount = customeramount;
		this.lcocommission = lcocommission;
		this.ispercentage = ispercentage;
		this.referenceid = referenceid;
		this.days = days;
		this.calendarrecharge = calendarrecharge;

	}

	public PackageInformation(String productname, int packageid, BigDecimal msoamount, double tax, BigDecimal rate,
			double lcocommission, int casproductid, int referenceid, BigDecimal customeramount, int type,
			String producttypename, boolean calendarrecharge) {
		super();
//			System.out.println("lcocommission************"+lcocommission);
		this.packageid = packageid;
		this.productname = productname;
		this.referenceid = referenceid;
		this.rate = rate;
		this.casproductid = casproductid;
		this.tax = tax;
		this.lcocommission = lcocommission;
		this.msoamount = msoamount;
		this.customeramount = customeramount;
		this.producttype = type;
		this.producttypename = producttypename;
		this.calendarrecharge = calendarrecharge;

	}

	public PackageInformation(String base, String addon, String alacarte) {
		super();
		this.base = base;
		this.addon = addon;
		this.alacarte = alacarte;
	}

	public PackageInformation(int packageid, int producttype, String productname, BigDecimal msoamount, BigDecimal rate,
			double tax, BigDecimal customeramount, BigDecimal lcocommissions, int referenceid, int useragent,
			int retailerid, String producttypename) {
		super();
		this.packageid = packageid;
		this.producttype = producttype;
		this.productname = productname;
		this.msoamount = msoamount;
		this.rate = rate;
		this.tax = tax;
		this.customeramount = customeramount;
		this.lcocommissions = lcocommissions;
		this.referenceid = referenceid;
		this.useragent = useragent;
		this.retailerid = retailerid;
		this.producttypename = producttypename;
	}

	public PackageInformation(String productname, int packageid, int casproductid, BigDecimal customeramount,
			double lcoamount, BigDecimal msoamount, int referenceid, int producttype, String producttypename, int days,
			String expirydate, double refundproductrate) {
		super();
//			System.out.println("priductname:"+productname);
		this.packageid = packageid;
		this.producttype = producttype;
		this.casproductid = casproductid;
		this.referenceid = referenceid;
		this.productname = productname;
		this.msoamount = msoamount;
		this.customeramount = customeramount;
		this.lcoamount = lcoamount;
		this.producttypename = producttypename;
		this.days = days;
		this.expirydate = expirydate;
		this.refundproductrate = msoamount.doubleValue();// mso amount value is refund amount
	}

	public PackageInformation(double sublcorate, int packageid, int producttype, String productname, int casproductid,
			BigDecimal msoamount, BigDecimal customeramount, double tax, int referenceid, int days) {
		super();
		this.packageid = packageid;
		this.producttype = producttype;
		this.sublcorate = sublcorate;
		this.productname = productname;
		this.msoamount = msoamount;
		this.casproductid = casproductid;
		this.customeramount = customeramount;
		this.tax = tax;
		this.referenceid = referenceid;
		this.days = days;
	}

	public PackageInformation(int referenceid, int casproductid, BigDecimal msoamount) {
		super();
		this.referenceid = referenceid;
		this.casproductid = casproductid;
		this.msoamount = msoamount;
	}

	public PackageInformation(int id, int type, String productname, int casproductid, BigDecimal rate, double tax,
			BigDecimal customeramount, double lcocommission, double sublcocommission, boolean ispercentage,
			int referenceid) {
		super();
		this.id = id;
		this.productname = productname;
		this.casproductid = casproductid;
		this.producttype = type;
		this.rate = rate;
		this.tax = tax;
		this.customeramount = customeramount;
		this.lcocommission = lcocommission;
		this.ispercentage = ispercentage;
		this.referenceid = referenceid;
		this.sublcocommission = sublcocommission;
	}

	public PackageInformation(double sublcorate, int packageid, int producttype, String productname, int casproductid,
			BigDecimal msoamount, double lcocommission, BigDecimal rate, BigDecimal customeramount, double tax,
			int referenceid, boolean calendarrecharge, int days) {
		super();
		this.producttype = producttype;
		this.packageid = packageid;
		this.casproductid = casproductid;
		this.referenceid = referenceid;
		this.productname = productname;
		this.rate = rate;
		this.tax = tax;
		this.lcocommission = lcocommission;
		this.msoamount = msoamount;
		this.customeramount = customeramount;
		this.sublcorate = sublcorate;
		this.calendarrecharge = calendarrecharge;
		this.days = days;
	}

}
