package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class MessageHistoryReporDTO {
	
	private String messagecontent;
	private boolean deletemsg;
	private boolean scrollmsg;
	private String languagetype;
	private String fontcolor;
	private String bgcolor;
	private String repeatfor;
	private String duration;
	private String transparency;
	private String timegap;
	private String sentdate;
	private String intendid;
	private String intendto;
	private String uid;
	private boolean forcemsg;
	private String casname;
	private String fontcolordisplay;
	private String bgcolordisplay;
	public MessageHistoryReporDTO(String messagecontent, boolean deletemsg, boolean scrollmsg, String languagetype,
			String fontcolor, String bgcolor, String repeatfor, String duration, String transparency, String timegap,
			String sentdate, String intendid, String intendto, String uid, boolean forcemsg, String casname,
			String fontcolordisplay, String bgcolordisplay) {
		super();
		this.messagecontent = messagecontent;
		this.deletemsg = deletemsg;
		this.scrollmsg = scrollmsg;
		this.languagetype = languagetype;
		this.fontcolor = fontcolor;
		this.bgcolor = bgcolor;
		this.repeatfor = repeatfor;
		this.duration = duration;
		this.transparency = transparency;
		this.timegap = timegap;
		this.sentdate = sentdate;
		this.intendid = intendid;
		this.intendto = intendto;
		this.uid = uid;
		this.forcemsg = forcemsg;
		this.casname = casname;
		this.fontcolordisplay = fontcolordisplay;
		this.bgcolordisplay = bgcolordisplay;
	}
	
	
	
	
}
