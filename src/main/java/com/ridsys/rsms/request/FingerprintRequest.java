package com.ridsys.rsms.request;

import javax.persistence.Column;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class FingerprintRequest {
	@NotBlank(message = "intendid is must")
	@Size(min = 1,max = 20,message = "intendid miminum value is 1 maxmimum value is 20")
	private String intendid;
	private String position;
	@NotBlank(message = "bgcolor is must")
	private String bgcolor;
	@NotBlank(message = "fontsize is must")
	private String fontsize;
	@NotBlank(message = "fontcolor is must")
	private String fontcolor;
	@NotBlank(message = "duration is not null")
	private String duration;
	@NotBlank(message = "repeatfor is not null")
	private String repeatfor;
	@NotNull(message = "castype is must")
	private Integer castype;
	@NotNull(message = "servicedis is not null")
	private Integer serviceid=0;
	@NotBlank(message = "transparancy is must")
	private String transparancy;
	@NotBlank(message = "fptype is must")
	private String fptype;
	@NotBlank(message = "type is must")
	private String type;
	@NotBlank(message = "intendto is must")
	private String intendto;
	@NotNull(message = "isforce is not null")
	private Boolean isforce=false;
	@NotBlank(message = "positiontype is must")
	private String positiontype;
	@NotNull(message = "x value")
	private Integer x=0;
	@NotNull(message = "y value")
	private Integer y=0;
	@NotBlank(message = "font_style is not null")
	private String font_style;
	@NotNull(message = "showstyle is not null")
	private Integer showstyle=0;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotBlank(message = "timegap is must")
	private String timegap;
	private String display_status;
	private Boolean visible=false;
	@NotBlank(message = "hh is must")
	private String hh;
	@NotBlank(message = "mm is must")
	private String mm;
	@NotBlank(message = "ss is must")
	private String ss;
	private String message;

}
