package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class AsonDateActiveOrDeactiveSubscriptionDTO {

	private String smartcard;
	private String boxid;
	private String logdate;
	private String expirydate;
	private int orderid;
	private String productname;
	private String customername;
	private int subid;
	private int operatorid;
	private String operatorname;

	public AsonDateActiveOrDeactiveSubscriptionDTO(String smartcard, String boxid, String logdate, String expirydate,
			int orderid, String productname, String customername, int subid, int operatorid,String operatorname) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.orderid = orderid;
		this.productname = productname;
		this.customername = customername;
		this.subid = subid;
		this.operatorid = operatorid;
		this.operatorname=operatorname;
	}

}
