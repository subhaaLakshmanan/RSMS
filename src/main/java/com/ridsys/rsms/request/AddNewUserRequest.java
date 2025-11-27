package com.ridsys.rsms.request;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class AddNewUserRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotBlank(message = "uname is must")
	private String uname;
	@NotBlank(message = "password")
	private String password;
	@NotNull(message = "role is must")
	private Integer roleid;
	@Email(message = "email should be @gmail format")
	@NotBlank(message = "email is must")
	private String email;
	@NotBlank(message = "expirydate")
	private String expirydate;
	
	
}
