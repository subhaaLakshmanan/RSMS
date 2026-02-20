package com.ridsys.rsms.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class SublcoUpdateRequest {
	@NotEmpty(message = "retailername is must")
	@NotNull(message = "retailername is must")
	private String retailername;
	@NotEmpty(message = "address is must")
	@NotNull(message = "address is must")
	private String address;
	@NotEmpty(message = "password is must")
	@NotNull(message = "password is must")
	private String password;
	@NotEmpty(message = "contactno is must")
	@NotNull(message = "contactno is must")
	@Size(min = 10, max = 10, message = "contactno is 10 digits")
	private String contactno;
	@NotEmpty(message = "contactno2  is must")
	@NotNull(message = " contactno2 is must")
	@Size(min = 10, max = 10, message = "alternate mobile is 10 digits")
	private String contactno2;
	@NotEmpty(message = "role is must")
	@NotNull(message = "username is must")
	private String role;
	@NotEmpty(message = "username is must")
	@NotNull(message = "username is must")
	private String username;
	@NotNull(message = "operatorid is must")
	private Integer operatorid;
	@NotNull(message = "retailerid is must")
	private Integer retailerid;
	@NotBlank(message = "userid is  must")
	private String userid;
	@NotNull(message = "isactive is must")
	private Boolean isactive;
	private boolean ishybrid=false;
}
