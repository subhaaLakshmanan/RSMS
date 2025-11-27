package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.SubscriberDetails;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BulkPackageUpdationRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "expired subscriber list is must")
	private List<SubscriberDetails> expiredsubscriberlist;
	@NotNull(message = "plan type is must")
	private Integer plantype;
	@NotNull(message = "package id is must")
	private Integer packageid;
	@NotNull(message = "operatorid is must")
	private Integer operatorid;
	@NotBlank(message="plan is must")
	private String plan;
	@NotNull(message="retaileris is must")
	private Integer retailerid;
	
	
//	@NotNull(message = "castype")
//	private Integer castype;
//	private Boolean isallpack;

}
