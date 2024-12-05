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
import javax.persistence.SqlResultSetMappings;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.LocalProductDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "LocalProduct.getAllLocalProduct", query = " SELECT lc.channel_id as channelId,  lc.logo,  lc.channel_name as channelName,  lc.url, lc.category_id as categoryId, lc.created_date as createdDate, lc.isactive,if(lc.isactive,'Active','Deactive') as statusdisplay,cm.category_name as categoryname FROM local_product AS lc JOIN category_master AS cm ON cm.id = lc.category_id", resultSetMapping = "Mapping.GetLocalProducts")
@SqlResultSetMapping(name = "Mapping.GetLocalProducts", classes = {
		@ConstructorResult(targetClass = LocalProductDTO.class, columns = {
				@ColumnResult(name = "channelId", type = Integer.class),
				@ColumnResult(name = "logo", type = String.class),
				@ColumnResult(name = "channelName", type = String.class),
				@ColumnResult(name = "url", type = String.class),
				@ColumnResult(name = "categoryId", type = Integer.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "categoryname", type = String.class) }) })

@NamedNativeQuery(name = "LocalProduct.getLocalProductByChannelid", query = " SELECT lc.channel_id as channelId,  lc.logo,  lc.channel_name as channelName,  lc.url, lc.category_id as categoryId, lc.created_date as createdDate, lc.isactive as isActive,if(lc.isactive,'Active','Deactive') as statusdisplay,cm.category_name as categoryname FROM local_product AS lc JOIN category_master AS cm ON cm.id = lc.category_id where lc.channel_id=:id", resultSetMapping = "Mapping.GetLocal")
@SqlResultSetMapping(name = "Mapping.GetLocal", classes = {
		@ConstructorResult(targetClass = LocalProduct.class, columns = {
				@ColumnResult(name = "channelId", type = Integer.class),
				@ColumnResult(name = "logo", type = String.class),
				@ColumnResult(name = "channelName", type = String.class),
				@ColumnResult(name = "url", type = String.class),
				@ColumnResult(name = "categoryId", type = Integer.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "isActive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "categoryname", type = String.class) }) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "local_product")
public class LocalProduct {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="channel_id")
	private int channelId;

	@Column(name = "channel_name", nullable = false)
	private String channelName;

	@Column(name = "url")
	private String url;

	@Column(name = "isactive")
	private boolean isActive=true;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(name = "category_id", nullable = false)
	private int categoryId=0;

	@Column(name = "extra1")
	private String extra1;

	@Column(name = "extra2")
	private String extra2;

	@Column(name = "extra3")
	private String extra3;

	@Column(name = "logo")
	private String logo;

	@Transient
	private String statusdisplay;
	@Transient
	private String categoryname;

	public LocalProduct(String channelName, String url, int categoryId, boolean isActive, String createdDate) {
		super();
		this.channelName = channelName;
		this.url = url;
		this.isActive = isActive;
		this.createdDate = createdDate;
		this.categoryId = categoryId;
	}

	public LocalProduct(int channelId, String logo, String channelName, String url, int categoryId, String createdDate,
			boolean isActive, String statusdisplay, String categoryname) {
		super();
		this.channelId = channelId;
		this.channelName = channelName;
		this.url = url;
		this.isActive = isActive;
		this.createdDate = createdDate;
		this.categoryId = categoryId;
		this.logo = logo;
		this.statusdisplay = statusdisplay;
		this.categoryname = categoryname;
	}

}
