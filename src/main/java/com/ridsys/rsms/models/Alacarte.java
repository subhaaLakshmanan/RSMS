package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.comm.Dateformat;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Alacarte.getLastAlacarte", query = "select channel_id as channelid,id,smartcard from alacarte where smartcard=:smartcard order by id desc limit 1", resultSetMapping = "Mapping.GetAlacartelastDetails")
@SqlResultSetMapping(name = "Mapping.GetAlacartelastDetails", classes = {
		@ConstructorResult(targetClass = Alacarte.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),

		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "alacarte")
public class Alacarte {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "channel_id")
	private int channelid = 0;
	@Column(name = "created_at")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdat;
	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expirydate;
	private int castype = 0;
	@Column(name = "is_active")
	private boolean isactive = true;
	@Column(name = "mso_id")
	private int msoid = 0;
	private String smartcard;
	@Column(name = "is_recuring")
	private boolean isrecurring = false;

	
	
	public Alacarte(int channelid, String smartcard, boolean isactive, String expirydate, int castype,
			boolean isrecurring, String createdat) {
		super();
//		System.out.println("alacarte insert start**********************");
		this.channelid = channelid;
		this.createdat = createdat;
		this.expirydate = expirydate;
		this.castype = castype;
		this.isactive = isactive;
		this.smartcard = smartcard;
		this.isrecurring = isrecurring;
		this.smartcard=smartcard;
	}

	public Alacarte( int channelid,int id, String smartcard) {
		super();
		this.id = id;
		this.channelid = channelid;
		this.smartcard = smartcard;
	}

	
}
