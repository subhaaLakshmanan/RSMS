package com.ridsys.rsms.models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PaymentChannelDTO;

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
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "PaymentChannel.getAllPaymentChannelList", query = "select ch.channel_name as channelname,pm.service_id as serviceid,op.operator_name as operatorname,pm.operator_id as operatorid,op.balance,coalesce(pm.lcn,0) as lcn,pm.channel_rate as channelrate,pm.tax,pm.lco_price as lcoprice,IF(pm.expiry_date IS NULL, NOW(), pm.expiry_date) AS expirydate,IF(pm.isactive = 0, 'Deactive', 'Active') AS statusdisplay,pm.id,IF(pm.expiry_date > NOW(), 'Not Expired', 'Expired') AS expirystatus,pm.created_date as createddate,op.Contact_Number1 as mobileno,ch.channel_id as channelid from payment_channel as pm join operator as op on op.operator_id=pm.operator_id join channel as ch on ch.channel_id=pm.channel_id", resultSetMapping = "Mapping.GetPaymentList")
@NamedNativeQuery(name = "PaymentChannel.getPaymentChannelBySeriviceId", query = "SELECT ch.channel_name as channelname,pm.service_id as serviceid,op.operator_name as operatorname,pm.operator_id as operatorid,op.balance,coalesce(pm.lcn,0) as lcn,pm.channel_rate as channelrate,pm.tax,pm.lco_price as lcoprice,IF(pm.expiry_date IS NULL, NOW(), pm.expiry_date) AS expirydate,IF(pm.isactive = 0, 'Deactive', 'Active') AS statusdisplay,pm.id,IF(pm.expiry_date > NOW(), 'Not Expired', 'Expired') AS expirystatus,pm.created_date as createddate,op.Contact_Number1 as mobileno,ch.channel_id as channelid FROM payment_channel AS pm JOIN operator AS op ON op.operator_id = pm.operator_id JOIN channel AS ch ON ch.channel_id = pm.channel_id WHERE  pm.service_id =:serviceid", resultSetMapping = "Mapping.GetPaymentList")
@SqlResultSetMapping(name = "Mapping.GetPaymentList", classes = {
		@ConstructorResult(targetClass = PaymentChannelDTO.class, columns = {
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "serviceid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "balance", type = Double.class), @ColumnResult(name = "lcn", type = Integer.class),
				@ColumnResult(name = "channelrate", type = BigDecimal.class),
				@ColumnResult(name = "tax", type = BigDecimal.class),
				@ColumnResult(name = "lcoprice", type = BigDecimal.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "id", type = Long.class),
				@ColumnResult(name = "expirystatus", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "channelid", type = Integer.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "payment_channel")
public class PaymentChannel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "channel_id", nullable = false)
	private Integer channelId = 0;

	@Column(name = "service_id", unique = true)
	private Integer serviceId = 0;

	@Column(name = "channel_name")
	private String channelName;

	@Column(name = "channel_rate")
	private BigDecimal channelRate = BigDecimal.ZERO;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "isactive")
	private Boolean isActive = true;

	@Column(name = "due_date")
	private Integer dueDate = 0;

	@Column(name = "operator_id")
	private Integer operatorId = 0;

	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expiryDate;

	@Column(name = "tax")
	private BigDecimal tax = BigDecimal.ZERO;

	@Column(name = "lco_price")
	private BigDecimal lcoPrice = BigDecimal.ZERO;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(name = "lcn")
	private int lcn = 0;

	public PaymentChannel(Integer channelId, String channelName, Integer serviceId, int lcn, Integer operatorId,
			BigDecimal lcoPrice, BigDecimal tax, BigDecimal channelRate, boolean isActive, String createdDate) {
		super();
		this.channelId = channelId;
		this.serviceId = serviceId;
		this.channelName = channelName;
		this.operatorId = operatorId;
		this.tax = tax;
		this.lcoPrice = lcoPrice;
		this.lcn = lcn;
		this.channelRate = channelRate;
		this.isActive = isActive;
		this.createdDate = createdDate;
	}

}
