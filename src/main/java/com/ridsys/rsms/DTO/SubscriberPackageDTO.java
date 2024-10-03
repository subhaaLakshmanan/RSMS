package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;

@Data
public class SubscriberPackageDTO {
	private String smatcard;
	private String boxid;
	private String packagename;
	private String addon;
	private String alacarte;
	private String startdate;
	private String expirydate;
	private String customername;
	private String casname;
	private String mobileno;
	
	public SubscriberPackageDTO(String packagename, String expirydate,
			String startdate) {
		super();
		
		this.packagename = packagename;
		this.expirydate = expirydate;
		this.startdate = startdate;
	}
	
	
}
