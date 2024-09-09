package com.ridsys.rsms.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data
public class RechargeRequest {
	@NotNull(message="operator id is required")
	private Integer operatorid;
	@NotNull(message="amount is required")
private Double amount;
	@NotNull(message = "remarks is required")
	@NotEmpty(message = "remarks is must")
private String remarks;
	@NotNull(message="Payment type id is required")
private Integer paymenttypeid;
	@NotEmpty(message = "role is must")
private String role;
	@NotEmpty(message = "username is must")
private String username;

}
