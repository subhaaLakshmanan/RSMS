package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubscriberDTO {

	private int id;
	private String photo;
	private boolean islivetv;
	private String customername;
	private boolean islock;
	private double subbalance;
	private String username;
	private String password;
	private String mobileno;
	private String address;
	private String areaname;
	private int operatorid;
	private String streetname;
	private String operatorname;
	private String operatorcontact;
	private double opbalance;
	private String casformid;
	private String connectiondate;
	public SubscriberDTO(int id, String photo, boolean islivetv, String customername, boolean islock, double subbalance,
			String username, String password, String mobileno, String address, String areaname, int operatorid,
			String streetname, String operatorname, String operatorcontact, double opbalance, String casformid,
			String connectiondate) {
		super();
		this.id = id;
		this.photo = photo;
		this.islivetv = islivetv;
		this.customername = customername;
		this.islock = islock;
		this.subbalance = subbalance;
		this.username = username;
		this.password = password;
		this.mobileno = mobileno;
		this.address = address;
		this.areaname = areaname;
		this.operatorid = operatorid;
		this.streetname = streetname;
		this.operatorname = operatorname;
		this.operatorcontact = operatorcontact;
		this.opbalance = opbalance;
		this.casformid = casformid;
		this.connectiondate = connectiondate;
	}
	
	
}
