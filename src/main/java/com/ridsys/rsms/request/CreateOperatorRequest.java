package com.ridsys.rsms.request;



import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOperatorRequest {
	@NotBlank(message = "operator name is must")
	private String operatorname;
	@NotBlank(message = "address is must")
	private String address;
	@NotBlank(message = "area is must")
	private String area;
	@NotBlank(message = "State is must")
	private String state;
	@NotNull(message = "pincode is must")
	private String pincode;
	@NotNull(message = "contact number is must")
	private String contactnumber1;
	@NotNull
	private String contactnumber2;
	@Email(message = "email valid email format")
	@NotBlank(message = "mail is must")
	private String mail;
	@NotBlank(message = "name header is must")
	private String nameheader;
	@NotNull(message = "lco business id is must")
	private Integer lcobusinessid;
	@NotBlank(message = "userid is must")
	private String userid;
	@NotBlank(message = "passwor is must")
	private String password;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	private boolean ishybrid=false;

}
