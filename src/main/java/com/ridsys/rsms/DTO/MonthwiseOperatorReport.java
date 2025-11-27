package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class MonthwiseOperatorReport {
	private String operatorname;
	private Long contactno;
	private int operatorid;
	private String createddate;
	private String address;
	private int opcount;
	private int ccount;
	
	
	public MonthwiseOperatorReport(int operatorid,String operatorname, Long contactno,  String createddate,
			String address, int opcount, int ccount) {
		super();
		this.operatorname = operatorname;
		this.contactno = contactno;
		this.operatorid = operatorid;
		this.createddate = createddate;
		this.address = address;
		this.opcount = opcount;
		this.ccount = ccount;
	}
	

}
