package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.SubscriberDetails;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BulkPackageUpdationRequest {
	@NotEmpty(message = "role is must")
	private String role;
	@NotEmpty(message = "username is must")
	private String username;
	@NotNull(message = "expired subscriber list is must")
	private List<SubscriberDetails> expiredsubscriberlist;
	@NotNull(message = "plan type is must")
	private Integer plantype;
	@NotNull(message = "package id is must")
	private Integer packageid;
	@NotNull(message = "operatorid is must")
	private Integer operatorid;
	private Boolean isallpack;

}
