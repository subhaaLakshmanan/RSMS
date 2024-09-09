package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class PackageDate {
	private int id;
	private String smartcard;
	private String expirydate;
	private int packageid;
	private String updateddate;
	private String logdate;
	private int monthup;
	private int yearup;
	private int dayup;
	private int monthexp;
	private int yearexp;
	private int dayexp;
	private String monthupstr;
	private String monthexpstr;
	private int noofdays;
}
