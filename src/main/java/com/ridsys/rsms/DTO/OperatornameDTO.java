package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class OperatornameDTO {
	private int operatorid;
	private String operatorname;
	public OperatornameDTO(int operatorid, String operatorname) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
	}
	
	

}
