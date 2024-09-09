package com.ridsys.rsms.request;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddonRequest {
	private int id;
	@NotNull(message = "addon package name is must")
	private String addon_package_name;
	@NotNull(message = "addon package rate is must")
	private double addon_package_rate;
	@NotNull(message = "addon package description is must")
	private String addon_package_description;
//	private MultipartFile addon_package_logo;
	@NotNull(message = "order id is must")
	private int order_id;
	@NotNull(message = "broadcaster id is must")
	private int broadcaster_id;
	@NotNull(message = "role is must")
	private String role;
	@NotNull(message = "username is must")
	private String username;
	@NotNull(message = "ispercentage is must")
	private boolean ispercentage;
	@NotNull(message = "tax amount is must")
	private double tax_amount;
	@NotNull(message = "customer amount is must")
	private double customer_amount;// mrp
	@NotNull(message = "mso amount is must")
	private double mso_amount;
	@NotNull(message = "commission is must")
	private double commission;

}
