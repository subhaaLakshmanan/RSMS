package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class SublcoReportDTO {
private String customername;
private String boxid;
private String mobileno;
private String smartcard;
private int castype;
private String casname;
private int transactiongrouptype;
private BigDecimal oldbalance;
private BigDecimal currentbalance;
private String transactionremarks2;
private String transactiondate;
private BigDecimal customeramount;
private BigDecimal lcoamount;
private int days;
private String productname;
private BigDecimal tax;
private BigDecimal mrp;



public SublcoReportDTO(String customername, String boxid, String mobileno, String smartcard, int castype,
		String casname, int transactiongrouptype, BigDecimal oldbalance, BigDecimal currentbalance,
		String transactionremarks2, String transactiondate, BigDecimal customeramount, BigDecimal lcoamount, int days,
		String productname, BigDecimal tax, BigDecimal mrp) {
	super();
	this.customername = customername;
	this.boxid = boxid;
	this.mobileno = mobileno;
	this.smartcard = smartcard;
	this.castype = castype;
	this.casname = casname;
	this.transactiongrouptype = transactiongrouptype;
	this.oldbalance = oldbalance;
	this.currentbalance = currentbalance;
	this.transactionremarks2 = transactionremarks2;
	this.transactiondate = transactiondate;
	this.customeramount = customeramount;
	this.lcoamount = lcoamount;
	this.days = days;
	this.productname = productname;
	this.tax = tax;
	this.mrp = mrp;
}


}
