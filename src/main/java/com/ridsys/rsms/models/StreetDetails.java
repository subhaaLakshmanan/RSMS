package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class StreetDetails {
	private String streetname;
	private int activecount;
	private int deactivecount;
	private int totalcount;
	
}
