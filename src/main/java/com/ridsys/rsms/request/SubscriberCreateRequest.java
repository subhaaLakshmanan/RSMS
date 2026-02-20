package com.ridsys.rsms.request;

import java.time.LocalDate;
import java.util.Date;

//import javax.validation.constraints.NotEmpty;
//import javax.validation.constraints.Pattern;

import javax.persistence.Column;
import javax.persistence.Lob;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class SubscriberCreateRequest {
	
	@NotBlank(message = "Enter customer name")
	private String customername;
//	@NotBlank(message = "Enter customer last name")
	private String customernamelast;
//	@NotBlank(message = "Enter father name")
	private String fathername;
	@NotNull(message = "Select date of birth")
	private Date dateofbirth;
//	@NotBlank(message = "Enter email id")
	@Email(message = "email should be valid")
	private String email;
	@NotBlank(message = "Enter address")
	private String address;
	@NotBlank(message = "Enter Install Address")
	private String installaddress;
	@NotBlank(message = "Enter mobile number")
	@Pattern(regexp = "^\\d{10}$", message = "Mobile number must be 10 digits")
	private String mobileno;
//	@NotBlank(message = "Enter landline number")
//	@Pattern(regexp = "^\\d{10}$", message = "Land line number must be 10 digits")
	private String landlineno;
	@NotBlank(message = "Enter id proof number")
	private String idproof;
	@NotNull(message = "Select id proof")
	private Integer idprooftypeid;
	@NotNull(message = "Select address proof")
	private Integer addressprooftypeid;
	@NotBlank(message = "Enter Address proof number")
	private String addressproof;
	@NotNull(message = "Select area")
	private Integer areaid;
	@NotNull(message = "Select street")
	private Integer streetid;
	@NotNull(message = "Select operator")
	private Integer operatorid;
//	@NotNull(message = "casformid is not empty")
//	@NotEmpty(message = "casformid  is must")
	private String casformid;
	@NotBlank(message = "Select Form submissiondate")
	private String formsubmissiondate;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	
	@NotNull(message = "credentials is must")
	@JsonProperty("credential")
	private boolean credential;
//	@NotBlank(message = "userid is must")
	private String userid;
//	@NotBlank(message = "password is must")
	private String password;
	@JsonProperty("ishybrid")
	private boolean ishybrid=false;
	private boolean isiptv;
	private int number_of_device;

}
