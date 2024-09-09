package com.ridsys.rsms.request;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Column;
import jakarta.persistence.Transient;
import lombok.Data;

@Data
public class FingerprintRequest {
	@NotNull
	private String intendid;
	private String position;
	private String bgcolor;
	private String fontsize;
	private String fontcolor;
	private String duration;
	private String repeatfor;
	@NotNull
	private int castype;
	private int serviceid;
	private String transparancy;
	@NotNull
	private String fptype;
	@NotNull
	private String type;
	@NotNull
	private String intendto;
	private boolean isforce;
	@NotNull
	private String positiontype;
	private int x;
	private int y;
	private String font_style;
	private int showstyle;
	private String role;
	private String username;
	private String timegap;
	private String display_status;
	private boolean visible;
	private String hh;
	private String mm;
	private String ss;
	private String message;
	
}
