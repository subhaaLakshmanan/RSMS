package com.ridsys.rsms.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SmartcardMessageRequest {
	@NotEmpty(message = "role is must")
	private String role;
	@NotEmpty(message = "username is must")
	private String username;
	@NotEmpty(message = "message is must")
	@Size(max = 120)
	private String message;
	@NotEmpty(message = "duration is must")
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
