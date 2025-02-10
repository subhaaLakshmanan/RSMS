package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class OperatorDashboardRechargeDTO {
		
	
	private int operatorid;
	private String operatorname;
	private BigDecimal total;
	private String type;
	private String transactiondate;
	private String address;
	private long mobileno;
	private String remarks;
	private String transactionid;
	private double recharge;
	private double cash;
	private double online;
	private double detection;
	private double totalamount;
	private int lastrow;
	public OperatorDashboardRechargeDTO(int operatorid, String operatorname, BigDecimal total, String type,
			String transactiondate, String address, long mobileno, String remarks, String transactionid) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.total = total;
		this.type = type;
		this.transactiondate = transactiondate;
		this.address = address;
		this.mobileno = mobileno;
		this.remarks = remarks;
		this.transactionid = transactionid;
		
	}
	
}
