package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.models.PackageMaster;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;
@Data
public class AddAddonSmartcardRequest {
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
	@NotEmpty(message="manage pack list is must")
	private List<PackageMaster> addonlist;
	@NotNull(message=" iscollected is must")
	private Boolean iscollected;
	@NotNull(message = "dueamount is must")
	private Double dueamount;
	@NotNull(message = "paidamount is must")
	private Double paidamount;
	@NotBlank(message = "androidid is must")
	private String android_id;
	@NotBlank(message = "deviceid is must")
	private String device_id;
	@NotNull(message = "uitype is must")
	private Integer ui_type;
	@NotBlank(message = "comments")
	private String comments;
	@NotNull(message = "billtype is must")
	private Integer billtype;
	
	
}
