package com.ridsys.rsms.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubscriberPackHistoryDTO {
	private String smartcard;
	private String boxid;
	private String logdate;
	private String expirydate;
	private int orderid;
	private String packagename;
	private String activity;
	private String status;
	private String type;
	public SubscriberPackHistoryDTO(String smartcard, String boxid, String logdate, String expirydate, int orderid,
			String packagename, String activity, String status,String type) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.orderid = orderid;
		this.packagename = packagename;
		this.activity = activity;
		this.status = status;
		this.type=type;
	}

	
}
