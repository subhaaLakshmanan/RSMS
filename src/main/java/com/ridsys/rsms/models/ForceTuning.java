package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
	@Column(name="intend_id")
	private String intendid;
	@Column(name="intend_to")
	private String intendto;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name="log_date")
	private String logdate;
	@Column(name="tuning_status")
	private boolean tuningstatus;
	private int castype;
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
