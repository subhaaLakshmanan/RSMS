package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class ScrollHistoryReportDTO {
	
	
	private String scrollmessage;
	private String fontsize;
	private String scrollposition;
	private int scrollversion;
	private String scrollbgcolor;
	private String scrollcolor;
	private String createddate;
	private String updateddate;
	private String intendto;
	private String intendid;
	private String repeatfor;
	private String duration;
	private String timegap;
	private String languagetype;
	private boolean isforce;
	private String transparency;
	private int castype;
	private int serviceid;
	private String casname;
	private String scrollcolordisplay;
	private String scrollbgcolordisplay;
	public ScrollHistoryReportDTO(String scrollmessage, String fontsize, String scrollposition, int scrollversion,
			String scrollbgcolor, String scrollcolor, String createddate, String updateddate, String intendto,
			String intendid, String repeatfor, String duration, String timegap, String languagetype, boolean isforce,
			String transparency, int castype, int serviceid, String casname, String scrollcolordisplay,
			String scrollbgcolordisplay) {
		super();
		this.scrollmessage = scrollmessage;
		this.fontsize = fontsize;
		this.scrollposition = scrollposition;
		this.scrollversion = scrollversion;
		this.scrollbgcolor = scrollbgcolor;
		this.scrollcolor = scrollcolor;
		this.createddate = createddate;
		this.updateddate = updateddate;
		this.intendto = intendto;
		this.intendid = intendid;
		this.repeatfor = repeatfor;
		this.duration = duration;
		this.timegap = timegap;
		this.languagetype = languagetype;
		this.isforce = isforce;
		this.transparency = transparency;
		this.castype = castype;
		this.serviceid = serviceid;
		this.casname = casname;
		this.scrollcolordisplay = scrollcolordisplay;
		this.scrollbgcolordisplay = scrollbgcolordisplay;
	}
	
	
}
