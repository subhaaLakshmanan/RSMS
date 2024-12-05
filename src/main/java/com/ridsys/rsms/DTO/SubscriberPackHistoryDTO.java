package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class SubscriberPackHistoryDTO {
	private String smartcard;
	private String boxid;
	private String logdate;
	private String expirydate;
	private int orderid;
	private String packagename;
	private String activity;
	private String status;
	public SubscriberPackHistoryDTO(String smartcard, String boxid, String logdate, String expirydate, int orderid,
			String packagename, String activity, String status) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.orderid = orderid;
		this.packagename = packagename;
		this.activity = activity;
		this.status = status;
	}

	
}
