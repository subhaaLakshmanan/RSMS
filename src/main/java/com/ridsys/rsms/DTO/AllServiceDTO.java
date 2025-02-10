package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class AllServiceDTO {

	
	private String logdate;
	private String smartcard;
	private String activity;
	private String remarks;
	public AllServiceDTO(String logdate, String smartcard, String activity, String remarks) {
		super();
		this.logdate = logdate;
		this.smartcard = smartcard;
		this.activity = activity;
		this.remarks = remarks;
	}
	
}
