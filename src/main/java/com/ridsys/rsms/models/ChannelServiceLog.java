package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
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
	private String logdate;
	@Column(name="mso_id")
	private int msoid;
	private int subid;
	private String smartcard;
	private int castype;
	
	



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
