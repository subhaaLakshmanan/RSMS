package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OfflinePaymentSublcoDTO {
	private int retailerid;
	private String retailername;
	private int operatorid;
	private String operatorname;
	private BigDecimal lcoamount;
	private String transactiondate;
	private String contact;
	private String transactionremarks;
	
	public OfflinePaymentSublcoDTO(int retailerid, String retailername, int operatorid, String operatorname,
			BigDecimal lcoamount, String transactiondate, String contact, String transactionremarks) {
		super();
		this.retailerid = retailerid;
		this.retailername = retailername;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.lcoamount = lcoamount;
		this.transactiondate = transactiondate;
		this.contact = contact;
		this.transactionremarks = transactionremarks;
	}
	
}
