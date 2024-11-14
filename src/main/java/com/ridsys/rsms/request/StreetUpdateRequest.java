package com.ridsys.rsms.request;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class StreetUpdateRequest {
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
	@NotNull(message = "isdelete is must")
	private Boolean isdelete;
	@NotNull(message = "id is must")
	private Integer id;
}
