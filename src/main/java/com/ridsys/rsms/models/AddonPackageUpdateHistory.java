package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.PackageModificationDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "AddonPackageUpdateHistory.getAddonPackageModificationByFromdateTodate", query = "select aph.addon_package_id as packageid,aph.addon_channel_list_pre as channellistpre,aph.addon_channel_list_cur as channellistcur,aph.addon_package_rate_pre as packageratepre,aph.addon_package_rate_cur as packageratecur,if(aph.updated_date is null,aph.created_date,aph.updated_date) as updateddate, aph.addon_package_name_pre as packagenamepre,aph.addon_package_name_cur as packagenamecur,coalesce(aph.created_date,'-') as createddate,ap.order_id as orderid,(SELECT CASE WHEN IFNULL(aph.addon_channel_list_pre, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') END AS channel_name FROM channel WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(aph.addon_channel_list_pre, ''))) > 0 AND IFNULL(aph.addon_channel_list_pre, '') <> '') as channelnamepre,(SELECT CASE WHEN IFNULL(aph.addon_channel_list_cur, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') END AS channel_name FROM channel WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(aph.addon_channel_list_cur, ''))) > 0 AND IFNULL(aph.addon_channel_list_cur, '') <> '') as channelnamecur,(SELECT IFNULL(CHAR_LENGTH(aph.addon_channel_list_cur) - CHAR_LENGTH(REPLACE(aph.addon_channel_list_cur, ',', '')) + 1, 0) AS numchannels) as count, IFNULL(NULLIF((SELECT GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') FROM channel  WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(aph.addon_channel_list_pre, ''))) > 0 AND FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(aph.addon_channel_list_cur, ''))) = 0), ''), 'No Channels') AS removedchannels,IFNULL(NULLIF((SELECT GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') FROM channel  WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(aph.addon_channel_list_cur, ''))) > 0 AND FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(aph.addon_channel_list_pre, ''))) = 0), ''), 'No Channels') AS addedchannels from addonpackage_update_history as aph join addonpackage ap on ap.id=aph.addon_package_id where  (date(aph.updated_date) between :fromdate and :todate or date(aph.created_date) between :fromdate and :todate)", resultSetMapping = "Mapping.AddonPackageModificationReport")
@SqlResultSetMapping(name = "Mapping.AddonPackageModificationReport", classes = {
		@ConstructorResult(targetClass = PackageModificationDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "channellistpre", type = String.class),
				@ColumnResult(name = "channellistcur", type = String.class),
				@ColumnResult(name = "packageratepre", type = Double.class),
				@ColumnResult(name = "packageratecur", type = Double.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "packagenamepre", type = String.class),
				@ColumnResult(name = "packagenamecur", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "orderid", type = Integer.class),
				@ColumnResult(name = "channelnamepre", type = String.class),
				@ColumnResult(name = "channelnamecur", type = String.class),
				@ColumnResult(name = "count", type = Integer.class),
				@ColumnResult(name = "removedchannels", type = String.class),
				@ColumnResult(name = "addedchannels", type = String.class)

		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "addonpackage_update_history")
public class AddonPackageUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "addon_package_id")
	private int addon_package_id = 0;
	@Column(name = "addon_package_logo_pre")
	private String addon_package_logo_pre;
	@Column(name = "addon_package_logo_cur")
	private String addon_package_logo_cur;
	@Column(name = "addon_channel_list_pre")
	private String addon_channel_list_pre;
	@Column(name = "addon_channel_list_cur")
	private String addon_channel_list_cur;
	@Column(name = "addon_package_rate_pre")
	private double addon_package_rate_pre = 0.00;
	@Column(name = "addon_package_rate_cur")
	private double addon_pcakage_rate_cur = 0.00;
	@Column(name = "addon_package_desc_pre")
	private String addon_package_desc_pre;
	@Column(name = "addon_package_desc_cur")
	private String addon_package_desc_cur;
	@Column(name = "addon_package_name_pre")
	private String addon_package_name_pre;
	@Column(name = "addon_package_name_cur")
	private String addon_pacakge_name_cur;
	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updated_date;
	@Column(name = "mso_id")
	private int mso_id = 0;
	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String created_date;
	@Column(name = "broadcaster_id_pre")
	private int broadcaster_id_pre = 0;
	@Column(name = "broadcaster_id_cur")
	private int broadcaster_id_cur = 0;

	public AddonPackageUpdateHistory(String addon_pacakge_name_cur, String addon_package_name_pre,
			String addon_package_desc_cur, String addon_package_desc_pre, int addon_package_id,
			double addon_pcakage_rate_cur, double addon_package_rate_pre, int broadcaster_id_cur,
			int broadcaster_id_pre, String created_date) {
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

	public AddonPackageUpdateHistory(String addon_pacakge_name_cur, String addon_package_name_pre,
			String addon_package_desc_cur, String addon_package_desc_pre, int addon_package_id,
			double addon_pcakage_rate_cur, double addon_package_rate_pre, int broadcaster_id_cur,
			int broadcaster_id_pre, String created_date, String addon_channel_list_cur, String addon_channel_list_pre) {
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
		this.addon_channel_list_cur = addon_channel_list_cur;
		this.addon_channel_list_pre = addon_channel_list_pre;
	}

}
