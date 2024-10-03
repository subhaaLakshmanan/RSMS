package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class SmartcardAllocationDTO {
	private int id;
	private String smartcard;
	private int operatorid;
	private int castype;
	public SmartcardAllocationDTO(int id, String smartcard, int operatorid, int castype) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.operatorid = operatorid;
		this.castype = castype;
	}
	
}
