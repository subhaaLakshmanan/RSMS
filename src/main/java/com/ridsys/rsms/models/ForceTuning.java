package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="force_tuning")
public class ForceTuning {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank(message = "intendid is must")
	@Column(name="intend_id")
	private String intendid;
	@Column(name="intend_to")
	@NotBlank(message = "intendto is must")
	private String intendto;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name="log_date")
	private String logdate;
	@Column(name="tuning_status")
	private boolean tuningstatus=false;
	private int castype=0;
	@Transient
	private String role;
	@Transient
	private String username;
	public ForceTuning(String intendid, String intendto,  boolean tuningstatus, String logdate,int castype) {
		super();
		this.intendid = intendid;
		this.intendto = intendto;
		this.logdate = logdate;
		this.tuningstatus = tuningstatus;
		this.castype = castype;
	}

	
	
}
