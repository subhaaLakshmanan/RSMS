package com.ridsys.rsms.request;

import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChannelUpdateRequest {
	@NotNull(message = "channel id is is must")
	private Integer channel_id;
	@NotBlank(message="channel name is must")
	private String channel_name;
	@NotNull(message="service id is must")
	private Integer service_id;
	@NotNull(message="broadcaster id is must")
	private Integer broadcaster_id;
//	@NotNull(message="distributor id is must")
//	private Integer distributor_id;
	@NotNull(message="category id is must")
	private Integer category_id;
	@NotNull(message="inr amount is must")
	private Double inr_amt;
	@NotNull(message="channel type id is must")
	private Integer channel_type_id;
	@NotNull(message = "isactive is must")
	private Boolean isactive;
	@NotNull(message="product id is must")
	private Integer product_id;
	@NotNull(message="customer amount is must")
	private Double customer_amount;//commission
	@NotBlank(message="role is must")
	private String role;
	@NotBlank(message="Username is must")
	private String username;
	@NotNull(message = "ispercentage is must")
	private Boolean ispercentage;
	
}
