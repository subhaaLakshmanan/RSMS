package com.ridsys.rsms.DTO;

import java.util.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubscriberDetails {
	private String smartcard;
    private String operatorname;
    private String customername;
    private Integer areaid;
    private String mobileno;
    private String address;
    private Integer id;
    private String expirydate;
    private String packageid;
    private String productname;
    private String boxid;
    private String customerno;
    private int dummyarea;
    private int newpackageid;
   
	public SubscriberDetails(String smartcard, String operatorname, String customername, Integer areaid,
			String mobileno, String address, Integer id, String expirydate, String packageid, String productname,
			String boxid) {
		super();
		this.smartcard = smartcard;
		this.operatorname = operatorname;
		this.customername = customername;
		this.areaid = areaid;
		this.mobileno = mobileno;
		this.address = address;
		this.id = id;
		this.expirydate = expirydate;
		this.packageid = packageid;
		this.productname = productname;
		this.boxid = boxid;
	}
    
	public SubscriberDetails(String smartcard,String customerno ,String operatorname, String customername, Integer areaid,
			String mobileno, String address, Integer id, String expirydate, String packageid, String productname,
			String boxid,int dummyarea) {
		super();
		this.smartcard = smartcard;
		this.operatorname = operatorname;
		this.customerno=customerno;
		this.customername = customername;
		this.areaid = areaid;
		this.mobileno = mobileno;
		this.address = address;
		this.id = id;
		this.expirydate = expirydate;
		this.packageid = packageid;
		this.productname = productname;
		this.boxid = boxid;
		this.dummyarea=dummyarea;
	}
}
