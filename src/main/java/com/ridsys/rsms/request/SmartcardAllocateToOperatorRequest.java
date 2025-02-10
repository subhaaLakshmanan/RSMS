package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.RequestParam;

import lombok.Data;

@Data
public class SmartcardAllocateToOperatorRequest {
@NotNull(message = "smartcardlist is must")
	private List<String> smartcardlist;
@NotBlank(message = "role is must")
private String role;
@NotBlank(message = "username is must")
private String username;
@NotNull(message = "isemi")
private Boolean isemi;
@NotNull(message = "totalamount is must")
private Double totalamount;
@NotNull(message = "operatoris is mut")
private Integer operatorid;
	
//	@RequestParam @NotEmpty(message = "smartcardlist is must") List<String> smartcardlist,
//	@RequestParam @NotBlank(message = "role is must") String role,
//	@RequestParam @NotBlank(message = "username is must") String username,
//	@RequestParam @NotNull(message = "isemi is must") Boolean isemi,
//	@RequestParam @NotNull(message = "totalamount is must") Double totalamount,
//	@RequestParam @NotNull(message = "Operatorid is must") Integer operatorid) {
	
}
