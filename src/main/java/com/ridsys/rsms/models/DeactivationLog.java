package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.comm.Dateformat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "deactivation_log")
public class DeactivationLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "service_type")
	private int servicetype;
	@Column(name = "intend_to")
	private String intendto;
	@Column(name = "log_date")
	  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name = "mso_id")
	private int msoid = 0;
	private int subid = 0;
	@Column(name = "package_name")
	private String packagename;
	@Column(name = "package_id")
	private int packageid = 0;
	private String smartcard;
	private int castype = 0;

	public DeactivationLog(String intendto, int servicetype, int packageid, String packagename, int subid,
			String smartcard, int castype, String logdate) {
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
