package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class Subscriber {
	 private String customername;
     private String mobileno;
     private String smartcard;
     private String boxid;
     private String createddate;
     private String expirydate;
	public Subscriber(String customername, String mobileno, String smartcard, String boxid, String createddate,
			String expirydate) {
		super();
		this.customername = customername;
		this.mobileno = mobileno;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.createddate = createddate;
		this.expirydate = expirydate;
	}
     
}
