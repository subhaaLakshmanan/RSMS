package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.ridsys.rsms.DTO.PackageMasterDTO;

import lombok.Data;

@Data
public class ReferenceRequest {
	@NotEmpty(message = "Please Select atleast one Package")
private List<PackageMasterDTO> baselist;
	@NotNull(message = "castype is must")
private Integer castype;
	@NotEmpty(message = "role is must")
private String role;
	@NotEmpty(message = "username is must")
private String username;
	@NotNull(message = "type is must")
private Integer type;

}
