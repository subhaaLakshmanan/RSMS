package com.ridsys.rsms.models;

import com.ridsys.rsms.comm.Dateformat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="deactivation_log")
public class DeactivationLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="service_type")
private int servicetype;
	@Column(name="intend_to")
	private String intendto;
	@Column(name="log_date")
	private String logdate;
	@Column(name="mso_id")
	private int msoid;
	private int subid;
	@Column(name="package_name")
	private String packagename;
	@Column(name="package_id")
	private int packageid;
	private String smartcard;
	private int castype;
	public DeactivationLog(String intendto,int servicetype,int packageid,String packagename,int subid,  String smartcard, int castype, String logdate
			) {
		super();
		this.servicetype = servicetype;
		this.intendto = intendto;
		this.logdate = logdate;
		this.subid = subid;
		this.packagename = packagename;
		this.packageid = packageid;
		this.smartcard = smartcard;
		this.castype = castype;
	}
		
}
	
	
