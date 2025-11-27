package com.ridsys.rsms.request;



import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubscriptionActivation {

	@NotBlank(message = "role is required")
	private String role;

	@NotBlank(message = "username is required")
	private String username;
	@NotNull(message = "packageid is required")
	private Integer packageid;

	@NotNull(message = "Recharge Type name cannot be empty")
	private Integer plantype;

	@NotBlank(message = "plan is required")
	private String plan;

	@NotBlank(message = "smartcard is required")
	private String smartcard;
	@NotNull(message = "billtype is required")
	private Integer billtype;
	@NotNull(message = "due amount is required")
	private Double dueamt;
	@NotNull(message = "paid amount is required")
	private Double paidamt;
	@NotNull(message = "type is required")
	private Integer type;//get subscriber information type
	@NotNull(message="retailerid")
	private Integer retailerid;
	@NotNull(message = "iscollected")
	private Boolean iscollected;
	private String useragentremarks;
	@NotBlank(message = "comments")
	private String comments;
	@NotNull(message = "uitype is must")
	private Integer ui_type;
	@NotBlank(message = "androidid is must")
	private String android_id;
	@NotBlank(message = "deviceid is must")
	private String device_id;
	
}
