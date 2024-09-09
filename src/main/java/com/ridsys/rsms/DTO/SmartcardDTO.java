package com.ridsys.rsms.DTO;

import org.springframework.http.ResponseEntity;

import jakarta.persistence.ColumnResult;
import lombok.Data;
@Data
public class SmartcardDTO {
private String smartcard;
private String boxid;
private String casname;
private int subid;
private int status;
private String packagename;
private String expirydate;
private String boxstatus;
private double cardbalance;
private boolean isblockbox;
private String statusdisplay;


public SmartcardDTO(String casname,int status,int subid,  String statusdisplay,boolean isblockbox,String smartcard, String boxid,   String packagename,
		String expirydate, String boxstatus, double cardbalance) {
	super();
	System.out.println("casname"+casname+"status"+status+"smartcard:"+smartcard);
	this.smartcard = smartcard;
	this.boxid = boxid;
	this.casname = casname;
	this.subid = subid;
	this.status = status;
	this.packagename = packagename;
	this.expirydate = expirydate;
	this.boxstatus = boxstatus;
	this.cardbalance = cardbalance;
	this.isblockbox = isblockbox;
	this.statusdisplay = statusdisplay;
}




}
