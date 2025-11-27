package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class smartcardboxidchangeDTO {
	private String smartcardorboxid;
	private String oldsmorbox;
	private String newsmorbox;
	private String updateddate;
	private int subid;

	public smartcardboxidchangeDTO(String smartcardorboxid, String oldsmorbox, String newsmorbox, String updateddate,
			int subid) {
		super();
		this.smartcardorboxid = smartcardorboxid;
		this.oldsmorbox = oldsmorbox;
		this.newsmorbox = newsmorbox;
		this.updateddate = updateddate;
		this.subid = subid;
	}
}
