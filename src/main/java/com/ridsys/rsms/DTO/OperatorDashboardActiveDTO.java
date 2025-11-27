package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class OperatorDashboardActiveDTO {

	private String customernamelast;
	private int subid;
	private String casname;
	private String smartcard;
	private boolean isblockbox;
	private int status;
	private String boxid;
	private String customername;
	private String address;
	private String mobileno;
	private int packageid;
	private String expirydate;
	private String productname;
	private String statusdisplay;
	private String activationdate;
	private String cottonbox;

	public OperatorDashboardActiveDTO(String customernamelast, int subid, String casname, String smartcard,
			boolean isblockbox, int status, String boxid, String customername, String address, String mobileno,
			int packageid, String expirydate, String productname, String statusdisplay, String activationdte,
			String cottonbox) {
		super();
		this.customernamelast = customernamelast;
		this.subid = subid;
		this.casname = casname;
		this.smartcard = smartcard;
		this.isblockbox = isblockbox;
		this.status = status;
		this.boxid = boxid;
		this.customername = customername;
		this.address = address;
		this.mobileno = mobileno;
		this.packageid = packageid;
		this.expirydate = expirydate;
		this.productname = productname;
		this.statusdisplay = statusdisplay;
		this.activationdate = activationdte;
		this.cottonbox = cottonbox;
	}

}
