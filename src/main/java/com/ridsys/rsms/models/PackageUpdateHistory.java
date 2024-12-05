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

import com.ridsys.rsms.DTO.PackageModificationDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "PackageUpdateHistory.getPackageModificationByFromdateTodate", query = "select puh.package_id as packageid,puh.channel_list_pre as channellistpre,puh.channel_list_cur as channellistcur,puh.package_rate_pre as packageratepre,puh.package_rate_cur as packageratecur,puh.updated_date as updateddate,puh.package_name_pre as packagenamepre,puh.package_name_cur as packagenamecur,puh.created_date as createddate,p.order_id as orderid,(SELECT CASE WHEN IFNULL(puh.channel_list_pre, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') END AS channel_name FROM channel WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(puh.channel_list_pre, ''))) > 0 AND IFNULL(puh.channel_list_pre, '') <> '') as channelnamepre,(SELECT CASE WHEN IFNULL(puh.channel_list_cur, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') END AS channel_name FROM channel WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(puh.channel_list_cur, ''))) > 0 AND IFNULL(puh.channel_list_cur, '') <> '') as channelnamecur,(SELECT IFNULL(CHAR_LENGTH(puh.channel_list_cur) - CHAR_LENGTH(REPLACE(puh.channel_list_cur, ',', '')) + 1, 0) AS numchannels) as count, IFNULL(NULLIF((SELECT GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') FROM channel  WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(puh.channel_list_pre, ''))) > 0 AND FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(puh.channel_list_cur, ''))) = 0), ''), 'No Channels') AS removedchannels,IFNULL(NULLIF((SELECT GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') FROM channel  WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(puh.channel_list_cur, ''))) > 0 AND FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(puh.channel_list_pre, ''))) = 0), ''), 'No Channels') AS addedchannels from package_update_history puh join packages p on p.package_id=puh.package_id   where   DATE(puh.created_date) BETWEEN :fromdate AND :todate", resultSetMapping = "Mapping.PackageModificationReport")
@SqlResultSetMapping(name = "Mapping.PackageModificationReport", classes = {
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
@Table(name = "package_update_history")
public class PackageUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "package_id")
	private int package_id = 0;
	@Column(name = "package_logo_pre")
	private String package_logo_pre;
	@Column(name = "package_logo_cur")
	private String package_logo_cur;
	@Column(name = "channel_list_pre")
	private String channel_list_pre;
	@Column(name = "channel_list_cur")
	private String channel_list_cur;
	@Column(name = "package_rate_pre")
	private double package_rate_pre = 0.00;
	@Column(name = "package_rate_cur")
	private double package_rate_cur = 0.00;
	@Column(name = "package_desc_pre")
	private String package_desc_pre;
	@Column(name = "package_desc_cur")
	private String package_desc_cur;
	@Column(name = "updated_date")
	private String updated_date;
	@Column(name = "package_name_pre")
	private String package_name_pre;
	@Column(name = "package_name_cur")
	private String package_name_cur;
	@Column(name = "mso_id")
	private int mso_id = 0;
	@Column(name = "created_date")
	private String created_date;

	public PackageUpdateHistory(String package_name_pre, String package_name_cur, String package_desc_pre,
			String package_desc_cur, String package_logo_pre, String package_logo_cur, double package_rate_pre,
			double package_rate_cur, int package_id, String channel_list_pre, String channel_list_cur,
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
