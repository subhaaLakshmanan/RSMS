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
		public PackageInformation(int channelid, int productid,String channelname) {
			super();
			this.channelname = channelname;
			this.channelid = channelid;
			this.productid = productid;
		}
	    
	    
}
