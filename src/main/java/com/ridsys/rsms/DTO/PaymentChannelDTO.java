package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import jakarta.persistence.ColumnResult;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PaymentChannelDTO {

	private String channelname;
	private int serviceid;
	private String operatorname;
	private int operatorid;
	private double balance;
	private int lcn;
	private BigDecimal channelrate;
	private BigDecimal tax;
	private BigDecimal lcoprice;
	private String expirydate;
	private String statusdisplay;
	private String expirystatus;
	private String createddate;
	private String mobileno;
	private long id;
	private int channelid;
	
	
	
	public PaymentChannelDTO(String channelname, int serviceid, String operatorname, int operatorid, double balance,
			int lcn, BigDecimal channelrate, BigDecimal tax, BigDecimal lcoprice, String expirydate,
			String statusdisplay,long id, String expirystatus, String createddate, String mobileno,int channelid) {
		super();
		System.out.println("channelname:"+channelname+"serviceid:"+serviceid);
		this.channelname = channelname;
		this.serviceid = serviceid;
		this.operatorname = operatorname;
		this.operatorid = operatorid;
		this.balance = balance;
		this.lcn = lcn;
		this.channelrate = channelrate;
		this.tax = tax;
		this.lcoprice = lcoprice;
		this.expirydate = expirydate;
		this.statusdisplay = statusdisplay;
		this.expirystatus = expirystatus;
		this.createddate = createddate;
		this.mobileno = mobileno;
		this.id=id;
		this.channelid=channelid;
	}
	
	
}
