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
	private BigDecimal oldbalance;
	private BigDecimal newbalance;
	private int transactiongrouptype;
	private String tgroupname;
	
	public OfflinePaymentSublcoDTO(int retailerid, String retailername, int operatorid, String operatorname,
			BigDecimal lcoamount, String transactiondate, String contact, String transactionremarks,BigDecimal oldbalance,BigDecimal newbalance,int transactiongrouptype,String tgroupname) {
		super();
		this.retailerid = retailerid;
		this.retailername = retailername;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.lcoamount = lcoamount;
		this.transactiondate = transactiondate;
		this.contact = contact;
		this.transactionremarks = transactionremarks;
		this.oldbalance=oldbalance;
		this.newbalance=newbalance;
		this.transactiongrouptype=transactiongrouptype;
		this.tgroupname=tgroupname;
	}
	
}
