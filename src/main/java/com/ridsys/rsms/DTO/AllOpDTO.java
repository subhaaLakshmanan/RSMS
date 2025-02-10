package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class AllOpDTO {
		
	private int operatorid;
	private String operatorname;
	private String contactnumber1;
	private BigDecimal balance;
	public AllOpDTO(int operatorid, String operatorname, String contactnumber1, BigDecimal balance) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.contactnumber1 = contactnumber1;
		this.balance = balance;
	}
	
}
