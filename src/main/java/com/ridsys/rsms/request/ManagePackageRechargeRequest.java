package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.PackageMasterDTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data
public class ManagePackageRechargeRequest {
	@NotEmpty(message = "role is must")
	private String role;
	@NotEmpty(message = "username is must")
	private String username;
	@NotNull(message = "plan type is must")
	private Integer plantype;
	@NotNull(message = "type is must")
	private Integer type;
	@NotNull(message = "plan  is must")
	private String plan;
	@NotEmpty(message = "smartcard is must")
	private String smartcard;
	@NotNull(message = "retailerid is must")
	private Integer retailerid;
	@NotEmpty(message="manage pack list is must")
	private List<PackageMasterDTO> managepacklist;
	@NotEmpty(message="select pack list is must")
	private List<PackageMasterDTO> selectedpacklist;
	@NotNull(message = "iscollected is must")
	private Boolean iscollected;
}
