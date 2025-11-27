package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class SublcoOnlineDTO {
	
	private int operatorid;
	private String useragent;
	private int userid;
	private String logdate;
	private String mobileno;
	private String remarks;
	private long id;
	private String orderid;
	private String retailername;
	private BigDecimal amount;
	private String status;
	private String response;
	private String starttime;
	private String endtime;
	public SublcoOnlineDTO(int operatorid, String useragent, int userid, String logdate, String mobileno, String remarks,
			long id, String orderid, String retailername, BigDecimal amount, String status, String response,
			String starttime, String endtime) {
		super();
		this.operatorid = operatorid;
		this.useragent = useragent;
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
	
	

	

}
