package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class RechargeLogDeductionDTO {
			 
	private int operatorid;
	private String operatorname;
	private String transactiondate;
	private String paymentmode;
	private BigDecimal total;
	private String type;
	private String address;
	private String mobileno;
	private String remarks1;
	private String transactionid;
	public RechargeLogDeductionDTO(int operatorid, String operatorname, String transactiondate, String paymentmode,
			BigDecimal total, String type, String address, String mobileno, String remarks1, String transactionid) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.transactiondate = transactiondate;
		this.paymentmode = paymentmode;
		this.total = total;
		this.type = type;
		this.address = address;
		this.mobileno = mobileno;
		this.remarks1 = remarks1;
		this.transactionid = transactionid;
	}
	
	
	

}
