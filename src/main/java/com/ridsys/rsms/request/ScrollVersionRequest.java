package com.ridsys.rsms.request;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class ScrollVersionRequest {
	@NotNull(message = "castype is must")
	private Integer castype=0;
	@NotNull(message = "isforce is must")
	private Boolean isforce=false;
	@NotBlank(message = "intendto is must")
	private String intendto;
	@NotBlank(message = "intendid is must")
	private String intendid;
	private int serviceid=0;
//	private String scrollmsg;
	@NotBlank(message = "scrollfontsize is must")
	private String scrollfontsize;
	@NotBlank(message = "scrollposition is must")
	private String scrollposition;
//	private int scrollversion;
	@NotBlank(message = "scrollcolor is must")
	private String scrollcolor;
	@NotBlank(message = "scrollbgcolor is must")
	private String scrollbgcolor;
//	private String createddate;
//	private String updateddate;
	@NotBlank(message = "repeatfor is must")
	private String repeatfor;
	@NotBlank(message = "transparency is must")
	private String transparency;
	@NotBlank(message = "duration is must")
	private String duration;

//	private String frequency;
	@NotBlank(message = "timegap is must")
	private String timegap;
	private String languagetype;
	@NotBlank(message = "message is must")
	private String message;
//	private boolean isdelete;
//	private boolean isresend;

	private String marque;
	private java.util.Date e_date;
//	private Time s_time;
//	private Time e_time;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;

}
