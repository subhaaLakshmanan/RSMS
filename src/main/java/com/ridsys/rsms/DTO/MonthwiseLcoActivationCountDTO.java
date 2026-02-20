package com.ridsys.rsms.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MonthwiseLcoActivationCountDTO {
	private int operatorid;
	private String operatorname;
	private String mobileno;
	private int opencount;
	private int closecount;
	private String monthname;

	public MonthwiseLcoActivationCountDTO(int operatorid, String operatorname, String mobileno, String monthname,
			int opencount, int closecount) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.mobileno = mobileno;
		this.opencount = opencount;
		this.closecount = closecount;
		this.monthname = monthname;
	}

}
