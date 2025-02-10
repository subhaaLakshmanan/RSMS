package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class SubscriberRechargeLogDTO {

	
	
	
	private int operatorid;
	private String operatorname;
	private String mobileno;
	private String mode;
	private int subid;
	private String smartcard;
	private String packagename;
	private int days;
	private BigDecimal customeramount;
	private BigDecimal lcocommission;
	private BigDecimal msoamount;
	private String userid;
	private String logdate;
	private String action;
	private String expirydate;
	private String customername;
	public SubscriberRechargeLogDTO(int operatorid, String operatorname, String mobileno, String mode, int subid,
			String smartcard, String packagename, int days, BigDecimal customeramount, BigDecimal lcocommission,
			BigDecimal msoamount, String userid, String logdate, String action, String expirydate,
			String customername) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.mobileno = mobileno;
		this.mode = mode;
		this.subid = subid;
		this.smartcard = smartcard;
		this.packagename = packagename;
		this.days = days;
		this.customeramount = customeramount;
		this.lcocommission = lcocommission;
		this.msoamount = msoamount;
		this.userid = userid;
		this.logdate = logdate;
		this.action = action;
		this.expirydate = expirydate;
		this.customername = customername;
	}
	
	
	
}
