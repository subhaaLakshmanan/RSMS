package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.LcoCommissionDTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddMembershipRequest {

	@NotEmpty(message = "role is required")
	private String role;
	@NotEmpty(message = "username is required")
	private String username;
	@NotNull(message = "product type is required")
	private int producttype;
	@NotNull(message = "lcogroupid is required")
	private int lcogroupid;
	@NotEmpty(message = "lco commission list is required")
	private List<LcoCommissionDTO> lcocommissionlist;
}
