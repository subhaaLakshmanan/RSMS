package com.ridsys.rsms.request;

import javax.persistence.Column;
import javax.persistence.Transient;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class FingerprintRequest {
	@NotNull(message = "intendid is must")
	@NotEmpty(message = "intendid is must")
	@Size(min = 1,max = 20,message = "intendid miminum value is 1 maxmimum value is 20")
	private String intendid;
	private String position;
	@NotNull(message = "bgcolor is must")
	@NotEmpty(message = "bgcolor is must")
	private String bgcolor;
	@NotNull(message = "fontsize is must")
	@NotEmpty(message = "fontsize is must")
	private String fontsize;
	@NotNull(message = "fontcolor is must")
	@NotEmpty(message = "fontcolor is must")
	private String fontcolor;
	private String duration;
	private String repeatfor;
	@NotNull(message = "castype is must")
	private Integer castype;
	private int serviceid;
	@NotEmpty(message = "transparancy is must")
	@NotNull(message = "transparancy is must")
	private String transparancy;
	@NotNull(message = "fptype is must")
	@NotEmpty(message = "fptype is must")
	private String fptype;
	@NotNull(message = "type is must")
	@NotEmpty(message = "type is must")
	private String type;
	@NotNull(message = "intendto is must")
	@NotEmpty(message = "intendto is must")
	private String intendto;
	private boolean isforce;
	@NotNull(message = "positiontype is must")
	@NotEmpty(message = "positiontype is must")
	private String positiontype;
	@NotNull(message = "x value")
	private Integer x;
	@NotNull(message = "y value")
	private Integer y;
	private String font_style;
	private int showstyle;
	@NotEmpty(message = "role is must")
	@NotNull(message = "role is must")
	private String role;
	@NotEmpty(message = "username is must")
	@NotNull(message = "username is must")
	private String username;
	@NotEmpty(message = "timegap is must")
	@NotNull(message = "timegap is must")
	private String timegap;
	private String display_status;
	private boolean visible;
	@NotNull(message = "hh is must")
	@NotEmpty(message = "hh is must")
	private String hh;
	@NotNull(message = "mm is must")
	@NotEmpty(message = "mm is must")
	private String mm;
	@NotNull(message = "ss is must")
	@NotEmpty(message = "ss is must")
	private String ss;
	private String message;

}
