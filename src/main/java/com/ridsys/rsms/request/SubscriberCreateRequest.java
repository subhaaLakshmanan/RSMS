package com.ridsys.rsms.request;

import java.time.LocalDate;
import java.util.Date;


//import javax.validation.constraints.NotEmpty;
//import javax.validation.constraints.Pattern;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SubscriberCreateRequest {
	@NotNull(message = "Customer name not empty")
	private String customername;
	@NotNull(message = "Customer last name not empty")
	private String customernamelast;
	@NotNull(message = "father name not empty")
	private String fathername;
	@NotNull(message = "date of birth not empty")
	private Date dateofbirth;
	@NotNull(message = "Email not empty")
	@Email(message = "email should be valid")
	private String email;
	@NotNull(message = "Address  not empty")
	private String address;
	@NotNull(message = "Install address  not empty")
	private String installaddress;
	@NotNull(message = "Mobile number cannot be empty")
	@Pattern(regexp = "^\\d{10}$", message = "Mobile number must be 10 digits")
	private String mobileno;
	@NotNull(message = "Landline number cannot be empty")
	@Pattern(regexp = "^\\d{11}$", message = "Land line number must be 11 digits")
	private String landlineno;
	@NotNull(message = "idproof is not empty")
	private String idproof;
	@NotNull(message = "idproof id is not zero")
	private int idprooftypeid;
	@NotNull(message = "address proof id is not zero")
	private int addressprooftypeid;
	@NotNull(message = "Address proof is not empty")
	private String addressproof;
	@NotNull(message = "areaid is not zero")
	private int areaid;
	@NotNull(message = "streetid is not zero")
	private int streetid;
	@NotNull(message = "operatorid is not zero")
	private int operatorid;
	@NotNull(message = "casformid is not empty")
	private String casformid;
	@NotNull(message = "Form submissiondate not empty")
	private String formsubmissiondate;
}
