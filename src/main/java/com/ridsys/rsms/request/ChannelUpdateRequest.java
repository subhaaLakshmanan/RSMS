package com.ridsys.rsms.request;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChannelUpdateRequest {
	private int channel_id;
	@NotNull(message="channel name is must")
	private String channel_name;
	@NotNull(message="service id is must")
	private int service_id;
	@NotNull(message="broadcaster rate is must")
	private int broadcaster_rate;
	@NotNull(message="broadcaster id is must")
	private int broadcaster_id;
	@NotNull(message="distributor id is must")
	private int distributor_id;
	@NotNull(message="category id is must")
	private int category_id;
	@NotNull(message="inr amount is must")
	private double inr_amt;
	@NotNull(message="channel type id is must")
	private int channel_type_id;
	@NotNull(message = "isactive is must")
	private Boolean isactive;
	@NotNull(message="product id is must")
	private Integer product_id;
	@NotNull(message="customer amount is must")
	private Double customer_amount;//commission
	@NotNull(message="role is must")
	private String role;
	@NotNull(message="Username is must")
	private String username;
	@NotNull(message = "ispercentage is must")
	private Boolean ispercentage;
	
}
