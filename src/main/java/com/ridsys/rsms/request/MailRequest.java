package com.ridsys.rsms.request;

import java.util.Date;



import javax.persistence.Column;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class MailRequest {
	@NotNull(message = "intendto is must")
	@NotEmpty(message = "intendto is must")
	private String intendto;
	@NotNull(message = "intendid is must")
	@NotEmpty(message = "intendid is must")
	private String intendid;
	@NotNull(message = "sender is must")
	@NotEmpty(message="sender is must")
	private String sender;
	@NotNull(message = "mailtitle is must")
	@NotEmpty(message = "mailtitle is must")
	private String mailtitle;
	@NotNull(message = "message is must")
	@NotEmpty(message = "message is must")
	private String message;
	private Date expirydate;
	@NotNull(message = "isresend is must")
	private Boolean isresend;
	@NotNull(message = "castype is must")
	private Integer castype;
	@NotNull(message = "dtype is must")
	private Integer d_type;
	@NotNull(message = "role is must")
	@NotEmpty(message="role is must")
	private String role;
	@NotNull(message = "username is must")
	@NotEmpty(message="username is must")
	private String username;
}
