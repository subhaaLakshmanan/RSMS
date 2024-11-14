package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class LocalProductDTO {

	private int channelId;
	private String logo;
	private String channelName;
	private String url;
	private int categoryId;
	private String createdDate;
	private boolean isactive;
	private String statusdisplay;
	private String categoryname;
	
	public LocalProductDTO(int channelId, String logo, String channelName, String url, int categoryId, String createdDate,
			boolean isactive, String statusdisplay, String categoryname) {
		super();
		this.channelId = channelId;
		this.channelName = channelName;
		this.url = url;
		this.isactive = isactive;
		this.createdDate = createdDate;
		this.categoryId = categoryId;
		this.logo = logo;
		this.statusdisplay = statusdisplay;
		this.categoryname = categoryname;
	}
	
	
}
