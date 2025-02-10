package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class PairedBoxReportDTO {
		
private String address;
private String smartcard;
private String boxid;
private String createddate;
private int subid;
private String customername;
private int operatorid;
private String casname;
public PairedBoxReportDTO(String address, String smartcard, String boxid, String createddate, int subid,
		String customername, int operatorid, String casname) {
	super();
	this.address = address;
	this.smartcard = smartcard;
	this.boxid = boxid;
	this.createddate = createddate;
	this.subid = subid;
	this.customername = customername;
	this.operatorid = operatorid;
	this.casname = casname;
}

}
