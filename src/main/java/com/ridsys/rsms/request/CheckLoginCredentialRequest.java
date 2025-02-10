package com.ridsys.rsms.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class CheckLoginCredentialRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotBlank(message = "userid is must")
	private String userid;
	@NotBlank(message = "password is must")
	private String password;
	@NotNull(message = "type is must")
	private int type;

}
