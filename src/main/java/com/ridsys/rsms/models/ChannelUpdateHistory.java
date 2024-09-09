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
@Table(name="channel_update_history")
public class ChannelUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
	@Column(name="channel_id")
private int channelid;
	@Column(name="channel_logo_pre")
private String channellogopre;
	@Column(name="channel_logo_cur")
private String channellogocur;
	@Column(name="channel_freq_pre")
private double channelfreqpre;
	@Column(name="channel_freq_cur")
private double channelfreqcur;
	@Column(name="channel_desc_pre")
private String channeldescpre;
	@Column(name="channel_desc_cur")
private String channeldesccur;
	@Column(name="t_id_pre")
private int tsidpre;
	@Column(name="t_id_cur")
private int tsidcur;
	@Column(name="service_id_pre")
private int serviceidpre;
	@Column(name="service_id_cur")
private int serviceidcur;
	@Column(name="broadcaster_id_pre")
private int broadcasteridpre;
	@Column(name="broadcaster_id_cur")
private int broadcasteridcur;
	@Column(name="broadcaster_rate_pre")
private int broadcasterratepre;
	@Column(name="broadcaster_rate_cur")
private int broadcasterratecur;
	@Column(name="category_id_pre")
private int categoryidpre;
	@Column(name="category_id_cur")
private int categoryidcur;
	@Column(name="distributor_id_pre")
private int distributoridpre;
	@Column(name="distributor_id_cur")
private int distributoridcur;
	@Column(name="inr_amt_pre")
private double inramtpre;
	@Column(name="inr_amt_cur")
private double inramtcur;
	@Column(name="channel_type_id_pre")
private int channeltypeidpre;
	@Column(name="channel_type_id_cur")
private int channeltypeidcur;
	@Column(name="created_at")
private String createdat;
	@Column(name="channel_name_pre")
private String channelnamepre;
	@Column(name="channel_name_cur")
private String channelnamecur;
	@Column(name="mso_id")
private int msoid;
	@Column(name="isactive_pre")
private boolean isactivepre;
	@Column(name="isactive_cur")
private boolean isactivecur;
	@Column(name="old_ispaid")
private boolean oldispaid;
	@Column(name="new_ispaid")
private boolean new_ispaid;
	@Column(name="old_product_id")
private int oldproductid;
	@Column(name="new_product_id")
private int newproductid;
	public ChannelUpdateHistory( String channellogopre, String channellogocur, double channelfreqpre,
			double channelfreqcur, String channeldescpre, String channeldesccur, int tsidpre, int tsidcur,
			int serviceidpre, int serviceidcur, int broadcasterratepre,
			int broadcasterratecur,  int broadcasteridpre, int broadcasteridcur,
			int categoryidpre, int categoryidcur, int distributoridpre, int distributoridcur,
			double inramtpre, double inramtcur, int channeltypeidpre, int channeltypeidcur, String createdat,
			String channelnamepre, String channelnamecur, boolean isactivepre, boolean isactivecur, boolean oldispaid,
			boolean new_ispaid, int oldproductid, int newproductid,int channelid) {
		super();
		this.channelid = channelid;
		this.channellogopre = channellogopre;
		this.channellogocur = channellogocur;
		this.channelfreqpre = channelfreqpre;
		this.channelfreqcur = channelfreqcur;
		this.channeldescpre = channeldescpre;
		this.channeldesccur = channeldesccur;
		this.tsidpre = tsidpre;
		this.tsidcur = tsidcur;
		this.serviceidpre = serviceidpre;
		this.serviceidcur = serviceidcur;
		this.broadcasteridpre = broadcasteridpre;
		this.broadcasteridcur = broadcasteridcur;
		this.broadcasterratepre = broadcasterratepre;
		this.broadcasterratecur = broadcasterratecur;
		this.categoryidpre = categoryidpre;
		this.categoryidcur = categoryidcur;
		this.distributoridpre = distributoridpre;
		this.distributoridcur = distributoridcur;
		this.inramtpre = inramtpre;
		this.inramtcur = inramtcur;
		this.channeltypeidpre = channeltypeidpre;
		this.channeltypeidcur = channeltypeidcur;
		this.createdat = createdat;
		this.channelnamepre = channelnamepre;
		this.channelnamecur = channelnamecur;
		this.isactivepre = isactivepre;
		this.isactivecur = isactivecur;
		this.oldispaid = oldispaid;
		this.new_ispaid = new_ispaid;
		this.oldproductid = oldproductid;
		this.newproductid = newproductid;
	}
	public ChannelUpdateHistory( String channellogopre, String channellogocur, double channelfreqpre,
			double channelfreqcur, String channeldescpre, String channeldesccur, int tsidpre, int tsidcur,
			int serviceidpre, int serviceidcur, int broadcasterratepre,
			int broadcasterratecur,  int broadcasteridpre, int broadcasteridcur,
			int categoryidpre, int categoryidcur, int distributoridpre, int distributoridcur,
			double inramtpre, double inramtcur, int channeltypeidpre, int channeltypeidcur, String createdat,
			String channelnamepre, String channelnamecur, boolean isactivepre, boolean isactivecur, boolean oldispaid,
			boolean new_ispaid, int oldproductid, int newproductid) {
		super();
	
		this.channellogopre = channellogopre;
		this.channellogocur = channellogocur;
		this.channelfreqpre = channelfreqpre;
		this.channelfreqcur = channelfreqcur;
		this.channeldescpre = channeldescpre;
		this.channeldesccur = channeldesccur;
		this.tsidpre = tsidpre;
		this.tsidcur = tsidcur;
		this.serviceidpre = serviceidpre;
		this.serviceidcur = serviceidcur;
		this.broadcasteridpre = broadcasteridpre;
		this.broadcasteridcur = broadcasteridcur;
		this.broadcasterratepre = broadcasterratepre;
		this.broadcasterratecur = broadcasterratecur;
		this.categoryidpre = categoryidpre;
		this.categoryidcur = categoryidcur;
		this.distributoridpre = distributoridpre;
		this.distributoridcur = distributoridcur;
		this.inramtpre = inramtpre;
		this.inramtcur = inramtcur;
		this.channeltypeidpre = channeltypeidpre;
		this.channeltypeidcur = channeltypeidcur;
		this.createdat = createdat;
		this.channelnamepre = channelnamepre;
		this.channelnamecur = channelnamecur;
		this.isactivepre = isactivepre;
		this.isactivecur = isactivecur;
		this.oldispaid = oldispaid;
		this.new_ispaid = new_ispaid;
		this.oldproductid = oldproductid;
		this.newproductid = newproductid;
		
	}

	
}
