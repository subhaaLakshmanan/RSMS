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
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "distributor_master",uniqueConstraints = {@UniqueConstraint(columnNames = "distributor_name"),@UniqueConstraint(columnNames = "distributor_email")})
public class DistributorMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank(message = "distributor name is must")
	@Column(name="distributor_name")
	private String name;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="created_date")
	private String createddate;
	@Column(name="isactive")
	private boolean isactive=true;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="updated_date")
	private String updateddate;
	@Column(name="distributor_address")
	private String address;
	@Column(name="distributor_email")
	@Email(message = "email should be email format")
	private String email;
	@Column(name="distributor_contact")
	@Size(min = 10,max = 10,message = "contact no should be 10 digits")
	private String contact;
	@Column(name="mso_id")
	private int msoid=0;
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
