package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class FingerprintHistoryReportDTO {
	
	
	private String intendid;
	private String message;
	private String position;
	private String bgcolor;
	private String fontsize;
	private String fontcolor;
	private String duration;
	private String date;
	private String nextfp;
	private String casname;
	private String fontcolordisplay;
	private String bgcolordisplay;
	public FingerprintHistoryReportDTO(String intendid, String message, String position, String bgcolor,
			String fontsize, String fontcolor, String duration, String date, String nextfp, String casname,
			String fontcolordisplay, String bgcolordisplay) {
		super();
		this.intendid = intendid;
		this.message = message;
		this.position = position;
		this.bgcolor = bgcolor;
		this.fontsize = fontsize;
		this.fontcolor = fontcolor;
		this.duration = duration;
		this.date = date;
		this.nextfp = nextfp;
		this.casname = casname;
		this.fontcolordisplay = fontcolordisplay;
		this.bgcolordisplay = bgcolordisplay;
	}
	
	
}
