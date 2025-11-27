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
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "CasMaster.getallByIsactiveWithFCAS", query = "select cm.id,cm.cas_name as casname from cas_master as cm ,master as m where cm.isactive=true and m.castype=cm.id", resultSetMapping = "Mapping.GetFcasDetails")
@NamedNativeQuery(name = "CasMaster.getallByIsactiveLimitedCas", query = "", resultSetMapping = "Mapping.GetFcasDetails")
@SqlResultSetMapping(name = "Mapping.GetFcasDetails", classes = {
		@ConstructorResult(targetClass = CasMaster.class, columns = {

				@ColumnResult(name = "id", type = Integer.class), @ColumnResult(name = "casname", type = String.class),

		}) })

//@NamedNativeQuery(name="CasMaster.getallByIsactive",query = "SELECT cm.isactive,cm.email,cm.contact_no as contactno,cm.created_date AS createddate,cm.vendor,cm.website,cm.address,cm.cas_name as casname,cm.id AS casid,m.server_ip as serverip,m.server_port as serverport,cm.reference_url as referenceurl,m.sms_ip as smsip,m.smartcard_length as smartcardlength,m.box_length as boxlength,m.sms_version as smsversion FROM cas_master cm JOIN master m ON m.castype = cm.id WHERE cm.isactive = TRUE",resultSetMapping = "Mapping.GetIcasDetails")
@NamedNativeQuery(name = "CasMaster.getallByIsactiveIcas", query = "SELECT cm.isactive,cm.email,cm.contact_no as contactno,cm.created_date AS createddate,cm.vendor,cm.website,cm.address,cm.cas_name as casname,cm.id AS casid,m.server_ip as serverip,m.server_port as serverport,cm.reference_url as referenceurl,m.sms_ip as smsip,m.smartcard_length as smartcardlength,m.box_length as boxlength,m.sms_version as smsversion,cm.username,cm.password FROM cas_master cm JOIN master m ON m.castype = cm.id WHERE cm.id not IN (1, 8) AND cm.isactive = TRUE", resultSetMapping = "Mapping.GetIcasDetails")
@NamedNativeQuery(name = "CasMaster.getallCasForUnpair", query = "SELECT cm.isactive,cm.email,cm.contact_no as contactno,cm.created_date AS createddate,cm.vendor,cm.website,cm.address,cm.cas_name as casname,cm.id AS casid,m.server_ip as serverip,m.server_port as serverport,cm.reference_url as referenceurl,m.sms_ip as smsip,m.smartcard_length as smartcardlength,m.box_length as boxlength,m.sms_version as smsversion,cm.username,cm.password FROM cas_master cm JOIN master m ON m.castype = cm.id WHERE cm.id NOT IN (1, 8,6) AND cm.isactive = TRUE", resultSetMapping = "Mapping.GetIcasDetails")
@NamedNativeQuery(name = "CasMaster.findAllCasMaster", query = "select cm.isactive,cm.email,cm.contact_no as contactno,cm.created_date as createddate, cm.vendor,cm.website,cm.address,cm.cas_name as casname,cm.id as casid,m.server_ip as serverip,m.server_port as serverport,cm.reference_url as referenceurl,m.sms_ip as smsip,m.smartcard_length as smartcardlength,m.box_length as boxlength,m.sms_version as smsversion,cm.username,cm.password from cas_master as cm  join master as m on m.castype=cm.id where cm.id not in(8)", resultSetMapping = "Mapping.GetIcasDetails")
@SqlResultSetMapping(name = "Mapping.GetIcasDetails", classes = {
		@ConstructorResult(targetClass = CasMaster.class, columns = {

				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "email", type = String.class),
				@ColumnResult(name = "contactno", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "vendor", type = String.class),
				@ColumnResult(name = "website", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "casid", type = Integer.class),
				@ColumnResult(name = "serverip", type = String.class),
				@ColumnResult(name = "serverport", type = String.class),
				@ColumnResult(name = "referenceurl", type = String.class),
				@ColumnResult(name = "smsip", type = String.class),
				@ColumnResult(name = "smartcardlength", type = String.class),
				@ColumnResult(name = "boxlength", type = String.class),
				@ColumnResult(name = "smsversion", type = String.class),
				@ColumnResult(name="username",type = String.class),
				@ColumnResult(name="password",type = String.class)

		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "cas_master", uniqueConstraints = { @UniqueConstraint(columnNames = "cas_name") })

public class CasMaster {
	@Id
	private int id;
	@Column(name = "cas_name")
	private String casname;
	@Column(name = "username")
	private String username;
	@Column(name = "password")
	private String password;
	@Column(name = "reference_url")
	private String referenceurl;
	@Column(name = "isactive")
	private boolean isactive=true;
	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createddate;
	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updateddate;
	@Column(name = "vendor")
	private String vendor;
	@Column(name = "address")
	private String address;
	@Column(name = "website")
	private String website;
	@Column(name = "email")
	private String email;
	@Column(name = "contact_no")
	private String contactno;
	@Column(name = "ppid")
	private String ppid;
	@Transient
	private String serverip;
	@Transient
	private String serverport;
	@Transient
	private String smsip;
	@Transient
	private String smartcardlength;
	@Transient
	private String boxlength;
	@Transient
	private String smsversion;

	public CasMaster(int id, String casname) {
		super();
		this.id = id;
		this.casname = casname;
	}

	public CasMaster(boolean isactive, String email, String contactno, String createddate, String vendor,
			String website, String address, String casname, int id, String serverip, String serverport,
			String referenceurl, String smsip, String smartcardlength, String boxlength, String smsversion,String username,String password) {
		super();
		this.id = id;
		this.casname = casname;
		this.isactive = isactive;
		this.createddate = createddate;
		this.referenceurl = referenceurl;
		this.vendor = vendor;
		this.address = address;
		this.website = website;
		this.email = email;
		this.contactno = contactno;
		this.serverip = serverip;
		this.serverport = serverport;
		this.smsip = smsip;
		this.smartcardlength = smartcardlength;
		this.boxlength = boxlength;
		this.smsversion = smsversion;
		this.username=username;
		this.password=password;
	}

	public CasMaster(String casname, String username, String password, String referenceurl, String vendor,
			String address, String website, String email, String contactno, boolean isactive, String createddate,
			int id) {
		super();
		this.casname = casname;
		this.username = username;
		this.password = password;
		this.referenceurl = referenceurl;
		this.isactive = isactive;
		this.createddate = createddate;
		this.vendor = vendor;
		this.address = address;
		this.website = website;
		this.email = email;
		this.contactno = contactno;
		this.id = id;

	}

}
