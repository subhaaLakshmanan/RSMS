package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class OpDashboardCancelSubDTO {

	private BigDecimal mrp;
	private BigDecimal tax;
	private BigDecimal lcocommission;
	private BigDecimal actualamt;
	private BigDecimal customeramount;
	private String referenceid;
	private String customername;
	private int operatorid;
	private String operatorname;
	private BigDecimal lcoamount;
	private String transactiondate;
	private String expirydate;
	private int days;
	private String productname;
	private String remarks1;
	private String remarks2;
	public OpDashboardCancelSubDTO(BigDecimal mrp, BigDecimal tax, BigDecimal lcocommission, BigDecimal actualamt,
			BigDecimal customeramount, String referenceid, String customername, int operatorid, String operatorname,
			BigDecimal lcoamount, String transactiondate, String expirydate, int days, String productname,
			String remarks1, String remarks2) {
		super();
		this.mrp = mrp;
		this.tax = tax;
		this.lcocommission = lcocommission;
		this.actualamt = actualamt;
		this.customeramount = customeramount;
		this.referenceid = referenceid;
		this.customername = customername;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.lcoamount = lcoamount;
		this.transactiondate = transactiondate;
		this.expirydate = expirydate;
		this.days = days;
		this.productname = productname;
		this.remarks1 = remarks1;
		this.remarks2 = remarks2;
	}

}
