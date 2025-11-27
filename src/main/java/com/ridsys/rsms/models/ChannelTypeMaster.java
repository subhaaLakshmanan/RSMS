package com.ridsys.rsms.models;

import org.antlr.v4.runtime.misc.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "channel_type_master",uniqueConstraints = {@UniqueConstraint(columnNames = "channel_type_name")})
public class ChannelTypeMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank(message = "channel type name is must")
	@Column(name="channel_type_name")
	private String name;
	
	@Column(name="created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createddate;
	@Column(name="isactive")
	private boolean isactive=true;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="updated_date")
	private String updateddate;
	@Column(name="mso_id")
	private int msoid=0;
	@Transient
	private String role;
	@Transient
	private String username;
	@Transient
	private String statusdisplay;
	public ChannelTypeMaster(String name,  boolean isactive,String createddate) {
		super();
		this.name = name;
		this.createddate = createddate;
		this.isactive = isactive;
	}
	public ChannelTypeMaster( String name, String updateddate,int id,boolean isactive) {
		super();
		this.id = id;
		this.name = name;
		this.updateddate = updateddate;
		this.isactive=isactive;
	}
	public ChannelTypeMaster(int id, boolean isactive, String updateddate) {
		super();
		this.id = id;
		this.isactive = isactive;
		this.updateddate = updateddate;
	}
	
	
}
