package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class AreaChangeDTO {

	private int id;
	private String smartcard;
	private String customername;
	private String fathername;
	private String areaname;
	private String streetname;
	private String address;
	private String mobileno;

	public AreaChangeDTO(int id, String smartcard, String customername, String fathername, String areaname,
			String streetname, String address, String mobileno) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.customername = customername;
		this.fathername = fathername;
		this.areaname = areaname;
		this.streetname = streetname;
		this.address = address;
		this.mobileno = mobileno;
	}

}
