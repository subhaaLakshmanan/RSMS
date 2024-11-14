package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class LcoChangeDTO {
	
	private int id;
	private String areaname;
	private String customername;
	private String streetname;
	private String smartcard;
	private String boxid;
	private String mobileno;
	private String expirydate;
	private int operatorid;
	
	public LcoChangeDTO(int id, String areaname, String customername, String streetname, String smartcard,
			String boxid, String mobileno, String expirydate, int operatorid) {
		super();
		this.id = id;
		this.customername = customername;
		this.mobileno = mobileno;
		this.smartcard = smartcard;
		this.areaname = areaname;
		this.streetname = streetname;
		this.boxid = boxid;
		this.expirydate = expirydate;
		this.operatorid = operatorid;
	}
}
