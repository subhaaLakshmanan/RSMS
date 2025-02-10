package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class ForceTuningDTO {

	private String intendiddisplay;
	private String intendto;
	private String logdate;
	private String status;
	private String casname;
	public ForceTuningDTO(String intendiddisplay, String intendto, String logdate, String status, String casname) {
		super();
		this.intendiddisplay = intendiddisplay;
		this.intendto = intendto;
		this.logdate = logdate;
		this.status = status;
		this.casname = casname;
	}
	
	
}
