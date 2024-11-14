package com.ridsys.rsms.request;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class SmartcardAllocationInventoryRequest {
	
	private String role;
	@NotNull
	private MultipartFile file;
	private String username;
	@NotNull
	private int operatorid;
	@NotNull
	private int castype;
	@NotNull
	private boolean isupload;
	

}
