package com.ridsys.rsms.DTO;

import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.ColumnResult;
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
	    private double rate;
	    private double tax;
	    private double lcocommission;
	    private double msoamount;
	    private double customeramount;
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
	    
	    
		public PackageInformation(int channelid, int productid,String channelname) {
			super();
			this.channelname = channelname;
			this.channelid = channelid;
			this.productid = productid;
		}
		public PackageInformation(int id,String productname,int casproductid,double msoamount,int producttype,double rate,double tax,double customeramount,double lcocommission,boolean ispercentage,int referenceid) {
			super();
			this.id = id;
			this.productname = productname;
			this.casproductid = casproductid;
			this.msoamount=msoamount;
			this.producttype = producttype;
			this.rate = rate;
			this.tax = tax;
			this.customeramount = customeramount;
			this.lcocommission = lcocommission;
			this.ispercentage = ispercentage;
			this.referenceid = referenceid;
		}
		
		
		public PackageInformation(String productname,int id, double msoamount, double tax,double rate,double lcocommission, int casproductid,  int referenceid, 
				 double customeramount,int type,String ptype) {
			super();
			this.id = id;
			this.productname = productname;
			this.referenceid = referenceid;
			this.rate = rate;
			this.casproductid = casproductid;
			this.tax = tax;
			this.lcocommission = lcocommission;
			this.msoamount = msoamount;
			this.customeramount = customeramount;
			this.producttype=type;
			this.producttypename=ptype;
			
		}
		public PackageInformation(String base, String addon, String alacarte) {
			super();
			this.base = base;
			this.addon = addon;
			this.alacarte = alacarte;
		}
		public PackageInformation(int id,int producttype,String productname,double msoamount,double rate,double tax,double customeramount,double lcocommission,int referenceid,int useragent,int retailerid,String producttypename) {
			super();
			this.id = id;
			this.producttype = producttype;
			this.productname = productname;
			this.msoamount=msoamount;
			this.rate = rate;
			this.tax = tax;
			this.customeramount = customeramount;
			this.lcocommission = lcocommission;
			this.referenceid = referenceid;
			this.useragent=useragent;
			this.retailerid=retailerid;
			this.producttypename=producttypename;
		}
		
		
		public PackageInformation(String productname,int id,int casproductid,double customeramount, double lcoamount,double msoamount,int referenceid, int producttype,  String producttypename,int days
				 ) {
			super();
			System.out.println("priductname:"+productname);
			this.id = id;
			this.producttype = producttype;
			this.casproductid = casproductid;
			this.referenceid = referenceid;
			this.productname = productname;
			this.msoamount = msoamount;
			this.customeramount = customeramount;
			this.lcoamount = lcoamount;
			this.producttypename=producttypename;
			this.days=days;
		}
				
		public PackageInformation(double sublcorate,int id,int producttype,String productname,int casproductid,double msoamount,double customeramount,double tax,int referenceid) {
			super();
			this.id = id;
			this.producttype = producttype;
			this.sublcorate = sublcorate;
			this.productname = productname;
			this.msoamount = msoamount;
			this.casproductid = casproductid;
			this.customeramount = customeramount;
			this.tax=tax;
			this.referenceid = referenceid;
		}
		
}
