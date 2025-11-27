package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class MailHistoryReportDTO {
	

	private String intendid;
	private String intendto;
	private String sender;
	private String mailtitle;
	private String message;
	private String sentdate;
	private String expirydate;
	private String casname;
	public MailHistoryReportDTO(String intendid, String intendto, String sender, String mailtitle, String message,
			String sentdate, String expirydate, String casname) {
		super();
		this.intendid = intendid;
		this.intendto = intendto;
		this.sender = sender;
		this.mailtitle = mailtitle;
		this.message = message;
		this.sentdate = sentdate;
		this.expirydate = expirydate;
		this.casname = casname;
	}
	
	
}
