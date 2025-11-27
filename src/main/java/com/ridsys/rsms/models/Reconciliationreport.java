package com.ridsys.rsms.models;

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

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.ReconcialiationDTO;

import lombok.Data;

@NamedNativeQuery(name = "Reconciliationreport.getReconciliationreportByFromdateTodate", query = "select id,smsproductname,smsproductid,casproductname,casproductid,producttype,syncdate as logdate,ismismatch as ismatch,smsproductlist as smschannelname,casproductlist as caschannelname,mismatchsms as smsmismatch,mismatchcas as casmismatch from reconciliationreport where date(syncdate) between :fromdate and :todate", resultSetMapping = "Mapping.ReconciliationMapping")

@SqlResultSetMapping(name = "Mapping.ReconciliationMapping", classes = {
		@ConstructorResult(targetClass = ReconcialiationDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smsproductname", type = String.class),
				@ColumnResult(name = "smsproductid", type = Integer.class),
				@ColumnResult(name = "casproductname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "ismatch", type = Boolean.class),
				@ColumnResult(name = "smschannelname", type = String.class),
				@ColumnResult(name = "caschannelname", type = String.class),
				@ColumnResult(name = "smsmismatch", type = String.class),
				@ColumnResult(name = "casmismatch", type = String.class)

		}) })


@Entity
@Data
@Table(name = "reconciliationreport")
public class Reconciliationreport {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(length = 100)
	private String smsproductname;

	private Integer smsproductid;

	@Column(length = 100)
	private String casproductname;

	private Integer casproductid;

	private Integer producttype;

	@Column(columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String syncdate;

	private Boolean ismismatch;

	@Lob
	@Column(name="smsproductlist")
	private String smsproductlist;

	@Lob
	@Column(name="casproductlist")
	private String casproductlist;

	@Lob
	@Column(name="mismatchsms")
	private String mismatchsms;

	@Lob
	@Column(name="mismatchcas")
	private String mismatchcas;
}
