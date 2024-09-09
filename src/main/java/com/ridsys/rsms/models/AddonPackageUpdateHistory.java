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
@Table(name="addonpackage_update_history")
public class AddonPackageUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="addon_package_id")
	private int addon_package_id;
	@Column(name="addon_package_logo_pre")
	private String addon_package_logo_pre;
	@Column(name="addon_package_logo_cur")
	private String addon_package_logo_cur;
	@Column(name="addon_channel_list_pre")
	private String addon_channel_list_pre;
	@Column(name="addon_channel_list_cur")
	private String addon_channel_list_cur;
	@Column(name="addon_package_rate_pre")
	private double addon_package_rate_pre;
	@Column(name="addon_package_rate_cur")
	private double addon_pcakage_rate_cur;
	@Column(name="addon_package_desc_pre")
	private String addon_package_desc_pre;
	@Column(name="addon_package_desc_cur")
	private String addon_package_desc_cur;
	@Column(name="addon_package_name_pre")
	private String addon_package_name_pre;
	@Column(name="addon_package_name_cur")
	private String addon_pacakge_name_cur;
	@Column(name="updated_date")
	private String updated_date;
	@Column(name="mso_id")
	private int mso_id;
	@Column(name="created_date")
	private String created_date;
	@Column(name="broadcaster_id_pre")
	private int broadcaster_id_pre;
	@Column(name="broadcaster_id_cur")
	private int broadcaster_id_cur;
	public AddonPackageUpdateHistory(String addon_pacakge_name_cur, String addon_package_name_pre, String addon_package_desc_cur,
			String addon_package_desc_pre, int addon_package_id,double addon_pcakage_rate_cur,double addon_package_rate_pre,
			int broadcaster_id_cur,int broadcaster_id_pre, 
			 String created_date) {
		super();
		this.addon_package_id = addon_package_id;
		this.addon_package_rate_pre = addon_package_rate_pre;
		this.addon_pcakage_rate_cur = addon_pcakage_rate_cur;
		this.addon_package_desc_pre = addon_package_desc_pre;
		this.addon_package_desc_cur = addon_package_desc_cur;
		this.addon_package_name_pre = addon_package_name_pre;
		this.addon_pacakge_name_cur = addon_pacakge_name_cur;
		this.created_date = created_date;
		this.broadcaster_id_pre = broadcaster_id_pre;
		this.broadcaster_id_cur = broadcaster_id_cur;
	}
	
	public AddonPackageUpdateHistory(String addon_pacakge_name_cur, String addon_package_name_pre, String addon_package_desc_cur,
			String addon_package_desc_pre, int addon_package_id,double addon_pcakage_rate_cur,double addon_package_rate_pre,
			int broadcaster_id_cur,int broadcaster_id_pre, 
			 String created_date,String addon_channel_list_cur,String addon_channel_list_pre) {
		super();
		this.addon_package_id = addon_package_id;
		this.addon_package_rate_pre = addon_package_rate_pre;
		this.addon_pcakage_rate_cur = addon_pcakage_rate_cur;
		this.addon_package_desc_pre = addon_package_desc_pre;
		this.addon_package_desc_cur = addon_package_desc_cur;
		this.addon_package_name_pre = addon_package_name_pre;
		this.addon_pacakge_name_cur = addon_pacakge_name_cur;
		this.created_date = created_date;
		this.broadcaster_id_pre = broadcaster_id_pre;
		this.broadcaster_id_cur = broadcaster_id_cur;
		this.addon_channel_list_cur=addon_channel_list_cur;
		this.addon_channel_list_pre=addon_channel_list_pre;
	}
	
}
