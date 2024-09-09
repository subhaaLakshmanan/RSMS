package com.ridsys.rsms.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AreaRequest {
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
	private int id;
	private boolean isactive;
}
