package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class BillDTO {
	
	private int id;
	private String area;
	private int operatorid;
	private BigDecimal lcoamount;
	private BigDecimal oldbalance;
	private BigDecimal currentbalance;
	private String operatorname;
	private String nameheader;
	private String address;
	private Long billno;
	private String transactiondate;
	public BillDTO(int id, String area, int operatorid, BigDecimal lcoamount, BigDecimal oldbalance,
			BigDecimal currentbalance, String operatorname, String nameheader, String address, Long billno,
			String transactiondate) {
		super();
		this.id = id;
		this.area = area;
		this.operatorid = operatorid;
		this.lcoamount = lcoamount;
		this.oldbalance = oldbalance;
		this.currentbalance = currentbalance;
		this.operatorname = operatorname;
		this.nameheader = nameheader;
		this.address = address;
		this.billno = billno;
		this.transactiondate = transactiondate;
	}
	
	
}
