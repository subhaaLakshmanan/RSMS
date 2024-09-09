package com.ridsys.rsms.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StreetRequest {
	@NotEmpty(message = "street name is must")
	@NotNull(message = "street name is must")
	private String streetname;
	@NotNull(message = "areaid is must")
	private Integer areaid;
	@NotNull(message = "role is must")
	@NotEmpty(message = "role  is must")
	private String role;
	@NotNull(message = "username is must")
	@NotEmpty(message = "username is must")
	private String username;
	private boolean isactive;
	private int id;
}
