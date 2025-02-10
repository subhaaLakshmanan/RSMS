package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class ActiveExpiryCountDifferenceDTO {
	
	private int operator_id;
	private String name;
	private String mobileno;
	private String Area;
	private int expiryfrom;
	private int expiryto;
	private int active;
	private int deactive;
	private int difference;
	public ActiveExpiryCountDifferenceDTO(int operator_id, String name, String mobileno, String Area,
			int expiryfrom,int active, int deactive, int expiryto,  int difference) {
		super();
		this.operator_id = operator_id;
		this.name = name;
		this.mobileno = mobileno;
		this.Area = Area;
		this.expiryfrom = expiryfrom;
		this.active = active;
		this.deactive = deactive;
		this.expiryto = expiryto;
		this.difference = difference;
	}
}
