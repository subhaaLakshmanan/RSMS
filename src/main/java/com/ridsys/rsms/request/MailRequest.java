package com.ridsys.rsms.request;

import java.util.Date;



import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class MailRequest {
	@NotBlank(message = "intendto is must")
	private String intendto;
	@NotBlank(message = "intendid is must")
	private String intendid;
	@NotBlank(message = "sender is must")
	private String sender;
	@NotBlank(message = "mailtitle is must")
	private String mailtitle;
	@NotBlank(message = "message is must")
	private String message;
	private Date expirydate;
	@NotNull(message = "isresend is must")
	private Boolean isresend;
	@NotNull(message = "castype is must")
	private Integer castype;
	@NotNull(message = "dtype is must")
	private Integer d_type;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
}
