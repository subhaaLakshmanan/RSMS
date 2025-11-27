package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="channel_service_log")
public class ChannelServiceLog {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private int id;
	@Column(name="intend_to")
	private String intendto;
	@Lob
	private String channellist;
	@Column(name="log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name="mso_id")
	private int msoid=0;
	private int subid=0;
	private String smartcard;
	private int castype=0;
	
	



	public ChannelServiceLog(String intendto, int subid, String smartcard,
			int castype,String channellist, String logdate) {
		super();
		this.intendto = intendto;
		this.channellist = channellist;
		this.logdate = logdate;
		this.subid = subid;
		this.smartcard = smartcard;
		this.castype = castype;
	}
}
