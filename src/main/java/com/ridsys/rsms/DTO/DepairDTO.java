package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class DepairDTO {

	private int subid;
	private String customername;
	private String smartcard;
	private String androidid;
	private String logdate;
	private String address;
	private String operator;
	
	public DepairDTO(int subid, String customername, String smartcard, String androidid, String logdate, String address,
			String operator) {
		this.subid = subid;
		this.customername = customername;
		this.smartcard = smartcard;
		this.androidid = androidid;
		this.logdate = logdate;
		this.address = address;
		this.operator = operator;
	}

}
