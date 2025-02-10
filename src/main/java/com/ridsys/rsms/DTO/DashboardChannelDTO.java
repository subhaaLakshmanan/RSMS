package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class DashboardChannelDTO {
	
	
	private String channelname;
	private int productid;
	private int serviceid;
	private String createddate;
	private double rate;
	public DashboardChannelDTO(String channelname, int productid, int serviceid, String createddate, double rate) {
		super();
		this.channelname = channelname;
		this.productid = productid;
		this.serviceid = serviceid;
		this.createddate = createddate;
		this.rate = rate;
	}
	
	
	
}
