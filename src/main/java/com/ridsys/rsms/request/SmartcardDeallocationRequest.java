package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class SmartcardDeallocationRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotEmpty(message = "Idlist is must")
	private List<Integer> id;
}
