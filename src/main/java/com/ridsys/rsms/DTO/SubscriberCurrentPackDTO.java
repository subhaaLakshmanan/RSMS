package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class SubscriberCurrentPackDTO {
		
	private String customername;
	private String mobileno;
	private String smartcard;
	private String boxid;
	private String createddate;
	private String expirydate;
	public SubscriberCurrentPackDTO(String customername, String mobileno, String smartcard, String boxid,String createddate,
			String expirydate) {
		super();
		this.customername = customername;
		this.mobileno = mobileno;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.expirydate = expirydate;
		this.createddate=createddate;
	}
	
	
}
