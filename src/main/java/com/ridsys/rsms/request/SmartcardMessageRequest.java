package com.ridsys.rsms.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import lombok.Data;

@Data
public class SmartcardMessageRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotBlank(message = "message is must")
	@Size(max = 120)
	private String message;
	@NotBlank(message = "duration is must")
	private String duration;
	@NotEmpty(message = "repeat for is must")
	private String repeatfor;
	@NotEmpty(message = "timegap is must")
	private String timegap;
	@NotEmpty(message = "smartcard is must")
	private String smartcard;
	@NotNull(message = "force message is must")
	private Boolean forcemessage;
}
