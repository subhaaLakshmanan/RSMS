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
import com.ridsys.rsms.DTO.AddonPackageDTO;
import com.ridsys.rsms.DTO.ChannelComboDTO;
import com.ridsys.rsms.DTO.ComboPackageModificationDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "ComboPackageUpdateHistory.getComboModifcationReport", query = "SELECT  cp.package_id AS packageid,cp.package_name AS packagename,cp.product_type AS producttype,if(cp.product_type=1,'Base','Addon') as producttypename FROM combo_packages cp GROUP BY cp.package_name, cp.product_type ORDER BY cp.product_type", resultSetMapping = "Mapping.ComboModificationReport")
@SqlResultSetMapping(name = "Mapping.ComboModificationReport", classes = {
		@ConstructorResult(targetClass = ComboPackageModificationDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "producttypename", type = String.class)

		}) })

@NamedNativeQuery(name = "ComboPackageUpdateHistory.getAddonpackageByPackageidProductype", query = " select ap.addon_package_name as addonpackagename,addon_package_rate as addonpackagerate,ap.addon_channel_list as addonchannellist,(SELECT CASE WHEN IFNULL(ap.addon_channel_list, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(channel_name ORDER BY channel_name SEPARATOR ',') END AS channel_name FROM channel WHERE FIND_IN_SET(channel_id, TRIM(TRAILING ',' FROM IFNULL(ap.addon_channel_list, ''))) > 0 AND IFNULL(ap.addon_channel_list, '') <> '') as addonchannelname from addonpackage ap WHERE id in (select reference_id from combo_packages where package_id=:packageid and package_type=1 and product_type=:producttype)", resultSetMapping = "Mapping.ComboAddonModificationReport")
@SqlResultSetMapping(name = "Mapping.ComboAddonModificationReport", classes = {
		@ConstructorResult(targetClass = AddonPackageDTO.class, columns = {
				@ColumnResult(name = "addonpackagename", type = String.class),
				@ColumnResult(name = "addonpackagerate", type = Double.class),
				@ColumnResult(name = "addonchannelname", type = String.class),

		}) })

@NamedNativeQuery(name = "ComboPackageUpdateHistory.getChannelsByPackageidProducttype", query = "select ch.channel_id as channelid,trim(ch.channel_name) as channelname,ch.inr_amt as inramt from channel ch WHERE ch.channel_id in (select reference_id from combo_packages where package_id=:packageid and package_type=2 and product_type=:producttype)", resultSetMapping = "Mapping.ComboChannelsModificationReport")
@SqlResultSetMapping(name = "Mapping.ComboChannelsModificationReport", classes = {
		@ConstructorResult(targetClass = ChannelComboDTO.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "inramt", type = Double.class),

		}) })

//
@NamedNativeQuery(name = "ComboPackageUpdateHistory.GetAllPackageIdbyReferenceId", query = "SELECT id,package_id as packageid,package_name as packagename,date(log_date) as logdate,product_type as producttype FROM combopackage_update_history WHERE id IN (SELECT MAX(id) FROM combopackage_update_history WHERE package_type=:packagetype and DATE(log_date) <=:pdate GROUP BY package_id, product_type) AND REPLACE(CONCAT(CONCAT(',', new_reference_id), ','), ' ', '') LIKE :id AND package_type =:packagetype AND DATE(log_date) <=:pdate", resultSetMapping = "Mapping.getAddonpackcombolist")
@NamedNativeQuery(name = "ComboPackageUpdateHistory.GetAllCombolist", query = "SELECT id,package_id as packageid,package_name as packagename,DATE(log_date) AS logdate,product_type as producttype FROM combopackage_update_history WHERE REPLACE(CONCAT(',', new_reference_id, ','), ' ', '') LIKE :id AND new_reference_id IS NOT NULL AND package_type = :packagetype AND (old_reference_id IS NULL OR REPLACE(CONCAT(',', old_reference_id, ','), ' ', '') NOT LIKE :id) AND YEAR(log_date) = YEAR(now())", resultSetMapping = "Mapping.getAddonpackcombolist")
@SqlResultSetMapping(name = "Mapping.getAddonpackcombolist", classes = {
		@ConstructorResult(targetClass = ComboPackageModificationDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "producttype", type = Integer.class)
		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "combopackage_update_history")
public class ComboPackageUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "package_id")
	private int packageid = 0;
	@Column(name = "package_type")
	private int packagetype = 0;
	private String type;
	@Column(name = "old_reference_id")
	private String oldreferenceid;
	@Column(name = "isactive_new")
	private boolean isactivenew = true;
	@Column(name = "isactive_old")
	private boolean isactiveold = true;
	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name = "combopackage_id")
	private int combopackageid = 0;
	private String extra1;
	@Column(name = "new_reference_id")
	private String newreferenceid;
	@Column(name = "product_type")
	private int producttype = 0;
	@Column(name = "package_name")
	private String packagename;

	public ComboPackageUpdateHistory(int packageid, String packagename, int packagetype, int producttype,
			String newreferenceid, String type, String logdate) {
		super();
		this.packageid = packageid;
		this.packagetype = packagetype;
		this.logdate = logdate;
		this.newreferenceid = newreferenceid;
		this.producttype = producttype;
		this.packagename = packagename;
		this.type = type;
	}

}
