package com.ridsys.rsms.request;

import lombok.Data;

@Data
public class CreateHybridUserRequest {
	
	private String customername;
	private String area;
	private String mobileno;
	private String username;
	private String password;
	private Long operatorid;
	private String services;
	private String role;
	private String creationbyusername;
	
}
