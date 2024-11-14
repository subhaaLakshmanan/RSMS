package com.ridsys.rsms.request;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class ScrollVersionRequest {
	@NotNull(message = "castype is must")
	private Integer castype;
	@NotNull(message = "isforce is must")
	private Boolean isforce;
	@NotNull(message = "intendto is must")
	@NotEmpty(message = "intendto is must")
	private String intendto;
	@NotNull(message = "intendid is must")
	@NotEmpty(message = "intendid is must")
	private String intendid;
	private int serviceid;
//	private String scrollmsg;
	@NotEmpty(message = "scrollfontsize is must")
	@NotNull(message = "scrollfontsize is must")
	private String scrollfontsize;
	@NotEmpty(message = "scrollposition is must")
	@NotNull(message = "scrollposition is must")
	private String scrollposition;
//	private int scrollversion;
	@NotNull(message = "scrollcolor is must")
	@NotEmpty(message = "scrollcolor is must")
	private String scrollcolor;
	@NotNull(message = "scrollbgcolor is must")
	@NotEmpty(message = "scrollbgcolor is must")
	private String scrollbgcolor;
//	private String createddate;
//	private String updateddate;
	@NotNull(message = "repeatfor is must")
	@NotEmpty(message = "repeatfor is must")
	private String repeatfor;
	@NotNull(message = "transparency is must")
	@NotEmpty(message = "transparency is must")
	private String transparency;
	@NotNull(message = "duration is must")
	@NotEmpty(message = "duration is must")
	private String duration;

//	private String frequency;
	@NotNull(message = "timegap is must")
	@NotEmpty(message = "timegap is must")
	private String timegap;
	private String languagetype;
	@NotNull(message = "message is must")
	@NotEmpty(message = "message is must")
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
