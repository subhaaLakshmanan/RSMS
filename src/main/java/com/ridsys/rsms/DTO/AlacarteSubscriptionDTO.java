package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class AlacarteSubscriptionDTO {

	private String type;
	private int productid;
	private String casname;
	private String productname;
	private int casproductid;
	private String smartcard;
	private String boxid;
	private String expirydate;
	private String logdate;

	public AlacarteSubscriptionDTO(String type, int productid, String casname, String productname, int casproductid,
			String smartcard, String boxid, String expirydate, String logdate) {
		super();
		this.type = type;
		this.productid = productid;
		this.casname = casname;
		this.productname = productname;
		this.casproductid = casproductid;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.expirydate = expirydate;
		this.logdate = logdate;
	}

}
