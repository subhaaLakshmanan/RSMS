package com.ridsys.rsms.models;


import com.ridsys.rsms.DTO.ChannelDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NamedNativeQuery(name="Master.findByCastype",query = "select server_ip,server_port,sms_ip,smartcard_length,box_length,authentication_key,group_id from master where castype=:castype",resultSetMapping = "Mapping.GetMasterDetails")
@SqlResultSetMapping(name = "Mapping.GetMasterDetails",classes = {
		@ConstructorResult(targetClass = Master.class,columns = {
				@ColumnResult(name="server_ip",type=String.class),
				@ColumnResult(name="server_port",type=String.class),
				@ColumnResult(name="sms_ip",type=String.class),
				@ColumnResult(name="smartcard_length",type=Integer.class),
				@ColumnResult(name="box_length",type = Integer.class),
				@ColumnResult(name="authentication_key",type = String.class),
				@ColumnResult(name="group_id",type=String.class)
				
				
		})
})



@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="master")
public class Master {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private String pword;
    private String updatedAt;
    @Column(name="server_ip")
    private String serverIp;
    @Column(name="server_port")
    private String serverPort;
    @Column(name="group_id")
    private String groupId;
    private int duration;
    @Column(name="no_of_group")
    private int noOfGroup;
    @Column(name="repeat_period")
    private int repeatPeriod;
    @Column(name="xml_path")
    private String xmlPath;
    @Column(name="isxml_write")
    private Boolean isXmlWrite;
    @Column(name="mso_id")
    private int msoId;
//    @OneToOne(cascade = CascadeType.MERGE)
//	@JoinColumn(name = "castype", referencedColumnName = "id")
	private int castype;
    @Column(name="smartcard_length")
    private int smartcardLength;
    @Column(name="box_length")
    private int boxLength;
    @Column(name="sms_ip")
    private String smsIp;
    @Column(name="sms_version")
    private String smsVersion;
    @Column(name="minimum_balance")
    private double minimumBalance;
    @Column(name="minimumRecharge")
    private double minimumRecharge;
    @Column(name="authentication_key")
    private String authenticationKey;
	public Master(String serverIp, String serverPort, String smsIp,int smartcardLength,  int boxLength,
			String authenticationKey,String groupId) {
		super();
		this.serverIp = serverIp;
		this.serverPort = serverPort;
		this.smartcardLength = smartcardLength;
		this.boxLength = boxLength;
		this.smsIp = smsIp;
		this.authenticationKey = authenticationKey;
		this.groupId=groupId;
	}

    
}
