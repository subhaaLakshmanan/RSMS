package com.ridsys.rsms.request;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class UpdateUserRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotBlank(message = "uname is must")
	private String uname;
//	@NotNull(message = "role is must")
//	private Integer roleid;
	@NotNull(message = "status is must")
	private Boolean status;
	@NotNull(message = "id is must")
	private Integer id;
	@NotBlank(message = "password")
	private String password;
}
