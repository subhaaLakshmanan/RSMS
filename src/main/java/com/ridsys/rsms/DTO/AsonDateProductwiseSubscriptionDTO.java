package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class AsonDateProductwiseSubscriptionDTO {
	
	private int casproductid;
	private String operatorname;
	private String customername;
	private int subid;
	private String smartcard;
	private String boxid;
	private String expirydate;
	private String productname;
	private int packageid;
	private String logdate;
	private String type;
	private String casname;
	public AsonDateProductwiseSubscriptionDTO(int casproductid, String operatorname, String customername, int subid,
			String smartcard, String boxid, String expirydate, String productname, int packageid,String logdate, String type,
			String casname) {
		super();
		this.casproductid = casproductid;
		this.operatorname = operatorname;
		this.customername = customername;
		this.subid = subid;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.expirydate = expirydate;
		this.productname = productname;
		this.packageid = packageid;
		this.logdate=logdate;
		this.type = type;
		this.casname = casname;
	}
	
	
}
