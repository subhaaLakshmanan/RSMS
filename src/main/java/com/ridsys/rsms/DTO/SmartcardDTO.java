package com.ridsys.rsms.DTO;

import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.models.SmartcardPackage;

import java.util.List;

import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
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
private int castype;
private int boxstate;
private String chipid;
private int totalAddon;
private int actAddon;
private int dactAddon;
private int totalAlacarte;
private int actAlacarte;
private int deactAlacarte;
private List<PackageMasterDTO>managepacklist;
private boolean suspendstatus=false;



public SmartcardDTO(String casname,int status,int subid,  String statusdisplay,boolean isblockbox,String smartcard, String boxid,int castype) {
	super();
//	System.out.println("casname"+casname+"status"+status+"smartcard:"+smartcard);
	this.smartcard = smartcard;
	this.boxid = boxid;
	this.casname = casname;
	this.subid = subid;
	this.status = status;
	this.castype=castype;
//	this.packagename = packagename;
//	this.expirydate = expirydate;
//	this.boxstatus = boxstatus;
//	this.cardbalance = cardbalance;
	this.isblockbox = isblockbox;
	this.statusdisplay = statusdisplay;
}




}
