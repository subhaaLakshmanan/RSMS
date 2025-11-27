package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class AllocateSmartToSubscriberRequest {
	@NotEmpty(message = "role is must")
	private String role;
	@NotEmpty(message = "username is must")
	private String username;
	@NotNull(message = "subid is must")
	private Integer subid;
	@NotEmpty(message = "id is must")
	private List<Integer> id;
	@NotNull(message = "operatorid is must")
	private Integer operatorid;
}
