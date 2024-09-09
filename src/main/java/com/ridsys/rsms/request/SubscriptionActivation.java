package com.ridsys.rsms.request;

import org.antlr.v4.runtime.misc.NotNull;

//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubscriptionActivation {

//	@NotBlank(message = "Role name cannot be empty!")
	private String role;

	@NotNull
	private int packageid;

//	@NotBlank(message = "Recharge Type name cannot be empty!")
	private int plantype;

	@NotNull
	private String plan;
//	@NotBlank(message = "Smartcard cannot be empty!")
	@NotNull
	private String smartcard;
	@NotNull
	private int billtype;
	@NotNull
	private double dueamt;
	@NotNull
	private double paidamt;
	@NotNull
	private int type;
	private String retailerid = "0";

}
