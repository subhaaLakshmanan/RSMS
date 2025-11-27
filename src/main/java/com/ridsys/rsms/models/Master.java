package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.ChannelDTO;

import java.math.BigDecimal;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedNativeQuery;
import javax.persistence.OneToOne;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Master.findByCastype", query = "select server_ip as serverIp,server_port as serverPort,sms_ip as smsIp,smartcard_length as smartcardLength,box_length as boxLength,coalesce(authentication_key,'-') as authenticationKey,group_id as groupId,minimum_recharge as minimumRecharge from master where castype=:castype", resultSetMapping = "Mapping.GetMasterDetails")
@SqlResultSetMapping(name = "Mapping.GetMasterDetails", classes = {
		@ConstructorResult(targetClass = Master.class, columns = {
				@ColumnResult(name = "serverIp", type = String.class),
				@ColumnResult(name = "serverPort", type = String.class),
				@ColumnResult(name = "smsIp", type = String.class),
				@ColumnResult(name = "smartcardLength", type = Integer.class),
				@ColumnResult(name = "boxLength", type = Integer.class),
				@ColumnResult(name = "authenticationKey", type = String.class),
				@ColumnResult(name = "groupId", type = String.class),
				@ColumnResult(name = "minimumRecharge", type = BigDecimal.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "master")
public class Master {
	@Id
	@Column(name = "pword", nullable = false)
	private String pword;
	@Column(name = "updated_At")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private String updatedAt;
	@Column(name = "server_ip")
	private String serverIp;
	@Column(name = "server_port")
	private String serverPort;
	@Column(name = "group_id")
	private String groupId;
	private int duration = 0;
	@Column(name = "no_of_group")
	private int noOfGroup = 0;
	@Column(name = "repeat_period")
	private int repeatPeriod = 0;
	@Column(name = "xml_path")
	private String xmlPath;
	@Column(name = "isxml_write")
	private Boolean isXmlWrite = false;
	@Column(name = "mso_id")
	private int msoId = 0;
//    @OneToOne(cascade = CascadeType.MERGE)
//	@JoinColumn(name = "castype", referencedColumnName = "id")
	private int castype = 0;
	@Column(name = "smartcard_length")
	private int smartcardLength = 0;
	@Column(name = "box_length")
	private int boxLength = 0;
	@Column(name = "sms_ip")
	private String smsIp;
	@Column(name = "sms_version")
	private String smsVersion;
	@Column(name = "minimum_balance")
	private BigDecimal minimumBalance = BigDecimal.ZERO;
	@Column(name = "minimum_recharge")
	private BigDecimal minimumRecharge = BigDecimal.ZERO;
	@Column(name = "authentication_key")
	private String authenticationKey;

	public Master(String serverIp, String serverPort, String smsIp, int smartcardLength, int boxLength,
			String authenticationKey, String groupId, BigDecimal minimumRecharge) {
		super();
		System.out.println("serverip:" + serverIp + "*****");
		this.serverIp = serverIp;
		this.serverPort = serverPort;
		this.smartcardLength = smartcardLength;
		this.boxLength = boxLength;
		this.smsIp = smsIp;
		this.authenticationKey = authenticationKey;
		this.groupId = groupId;
		this.minimumRecharge = minimumRecharge;
	}

	public Master(String pword, String updatedAt, String serverIp, String serverPort, String groupId, int duration,
			int noOfGroup, int repeatPeriod, String xmlPath, Boolean isXmlWrite, int castype,int smartcardLength,int boxLength ) {
		super();
//		System.out.println("password:" + pword);
		this.pword = pword;
		this.updatedAt = updatedAt;
		this.serverIp = serverIp;
		this.serverPort = serverPort;
		this.groupId = groupId;
		this.duration = duration;
		this.noOfGroup = noOfGroup;
		this.repeatPeriod = repeatPeriod;
		this.xmlPath = xmlPath;
		this.isXmlWrite = isXmlWrite;
		this.castype = castype;
		this.smartcardLength=smartcardLength;
		this.boxLength=boxLength;
	}

}
