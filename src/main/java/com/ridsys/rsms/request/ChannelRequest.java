package com.ridsys.rsms.request;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChannelRequest {
private int channel_id;
@NotNull(message="channel name is must")
private String channel_name;
@NotNull(message="channel logo is must")
private MultipartFile channel_logo;
@NotNull(message="channel freq not empty")
private double channel_freq;
@NotNull(message="channel desc is must")
private String channel_desc;
@NotNull(message="ts id is must")
private int ts_id;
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
private boolean isactive;
private boolean ispaid;
@NotNull(message="product id is must")
private int product_id;
@NotNull(message="customer amount is must")
private double customer_amount;//commission
@NotNull(message="role is must")
private String role;
@NotNull(message="Username is must")
private String username;
private boolean ispercentage;


	
}
