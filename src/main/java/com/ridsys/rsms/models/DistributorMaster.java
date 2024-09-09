package com.ridsys.rsms.models;

import org.antlr.v4.runtime.misc.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "distributor_master",uniqueConstraints = {@UniqueConstraint(columnNames = "distributor_name"),@UniqueConstraint(columnNames = "email")})
public class DistributorMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotNull
	@Column(name="distributor_name")
	private String name;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="created_date")
	private String createddate;
	@Column(name="isactive")
	private boolean isactive;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="updated_date")
	private String updateddate;
	@Column(name="distributor_address")
	private String address;
	@NotNull
	@Column(name="distributor_email")
	private String email;
	@NotNull
	@Column(name="distributor_contact")
	private String contact;
	@Column(name="mso_id")
	private int msoid;
	@Transient
	private String statusdisplay;
	@Transient
	private String role;
	@Transient
	private String username;
	
	public DistributorMaster(String name,boolean isactive, String createddate,String address,String contact,String email) {
		super();
		this.name = name;
		this.createddate = createddate;
		this.isactive = isactive;
		this.address=address;
		this.contact=contact;
		this.email=email;
	}
	public DistributorMaster(String name, String updateddate,int id,boolean isactive) {
		super();
		this.name = name;
		this.updateddate = updateddate;
		this.id=id;
		this.isactive=isactive;
	}
	
	
	public DistributorMaster(String name,boolean isactive, String createddate) {
		super();
		this.name = name;
		this.createddate = createddate;
		this.isactive = isactive;
		
	}
	public DistributorMaster(int id, boolean isactive, String updateddate) {
		super();
		this.id = id;
		this.isactive = isactive;
		this.updateddate = updateddate;
	}
	
}
