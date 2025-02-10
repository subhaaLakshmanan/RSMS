package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import lombok.Data;
@Data
public class AmountListDTO {
		
	private int operatorid;
	private BigDecimal lcoamount;
	private String transactiondate;
	private String remarks;
	private String refundremarks;
	public AmountListDTO(int operatorid, BigDecimal lcoamount, String transactiondate, String remarks,
			String refundremarks) {
		super();
		this.operatorid = operatorid;
		this.lcoamount = lcoamount;
		this.transactiondate = transactiondate;
		this.remarks = remarks;
		this.refundremarks = refundremarks;
	}
	
	
}
