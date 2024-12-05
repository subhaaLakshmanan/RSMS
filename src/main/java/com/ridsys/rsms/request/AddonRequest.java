package com.ridsys.rsms.request;




import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddonRequest {
	private int id;
	@NotBlank(message = "addon package name is must")
	private String addon_package_name;
	@NotNull(message = "addon package rate is must")
	private Double addon_package_rate;
	@NotBlank(message = "addon package description is must")
	private String addon_package_description;
//	private MultipartFile addon_package_logo;
	@NotNull(message = "order id is must")
	private Integer order_id;
	@NotNull(message = "broadcaster id is must")
	private Integer broadcaster_id;
	@NotNull(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "ispercentage is must")
	private Boolean ispercentage;
	@NotNull(message = "tax amount is must")
	private Double tax_amount;
	@NotNull(message = "customer amount is must")
	private Double customer_amount;// mrp
	@NotNull(message = "mso amount is must")
	private Double mso_amount;
	@NotNull(message = "commission is must")
	private Double commission;

}
