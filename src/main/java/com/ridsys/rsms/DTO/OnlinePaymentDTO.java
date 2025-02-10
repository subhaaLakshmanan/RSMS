package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class OnlinePaymentDTO {
		
	private int userid;
	private String logdate;
	private Long mobileno;
	private String remarks;
	private long id;
	private String orderid;
	private String operatorname;
	private BigDecimal amount;
	private String status;
	private String response;
	private String starttime;
	private String endtime;
	private int operatorid;
	private String useragent;
	private String retailername;
	private String customername;
	private String smartcard;
	public OnlinePaymentDTO(int userid, String logdate, Long mobileno, String remarks, long id, String orderid,
			String operatorname, BigDecimal amount, String status, String response, String starttime, String endtime) {
		super();
		this.userid = userid;
		this.logdate = logdate;
		this.mobileno = mobileno;
		this.remarks = remarks;
		this.id = id;
		this.orderid = orderid;
		this.operatorname = operatorname;
		this.amount = amount;
		this.status = status;
		this.response = response;
		this.starttime = starttime;
		this.endtime = endtime;
	}
	
	public OnlinePaymentDTO(int operatorid,String useragent,int userid, String logdate, Long mobileno, String remarks,Long id, String orderid,
			String retailername, BigDecimal amount, String status, String response, String starttime, String endtime) {
		super();
		this.operatorid = operatorid;
		this.useragent=useragent;
		this.userid = userid;
		this.logdate = logdate;
		this.mobileno = mobileno;
		this.remarks = remarks;
		this.id = id;
		this.orderid = orderid;
		this.retailername = retailername;
		this.amount = amount;
		this.status = status;
		this.response = response;
		this.starttime = starttime;
		this.endtime = endtime;
	}
	public OnlinePaymentDTO(String customername,Long mobileno,String smartcard,int userid, String starttime,String remarks,long id,String orderid, String operatorname,
			BigDecimal amount, String status, String response, String endtime) {
		super();
		this.customername = customername;
		this.mobileno=mobileno;
		this.smartcard = smartcard;
		this.userid = userid;
		this.starttime = starttime;
		this.remarks = remarks;
		this.id = id;
		this.orderid = orderid;
		this.operatorname = operatorname;
		this.amount = amount;
		this.status = status;
		this.response = response;
		this.endtime = endtime;
	}
	
	
	
}
