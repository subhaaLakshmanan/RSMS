package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class SmartDTO {
	private String smartcard;
	private String boxid;
	public SmartDTO(String smartcard, String boxid) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
	}
	
}
