package com.ridsys.rsms.models;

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
@Table(name = "activation_log")
public class ActivationLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "service_type")
	private int servicetype;
	@Column(name = "intend_to")
	private String intendto;
	@Column(name = "log_date")
	private String logdate;
	@Column(name = "mso_id")
	private int msoid;
	@Column(name = "sub_id")
	private int subid;
	@Column(name = "package_id")
	private int packageid;
	@Column(name = "package_name")
	private String packagename;
	private String smartcard;
	private int castype;
	public ActivationLog(String intendto,int servicetype,  int subid, int packageid, String packagename,String smartcard,int castype ,String logdate
			) {
		super();
		this.servicetype = servicetype;
		this.intendto = intendto;
		this.logdate = logdate;
		this.subid = subid;
		this.packageid = packageid;
		this.packagename = packagename;
		this.smartcard = smartcard;
		this.castype = castype;
	}

	
	
}
