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
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AlacarteSubscriptionDTO;
import com.ridsys.rsms.DTO.AllServiceDTO;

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
	private int servicetype=0;
	@Column(name = "intend_to")
	private String intendto;
	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name = "mso_id")
	private int msoid=0;
	@Column(name = "sub_id")
	private int subid=0;
	@Column(name = "package_id")
	private int packageid=0;
	@Column(name = "package_name")
	private String packagename;
	private String smartcard;
	private int castype=0;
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
