package com.ridsys.rsms.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class TaxMasterUpdateRequest {
	@NotBlank(message = "taxname is must")
	@Size(min = 5,max = 10,message = "taxname length maximum 10 digits")
	private String taxname;
	@NotBlank(message = "taxtype is must")
	private String taxtype;
	@NotNull(message = "percentage is must")
	private Double percentage;
	@NotNull(message = "taxapplicable is must")
	private Boolean taxapplicable;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "id is must")
	private Integer id;
	@NotNull(message = "isdelete is must")
	private Boolean isdelete;
}
