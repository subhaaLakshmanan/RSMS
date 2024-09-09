package com.ridsys.rsms.request;


import org.antlr.v4.runtime.misc.NotNull;

import lombok.Data;

@Data
public class ScrollVersionRequest {
	@NotNull
	private int castype;
	@NotNull
	private boolean isforce;
	@NotNull
	private String intendto;
	@NotNull
	private String intendid;
	private int serviceid;
//	private String scrollmsg;
	private String scrollfontsize;
	private String scrollposition;
//	private int scrollversion;
	private String scrollcolor;
	private String scrollbgcolor;
//	private String createddate;
//	private String updateddate;
	private String repeatfor;
	private String transparency;
	@NotNull
	private String duration;
	
//	private String frequency;
	@NotNull
	private String timegap;
	private String languagetype;
	@NotNull
	private String message;
//	private boolean isdelete;
//	private boolean isresend;
	
	
	private String marque;
	private java.util.Date e_date;
//	private Time s_time;
//	private Time e_time;
	
	private String role;
	private String username;

}
