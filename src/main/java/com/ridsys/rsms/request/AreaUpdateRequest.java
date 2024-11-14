package com.ridsys.rsms.request;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class AreaUpdateRequest {
	@NotEmpty(message = "name is must")
	@NotNull(message = "name is must")
	private String name;
	@NotNull(message = "pincode is must")
	@Min(value = 100000, message = "Pincode must be at least 6 digits")
	private Integer pincode;
	@NotNull(message = "role is must")
	@NotEmpty(message = "name is must")
	private String role;
	@NotEmpty(message = "name is must")
	@NotNull(message = "username is must")
	private String username;
	@NotNull(message = "operatorid is must")
	private Integer operatorid;
	@NotNull(message = "id is must")
	private Integer id;
	@NotNull(message = "isactive is must")
	private Boolean isdelete;
}
