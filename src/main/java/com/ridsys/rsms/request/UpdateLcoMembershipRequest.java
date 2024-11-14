package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.OperatorDTO;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateLcoMembershipRequest {
	@NotBlank(message = "role is required")
	private String role;
	@NotBlank(message = "username is required")
	private String username;
	@NotNull(message = "lcogroupid is required")
	private int lcogroupid;
	@NotEmpty(message = "lcomembership is required")
	@NotNull(message = "lcomembership is required")
	private List<OperatorDTO> lcomembershiplist;
}
