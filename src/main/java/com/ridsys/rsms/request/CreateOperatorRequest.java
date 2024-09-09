package com.ridsys.rsms.request;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOperatorRequest {
	@NotNull(message = "operator name is must")
	private String operatorname;
	@NotNull(message = "address is must")
	private String address;
	@NotNull(message = "area is must")
	private String area;
	@NotNull(message = "State is must")
	private String state;
	@NotNull(message = "pincode is must")
	private String pincode;
	@NotNull(message = "contact number is must")
	private String contactnumber1;
	@NotNull
	private String contactnumber2;
	@Email(message = "email valid email format")
	@NotNull(message = "mail is must")
	private String mail;
	@NotNull(message = "name header is must")
	private String nameheader;
	@NotNull(message = "lco business id is must")
	private Integer lcobusinessid;
	@NotNull(message = "userid is must")
	private String userid;
	@NotNull(message = "passwor is must")
	private String password;
	@NotNull(message = "role is must")
	private String role;
	@NotNull(message = "username is must")
	private String username;

}
