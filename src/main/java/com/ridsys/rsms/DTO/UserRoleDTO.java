package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class UserRoleDTO {

	private Long id;
	private String username;
	private String password;
	private String email;
	private String rolename;
	private String expirydate;
	private boolean isactive;
	private String statusdisplay;
	private String createddate;
	public UserRoleDTO(Long id, String username, String password, String email, String rolename, String expirydate,
			boolean isactive, String statusdisplay, String createddate) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.email = email;
		this.rolename = rolename;
		this.expirydate = expirydate;
		this.isactive = isactive;
		this.statusdisplay = statusdisplay;
		this.createddate = createddate;
	}
	
	
}
