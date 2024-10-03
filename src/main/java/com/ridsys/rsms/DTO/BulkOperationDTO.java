package com.ridsys.rsms.DTO;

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
	public BulkOperationDTO(String operatorname, String customername, String smartcard, String boxid,
			String createddate, String expirydate, String packagename, Integer status,String casresponse) {
		super();
		this.operatorname = operatorname;
		this.customername = customername;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.createddate = createddate;
		this.expirydate = expirydate;
		this.packagename = packagename;
		this.status = status;
		this.casresponse=casresponse;
	}
	
}
