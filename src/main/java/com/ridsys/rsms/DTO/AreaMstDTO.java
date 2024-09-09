package com.ridsys.rsms.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AreaMstDTO {
private int id;
private String name;
private boolean isactive;
private int subscribercount;
private int operatorid;
private int pincode;
private String statusdisplay;
private String operatorname;

public AreaMstDTO(int id, String name,int pincode, boolean isactive,String statusdisplay, int subscribercount, int operatorid,String operatorname) {
	super();
	this.id = id;
	this.name = name;
	this.isactive = isactive;
	this.subscribercount = subscribercount;
	this.operatorid = operatorid;
	this.statusdisplay=statusdisplay;
	this.operatorname=operatorname;
	this.pincode=pincode;
}
public AreaMstDTO(int id, String name, int pincode, String statusdisplay,String operatorname, int operatorid) {
	super();
	this.id = id;
	this.name = name;
	this.operatorid = operatorid;
	this.pincode = pincode;
	this.statusdisplay = statusdisplay;
	this.operatorname=operatorname;
}

}
