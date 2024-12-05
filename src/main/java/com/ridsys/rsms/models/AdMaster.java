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
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.LocalProductDTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "AdMaster.getAllAdMasterList", query = " select id,ad_name as adName,ad_url as adUrl,site_url as siteUrl,created_date as createdDate,isactive as isActive,if(isactive,'Active','Deactive') as statusdisplay from ad_master", resultSetMapping = "Mapping.GetAllAdMasterList")
@NamedNativeQuery(name = "AdMaster.getAdMasterById", query = " select id,ad_name as adName,ad_url as adUrl,site_url as siteUrl,created_date as createdDate,isactive as isActive,if(isactive,'Active','Deactive') as statusdisplay from ad_master where id=:id", resultSetMapping = "Mapping.GetAllAdMasterList")
@SqlResultSetMapping(name = "Mapping.GetAllAdMasterList", classes = {
		@ConstructorResult(targetClass = AdMaster.class, columns = { @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "adName", type = String.class), @ColumnResult(name = "adUrl", type = String.class),
				@ColumnResult(name = "siteUrl", type = String.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "isActive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class), }) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "ad_master")
public class AdMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "ad_name")
	private String adName;

	@Column(name = "ad_url")
	private String adUrl;

	@Column(name = "site_url")
	private String siteUrl;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")

	private String createdDate;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")

	private String updatedDate;

	@Column(name = "isactive")
	private Boolean isActive=true;

	@Transient
	private String statusdisplay;

	public AdMaster(int id, String adName, String adUrl, String siteUrl, String createdDate, Boolean isActive,
			String statusdisplay) {
		super();
		this.id = id;
		this.adName = adName;
		this.adUrl = adUrl;
		this.siteUrl = siteUrl;
		this.createdDate = createdDate;
		this.isActive = isActive;
		this.statusdisplay = statusdisplay;
	}

	public AdMaster(String adName, String adUrl, String siteUrl,Boolean isActive,String createdDate) {
		super();
		this.adName = adName;
		this.adUrl = adUrl;
		this.siteUrl = siteUrl;
		this.createdDate = createdDate;
		this.isActive = isActive;
	}

	
}
