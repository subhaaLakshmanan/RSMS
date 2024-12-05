package com.ridsys.rsms.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;
@Data
public class RechargeRequest {
	@NotNull(message="operator id is required")
	private Integer operatorid;
	@NotNull(message="amount is required")
private Double amount;
	@NotBlank(message = "remarks is required")
private String remarks;
	@NotNull(message="Payment type id is required")
private Integer paymenttypeid;
	@NotBlank(message = "role is must")
private String role;
	@NotBlank(message = "username is must")
private String username;

}
