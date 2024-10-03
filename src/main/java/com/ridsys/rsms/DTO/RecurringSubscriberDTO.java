package com.ridsys.rsms.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RecurringSubscriberDTO {
	private String smartcard;
	private String boxid;
	private String customername;
	private String address;
	private String expirydate;
	private boolean isrecurring;
	private int packageid;
	public RecurringSubscriberDTO(String smartcard, String boxid,boolean isrecurring, String customername, String address,
			String expirydate,int packageid) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.customername = customername;
		this.address = address;
		this.expirydate = expirydate;
		this.isrecurring = isrecurring;
		this.packageid=packageid;
	}

}
