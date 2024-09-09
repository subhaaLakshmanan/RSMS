package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.OperatorDTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateLcoMembershipRequest {
	@NotEmpty(message = "role is required")
	private String role;
	@NotEmpty(message = "username is required")
	private String username;
	@NotNull(message = "lcogroupid is required")
	private int lcogroupid;
	@NotEmpty(message = "lcomembership is required")
	private List<OperatorDTO> lcomembershiplist;
}
