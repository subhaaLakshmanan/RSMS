package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class SubscriberNameDTO {
	private String customername;
	private int id;
	public SubscriberNameDTO(String customername, int id) {
		super();
		this.customername = customername;
		this.id = id;
	}

}
