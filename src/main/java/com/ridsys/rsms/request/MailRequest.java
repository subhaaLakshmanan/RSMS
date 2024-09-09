package com.ridsys.rsms.request;

import java.util.Date;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class MailRequest {
	@NotNull
	private String intendto;
	@NotNull
	private String intendid;
	@NotNull
	private String sender;
	@NotNull
	private String mailtitle;
	@NotNull
	private String message;
	private Date expirydate;
	private boolean isresend;
	@NotNull
	private int castype;
	private int d_type;
	private String role;
	private String username;
}
