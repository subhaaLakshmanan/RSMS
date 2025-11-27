package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;

@Data
public class UserData {
	private String customername;
    private String area;
    private long mobilephone;
    private String username;
    private String password;
    private long hybridid;
    private String services;
    private String mobileno;
    
        
	public UserData(String customername, String area, String mobileno, String username, String password, long hybridid,
			String services) {
		super();
		this.customername = customername;
		this.area = area;
		this.mobilephone = Long.parseLong(mobileno);
		this.username = username;
		this.password = password;
		this.hybridid = hybridid;
		this.services = services;
		
	}
    
    
}
