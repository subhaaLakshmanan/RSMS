package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="package_update_history")
public class PackageUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="package_id")
	private int package_id;
	@Column(name="package_logo_pre")
	private String package_logo_pre;
	@Column(name="package_logo_cur")
	private String package_logo_cur;
	@Column(name="channel_list_pre")
	private String channel_list_pre;
	@Column(name="channel_list_cur")
	private String channel_list_cur;
	@Column(name="package_rate_pre")
	private double package_rate_pre;
	@Column(name="package_rate_cur")
	private double package_rate_cur;
	@Column(name="package_desc_pre")
	private String package_desc_pre;
	@Column(name="package_desc_cur")
	private String package_desc_cur;
	@Column(name="updated_date")
	private String updated_date;
	@Column(name="package_name_pre")
	private String package_name_pre;
	@Column(name="package_name_cur")
	private String package_name_cur;
	@Column(name="mso_id")
	private int mso_id;
	@Column(name="created_date")
	private String created_date;
	public PackageUpdateHistory(String package_name_pre, String package_name_cur,String package_desc_pre, String package_desc_cur,String package_logo_pre, String package_logo_cur,
			double package_rate_pre, double package_rate_cur,int package_id, 
			String channel_list_pre, String channel_list_cur, 
			 			String created_date) {
		super();
		this.package_id = package_id;
		this.package_logo_pre = package_logo_pre;
		this.package_logo_cur = package_logo_cur;
		this.channel_list_pre = channel_list_pre;
		this.channel_list_cur = channel_list_cur;
		this.package_rate_pre = package_rate_pre;
		this.package_rate_cur = package_rate_cur;
		this.package_desc_pre = package_desc_pre;
		this.package_desc_cur = package_desc_cur;
		this.package_name_pre = package_name_pre;
		this.package_name_cur = package_name_cur;
		this.created_date = created_date;
	}
	

}
