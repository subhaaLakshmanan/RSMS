package com.ridsys.rsms.request;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.web.multipart.MultipartFile;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class PackageRequest {
	
//	private int package_id;
	@NotNull
	private String package_name;
	@NotNull
	private String package_desc;
	@NotNull
	private MultipartFile package_logo;
//	private String channel_list;
	@NotNull
	private double package_rate;
	private boolean isactive;
	private String created_date;
//	private int mso_id;
	@NotNull
	private int order_id;
	@NotNull
	private boolean ispercentage;
//	private String updated_date;
//	private String operator_list;
//	private int display_order;
//	private boolean is_fta;
	@NotNull
	private double tax_amount;
	@NotNull
	private double customer_amount;//mrp
	@NotNull
	private double mso_amount;
	@NotNull
	private double commission;
//	private int lco_group_id;
	private String role;
	private String username;
	
}
