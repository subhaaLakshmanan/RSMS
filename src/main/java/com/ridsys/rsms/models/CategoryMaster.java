package com.ridsys.rsms.models;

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
@Table(name = "category_master",uniqueConstraints = {@UniqueConstraint(columnNames = "category_name")})
public class CategoryMaster {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank(message = "category_name is must")
	@Column(name="category_name")
	private String name;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="created_date")
	private String createddate;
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
	public CategoryMaster(String name,  boolean isactive,String createddate) {
		super();
		this.name = name;
		this.createddate = createddate;
		this.isactive = isactive;
				
	}
	public CategoryMaster( String name, String updateddate,int id,boolean isactive) {
		super();
		this.id = id;
		this.name = name;
		this.updateddate = updateddate;
		this.isactive=isactive;
	}
	public CategoryMaster(int id, boolean isactive, String updateddate) {
		super();
		this.id = id;
		this.isactive = isactive;
		this.updateddate = updateddate;
	}
		
	
}
