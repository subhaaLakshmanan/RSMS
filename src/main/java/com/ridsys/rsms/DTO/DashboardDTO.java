package com.ridsys.rsms.DTO;

import java.util.HashMap;
import java.util.Map;

import javax.persistence.ColumnResult;

import lombok.Data;
@Data
public class DashboardDTO {
//
//	private Map<String, Long> cardcountinfo;
//
//	public Map<String, Long> getCardcountinfo() {
//		return cardcountinfo;
//	}
//
//	public void setCardcountinfo(long newcus, long active, long deactive, long notexpiry, long expiry, long block) {
//		Map<String, Long> cardcountinfo = new HashMap<>();
//		cardcountinfo.put("new", newcus);
//		cardcountinfo.put("active", active);
//		cardcountinfo.put("deactive", deactive);
//		cardcountinfo.put("notexpiry", notexpiry);
//		cardcountinfo.put("expiry", expiry);
//		cardcountinfo.put("block", block);
//		this.cardcountinfo = cardcountinfo;
//
//	}
//	public DashboardDTO() {
//		super();
//	}
//
//	public DashboardDTO(Map<String, Long> cardcountinfo) {
//		super();
//		this.cardcountinfo = cardcountinfo;
//	}
	
	private String operatorname;
	private String smartcard;
	private String expirydate;
	private String boxid;
	private String activationdate;
	private String casname;
	private int subid;
	private String customername;
	private String productname;
	private int packageid;
	public DashboardDTO(String operatorname, String smartcard, String expirydate, String boxid, String activationdate,
			String casname, int subid, String customername, String productname, int packageid) {
		super();
		this.operatorname = operatorname;
		this.smartcard = smartcard;
		this.expirydate = expirydate;
		this.boxid = boxid;
		this.activationdate = activationdate;
		this.casname = casname;
		this.subid = subid;
		this.customername = customername;
		this.productname = productname;
		this.packageid = packageid;
	}
	
	
}
