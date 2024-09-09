package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.PackageMasterDTO;

import lombok.Data;

@Data
public class ReferenceRequest {
private List<PackageMasterDTO> baselist;
private int castype;
private String role;
private String username;
private int type;

}
