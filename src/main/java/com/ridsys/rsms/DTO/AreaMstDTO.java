package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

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
	private Long opcontact;
	private boolean isdelete;

	public AreaMstDTO(int id, String name, int pincode, boolean isactive, String statusdisplay, int subscribercount,
			int operatorid, String operatorname, boolean isdelete) {
		super();
		this.id = id;
		this.name = name;
		this.isactive = isactive;
		this.subscribercount = subscribercount;
		this.operatorid = operatorid;
		this.statusdisplay = statusdisplay;
		this.operatorname = operatorname;
		this.pincode = pincode;
		this.isdelete = isdelete;
	}

	public AreaMstDTO(int id, String name, int pincode, String statusdisplay, String operatorname, int operatorid) {
		super();
		this.id = id;
		this.name = name;
		this.operatorid = operatorid;
		this.pincode = pincode;
		this.statusdisplay = statusdisplay;
		this.operatorname = operatorname;
	}

	public AreaMstDTO(int id, int operatorid, String name,String statusdisplay,int pincode,boolean isdelete) {
		super();
		this.id = id;
		this.name = name;
		this.operatorid = operatorid;
		this.statusdisplay=statusdisplay;
		this.pincode=pincode;
		this.isdelete=isdelete;
	}

	public AreaMstDTO(int id, String name, int pincode, boolean isdelete, String statusdisplay, String operatorname,
			Long opcontact) {
		super();
		this.id = id;
		this.name = name;
		this.pincode = pincode;
		this.statusdisplay = statusdisplay;
		this.operatorname = operatorname;
		this.opcontact = opcontact;
		this.isdelete = isdelete;
	}

}
