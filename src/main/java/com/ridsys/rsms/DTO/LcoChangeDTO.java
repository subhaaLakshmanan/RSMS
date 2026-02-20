package com.ridsys.rsms.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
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
	private String cartonbox;
	private String operatorname;
	private String productname;
	private String activationdate;
	private Long hybid;
	private String hybridid;
	private String status;
	
	public LcoChangeDTO(int id, String areaname, String customername, String streetname, String smartcard,
			String boxid, String mobileno, String expirydate, int operatorid,String cartonbox,String operatorname,Long hybid) {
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
		this.cartonbox=cartonbox;
		this.operatorname=operatorname;
		this.hybridid=String.valueOf(hybid);
	}
	
	public LcoChangeDTO(int id, String areaname, String customername, String streetname, String smartcard,
			String boxid, String mobileno, String expirydate, int operatorid,String cartonbox,String operatorname,String activationdate,String productname,Long hybid,String status) {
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
		this.cartonbox=cartonbox;
		this.operatorname=operatorname;
		this.productname=productname;
		this.activationdate=activationdate;
		this.hybridid=String.valueOf(hybid);
		this.status=status;
	}
}
