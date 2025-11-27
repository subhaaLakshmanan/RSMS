package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class SetDefectiveSmartcardRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotEmpty(message = "id is must")
	private List<Integer> id;
	@NotBlank(message = "remarks is must")
	private String remarks;
}
