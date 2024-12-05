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
import lombok.Data;

@Data
public class SubscriberCreateRequest {
	@NotNull(message = "Customer name not empty")
	@NotEmpty(message = "customer name is must")
	private String customername;
	@NotNull(message = "Customer last name not empty")
	@NotEmpty(message = "customer last name is must")
	private String customernamelast;
	@NotNull(message = "father name not empty")
	@NotEmpty(message = "father name is must")
	private String fathername;
	@NotNull(message = "date of birth not empty")
	private Date dateofbirth;
	@NotNull(message = "Email not empty")
	@NotEmpty(message = "email is must")
	@Email(message = "email should be valid")
	private String email;
	@NotNull(message = "Address  not empty")
	@NotEmpty(message = "Address name is must")
	private String address;
	@NotNull(message = "Install address  not empty")
	@NotEmpty(message = "Install address is must")
	private String installaddress;
	@NotNull(message = "Mobile number cannot be empty")
	@NotEmpty(message = "Mobile number is must")
	@Pattern(regexp = "^\\d{10}$", message = "Mobile number must be 10 digits")
	private String mobileno;
	@NotNull(message = "Landline number cannot be empty")
	@NotEmpty(message = "Landline number is must")
	@Pattern(regexp = "^\\d{10}$", message = "Land line number must be 10 digits")
	private String landlineno;
	@NotNull(message = "idproof is not empty")
	@NotEmpty(message = "idproof is must")
	private String idproof;
	@NotNull(message = "idproof id is not zero")
	private Integer idprooftypeid;
	@NotNull(message = "address proof id is not zero")
	private Integer addressprooftypeid;
	@NotNull(message = "Address proof is not empty")
	@NotEmpty(message = "Address proof is must")
	private String addressproof;
	@NotNull(message = "areaid is not zero")
	private Integer areaid;
	@NotNull(message = "streetid is not zero")
	private Integer streetid;
	@NotNull(message = "operatorid is not zero")
	private Integer operatorid;
//	@NotNull(message = "casformid is not empty")
//	@NotEmpty(message = "casformid  is must")
	private String casformid;
	@NotNull(message = "Form submissiondate not empty")
	@NotEmpty(message = "form submissiondate is must")
	private String formsubmissiondate;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;

}
