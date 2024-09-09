package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;

@Data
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
	private int billbalance;
	private int packageId; // Field specific to one query
	private String updatedDate; // Field specific to one query
	private String expiryDate; // Field specific to one query
	private Boolean isBlockBox; // Field specific to one query
	private String casName; // Field specific to one query
	private String casformid;
	private int id;

	public SubscriberAccountsDTO(String smartcard, String boxid, int subid, String mobile, String address,
			String cusname, int status, String lcocontact, String opname, int castype, int lcogroupid) {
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
		this.packageId = packageId;
		this.updatedDate = updatedDate;
		this.expiryDate = expiryDate;
		this.casName = casName;

	}

	public SubscriberAccountsDTO(int id, int subid, String smartcard, String boxid, String cusname, String mobile,
			String casformid) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.subid = subid;
		this.mobile = mobile;
		this.cusname = cusname;
		this.casformid = casformid;
	}

}
