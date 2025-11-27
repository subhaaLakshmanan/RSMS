package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class BulkOperationDTO {

	private String operatorname;
	private String customername;
	private String smartcard;
	private String boxid;
	private String createddate;
	private String expirydate;
	private String packagename;
	private Integer status;
	private String casresponse;
	private String casname;

	public BulkOperationDTO(String operatorname, String customername, String smartcard, String boxid,
			String createddate, String packagename, String expirydate, Integer status, String casresponse,String casname) {
		super();
		this.operatorname = operatorname;
		this.customername = customername;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.createddate = createddate;
		this.expirydate = expirydate;
		this.packagename = packagename;
		this.status = status;
		this.casresponse = casresponse;
		this.casname=casname;
	}

}
