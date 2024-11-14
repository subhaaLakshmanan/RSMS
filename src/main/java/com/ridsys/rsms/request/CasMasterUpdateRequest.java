package com.ridsys.rsms.request;

import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class CasMasterUpdateRequest {
	@NotEmpty(message = "casname is must")
	@NotNull(message = "casname is must")
	private String casname;
	@NotEmpty(message = "username is must")
	@NotNull(message = "username is must")
	@Size(min = 5, max = 10, message = "username minimum 5 digits and maximum 10 digits ")
	private String uname;
	@NotEmpty(message = "password is must")
	@NotNull(message = "password is must")
	@Size(min = 6, max = 12, message = "password must be 6 digits or 12 digits")
	private String password;
	@NotEmpty(message = "address is must")
	@NotNull(message = "address is must")
	private String address;
	@NotEmpty(message = "vendor is must")
	@NotNull(message = "vendor is must")
	private String vendor;
	@NotEmpty(message = "referenceurl is must")
	@NotNull(message = "referenceurl is must")
	private String referenceurl;
	@NotEmpty(message = "website is must")
	@NotNull(message = "website is must")
	private String website;
	@NotEmpty(message = "contactno is must")
	@NotNull(message = "contact is must")
	@Size(min = 10, max = 10, message = "contactno must be 10 digits")
	private String contactno;
	@NotEmpty(message = "email is must")
	@NotNull(message = "email is must")
	@Email(message = "Invalid email format")
	private String email;
	@NotEmpty(message = "serverip is must")
	@NotNull(message = "serverip is must")
	private String serverip;
	@NotNull(message = "serverport is must")
	@Min(value = 1000, message = "Server port must be at least 4 digits.")
	@Max(value = 9999, message = "Server port must be at most 4 digits.")
	private Integer serverport;
	@NotNull(message = "smartcard length is must")
	private Integer smartcardlength;
	@NotNull(message = "boxid length is must")
	private Integer boxidlength;
	@NotEmpty(message = "role is must")
	@NotNull(message = "role is must")
	private String role;
	@NotEmpty(message = "username is must")
	@NotNull(message = "username is must")
	private String username;
	@NotNull(message = "isactive is must")
	private Boolean isactive;
	@NotNull(message = "id is must")
	private Integer id;

}
