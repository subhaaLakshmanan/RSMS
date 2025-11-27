package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


import lombok.Data;

@Data
public class BulkFirsttimeActivationRequest {
	
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "smartcard list is must")
	private List<String> smartcardlist;
	@NotNull(message = "Select packageid")
	private Integer packageid;
	@NotNull(message = "type is must")
	private Integer type;
	@NotNull(message = "plan type is must")
	private Integer plantype;
	@NotBlank(message = "plan is must")
	private String plan;
	@NotNull(message = "retailerid is required")
	private Integer retailerid;

}
