package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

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
	private String casname;
	private String productname;
	private BigDecimal customeramount;
	public RecurringSubscriberDTO(String smartcard, String boxid,boolean isrecurring, String customername, String address,
			String expirydate,int packageid,String casname,String productname,BigDecimal customeramount) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.customername = customername;
		this.address = address;
		this.expirydate = expirydate;
		this.isrecurring = isrecurring;
		this.packageid=packageid;
		this.casname=casname;
		this.productname=productname;
		this.customeramount=customeramount;
	}

}
