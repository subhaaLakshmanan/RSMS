package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class SmartcardStatus {

	private int acount;
	private int dcount;
	private int notexpirycount;
	private int expirycount;
	private int blockcount;
	private int opeatorid;
	private String operatorname;
}
