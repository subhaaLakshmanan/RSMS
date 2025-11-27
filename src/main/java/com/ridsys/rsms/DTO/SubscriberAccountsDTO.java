package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubscriberAccountsDTO {

	private String smartcard;
	private String boxid;
	private int subid;
	private String mobile;
	private String address;
	private String cusname;
	private String lcocontact;
	private String opname;
	private int castype;
	private int opid;
	private int status;
	private int lcogroupid;
	private double billbalance;
	private int packageId; // Field specific to one query
	private String updatedDate; // Field specific to one query
	private String expiryDate; // Field specific to one query
	private Boolean isBlockBox; // Field specific to one query
	private String casName; // Field specific to one query
	private String casformid;
	private int id;
	private int customerno;
	private String customerid;
	private long hybridid;

		
	
	public SubscriberAccountsDTO(int opid,int subid, String cusname,int castype,String lcocontact,String opname,String address,int status,  String mobile,
			String smartcard, String boxid, int lcogroupid,double billbalance,int packageId,String updatedDate,String expiryDate,boolean isBlockBox,String casName,int customerno,String customerid) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.subid = subid;
		this.mobile = mobile;
		this.address = address;
		this.cusname = cusname;
		this.status = status;
		this.lcocontact = lcocontact;
		this.opname = opname;
		this.castype = castype;
		this.opid = opid;
		this.lcogroupid = lcogroupid;
		this.billbalance = billbalance;
		this.packageId=packageId;
		this.updatedDate=updatedDate;
		this.expiryDate=expiryDate;
		this.isBlockBox=isBlockBox;
		this.casName=casName;
		this.customerno=customerno;
		this.customerid=customerid;
		
		
	}

	public SubscriberAccountsDTO(int id, int subid, String smartcard, String boxid, String cusname, String mobile,
			String casformid,Long hybridid) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.subid = subid;
		this.mobile = mobile;
		this.cusname = cusname;
		this.casformid = casformid;
		this.hybridid=hybridid;
	}

}
