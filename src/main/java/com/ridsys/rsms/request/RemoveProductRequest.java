package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.models.PackageMaster;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RemoveProductRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "type is must")
	private Integer type;
	@NotBlank(message = "smartcard is must")
	private String smartcard;
	@NotNull(message = "retailerid is must")
	private Integer retailerid;
	@NotEmpty(message="remove  list is must")
	private List<PackageInformation> removeproductlist;
	
	private Boolean iscollected;
}
