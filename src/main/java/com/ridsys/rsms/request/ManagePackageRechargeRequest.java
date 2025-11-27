package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.PackageMasterDTO;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;
@Data
public class ManagePackageRechargeRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "plan type is must")
	private Integer plantype;
	@NotNull(message = "type is must")
	private Integer type;
	@NotBlank(message = "plan  is must")
	private String plan;
	@NotBlank(message = "smartcard is must")
	private String smartcard;
	@NotNull(message = "retailerid is must")
	private Integer retailerid;
	@NotEmpty(message="manage pack list is must")
	private List<PackageMasterDTO> managepacklist;
	@NotEmpty(message="select pack list is must")
	private List<PackageMasterDTO> selectedpacklist;
	@NotNull(message = "iscollected is must")
	private Boolean iscollected;
	@NotEmpty(message="comment is must")
	private String comment;
	@NotNull(message = "dueamount is must")
	private double dueamount;
	@NotNull(message = "paidamount is must")
	private double paidamount;
	@NotBlank(message = "androidid is must")
	private String android_id;
	@NotBlank(message="deviceid is must")
	private String device_id;
	@NotNull(message = "uitype is must")
	private Integer ui_type;
	@NotNull(message="billtype is must")
	private Integer billtype;
	
}
