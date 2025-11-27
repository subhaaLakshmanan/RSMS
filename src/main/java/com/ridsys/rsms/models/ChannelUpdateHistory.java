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
import com.ridsys.rsms.DTO.ChannelModificationDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "ChannelUpdateHistory.getChannelModificationByFromdateTodate", query = "select ch.channel_id as channelid,ch.channel_name_pre as channelnamepre,ch.channel_name_cur as channelnamecur,ch.service_id_pre serviceidpre,ch.service_id_cur as serviceidcur,ch.old_product_id as oldproductid,ch.new_product_id as newproductid,ch.inr_amt_pre as amountpre,ch.inr_amt_cur as amountcur,ch.created_at as createddate,(select bm.broadcaster_name from broadcaster_master bm where bm.id=ch.broadcaster_id_pre) as broadcasternamepre,(select bm.broadcaster_name from broadcaster_master bm where bm.id=ch.broadcaster_id_cur) as broadcasternamecur  from channel_update_history ch join channel c on ch.channel_id=c.channel_id join broadcaster_master bm on bm.id=c.broadcaster_id where date(created_at) between :fromdate and :todate", resultSetMapping = "Mapping.ChannelModificationReport")
@SqlResultSetMapping(name = "Mapping.ChannelModificationReport", classes = {
		@ConstructorResult(targetClass = ChannelModificationDTO.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "channelnamepre", type = String.class),
				@ColumnResult(name = "channelnamecur", type = String.class),
				@ColumnResult(name = "serviceidpre", type = Integer.class),
				@ColumnResult(name = "serviceidcur", type = Integer.class),
				@ColumnResult(name = "oldproductid", type = Integer.class),
				@ColumnResult(name = "newproductid", type = Integer.class),
				@ColumnResult(name = "amountpre", type = Double.class),
				@ColumnResult(name = "amountcur", type = Double.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "broadcasternamepre", type = String.class),
				@ColumnResult(name = "broadcasternamecur", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "channel_update_history")
public class ChannelUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "channel_id")
	private int channelid;
	@Column(name = "channel_logo_pre")
	private String channellogopre;
	@Column(name = "channel_logo_cur")
	private String channellogocur;
	@Column(name = "channel_freq_pre")
	private double channelfreqpre = 0.00;
	@Column(name = "channel_freq_cur")
	private double channelfreqcur = 0.00;
	@Column(name = "channel_desc_pre")
	private String channeldescpre;
	@Column(name = "channel_desc_cur")
	private String channeldesccur;
	@Column(name = "t_id_pre")
	private int tsidpre = 0;
	@Column(name = "t_id_cur")
	private int tsidcur = 0;
	@Column(name = "service_id_pre")
	private int serviceidpre;
	@Column(name = "service_id_cur")
	private int serviceidcur = 0;
	@Column(name = "broadcaster_id_pre")
	private int broadcasteridpre = 0;
	@Column(name = "broadcaster_id_cur")
	private int broadcasteridcur = 0;
	@Column(name = "broadcaster_rate_pre")
	private int broadcasterratepre = 0;
	@Column(name = "broadcaster_rate_cur")
	private int broadcasterratecur = 0;
	@Column(name = "category_id_pre")
	private int categoryidpre = 0;
	@Column(name = "category_id_cur")
	private int categoryidcur = 0;
	@Column(name = "distributor_id_pre")
	private int distributoridpre = 0;
	@Column(name = "distributor_id_cur")
	private int distributoridcur = 0;
	@Column(name = "inr_amt_pre")
	private double inramtpre = 0.00;
	@Column(name = "inr_amt_cur")
	private double inramtcur = 0.00;
	@Column(name = "channel_type_id_pre")
	private int channeltypeidpre = 0;
	@Column(name = "channel_type_id_cur")
	private int channeltypeidcur = 0;
	@Column(name = "created_at")
	  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdat;
	@Column(name = "channel_name_pre")
	private String channelnamepre;
	@Column(name = "channel_name_cur")
	private String channelnamecur;
	@Column(name = "mso_id")
	private int msoid = 0;
	@Column(name = "isactive_pre")
	private boolean isactivepre = true;
	@Column(name = "isactive_cur")
	private boolean isactivecur = true;
	@Column(name = "old_ispaid")
	private boolean oldispaid = false;
	@Column(name = "new_ispaid")
	private boolean new_ispaid = false;
	@Column(name = "old_product_id")
	private int oldproductid = 0;
	@Column(name = "new_product_id")
	private int newproductid = 0;

	public ChannelUpdateHistory(String channellogopre, String channellogocur, double channelfreqpre,
			double channelfreqcur, String channeldescpre, String channeldesccur, int tsidpre, int tsidcur,
			int serviceidpre, int serviceidcur, int broadcasterratepre, int broadcasterratecur, int broadcasteridpre,
			int broadcasteridcur, int categoryidpre, int categoryidcur, int distributoridpre, int distributoridcur,
			double inramtpre, double inramtcur, int channeltypeidpre, int channeltypeidcur, String createdat,
			String channelnamepre, String channelnamecur, boolean isactivepre, boolean isactivecur, boolean oldispaid,
			boolean new_ispaid, int oldproductid, int newproductid, int channelid) {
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

	public ChannelUpdateHistory(String channellogopre, String channellogocur, double channelfreqpre,
			double channelfreqcur, String channeldescpre, String channeldesccur, int tsidpre, int tsidcur,
			int serviceidpre, int serviceidcur, int broadcasterratepre, int broadcasterratecur, int broadcasteridpre,
			int broadcasteridcur, int categoryidpre, int categoryidcur, int distributoridpre, int distributoridcur,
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
