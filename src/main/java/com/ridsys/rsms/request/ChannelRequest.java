package com.ridsys.rsms.request;

import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChannelRequest {
private int channel_id;
@NotBlank(message="channel name is must")
private String channel_name;
private MultipartFile channel_logo;
@NotNull(message="channel freq not empty")
private Double channel_freq;
@NotBlank(message="channel desc is must")
private String channel_desc;
@NotNull(message="ts id is must")
private Integer ts_id;
@NotNull(message="service id is must")
private Integer service_id;
@NotNull(message="broadcaster rate is must")
private Integer broadcaster_rate;
@NotNull(message="broadcaster id is must")
private Integer broadcaster_id;
@NotNull(message="distributor id is must")
private Integer distributor_id;
@NotNull(message="category id is must")
private Integer category_id;
@NotNull(message="inr amount is must")
private Double inr_amt;
@NotNull(message="channel type id is must")
private Integer channel_type_id;
private boolean isactive;
@NotNull(message = "ispaid is must")
private Boolean ispaid;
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
@NotNull(message = "type is must")
private Boolean type;

	
}
