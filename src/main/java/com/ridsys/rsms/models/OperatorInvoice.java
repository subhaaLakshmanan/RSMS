package com.ridsys.rsms.models;

import java.math.BigDecimal;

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

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "OperatorInvoice.getOperatorInvoiceByMonthAndDate", query = "select id,operator_id as operatorId,invoice_date as invoiceDate,invoice_no as invoiceNo,base_amount as baseAmount,addon_base as addonBase,alacarte_base as alacarteBase,created_date as createdDate,updated_date as updatedDate,extra1,coalesce(extra2,'-') as extra2,coalesce(extra3,'-') as extra3 from operator_invoice where month(invoice_date)=:month and year(invoice_date)=:year", resultSetMapping = "Mapping.GetOperatorInvoiceDetails")
@SqlResultSetMapping(name = "Mapping.GetOperatorInvoiceDetails", classes = {
		@ConstructorResult(targetClass = OperatorInvoice.class, columns = {
				@ColumnResult(name = "id", type = Long.class), @ColumnResult(name = "operatorId", type = Integer.class),
				@ColumnResult(name = "invoiceDate", type = String.class),
				@ColumnResult(name = "invoiceNo", type = Long.class),
				@ColumnResult(name = "baseAmount", type = BigDecimal.class),
				@ColumnResult(name = "addonBase", type = BigDecimal.class),
				@ColumnResult(name = "alacarteBase", type = BigDecimal.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "updatedDate", type = String.class),
				@ColumnResult(name = "extra1", type = String.class),
				@ColumnResult(name = "extra2", type = String.class), @ColumnResult(name = "extra3", type = String.class)

		}) })
@Entity
@Data
@NoArgsConstructor
@Table(name = "operator_invoice")
public class OperatorInvoice {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "operator_id")
	private Integer operatorId = 0;

	@Column(name = "invoice_date")
	@JsonFormat(pattern = "yyyy-dd-mm HH:mm:ss")
	private String invoiceDate;

	@Column(name = "invoice_no")
	private Long invoiceNo = 0l;

	@Column(name = "fta_base_amount")
	private BigDecimal ftaBaseAmount = BigDecimal.ZERO;

	@Column(name = "base_amount")
	private BigDecimal baseAmount = BigDecimal.ZERO;

	@Column(name = "addon_base")
	private BigDecimal addonBase = BigDecimal.ZERO;

	@Column(name = "alacarte_base")
	private BigDecimal alacarteBase = BigDecimal.ZERO;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-dd-mm HH:mm:ss")
	private String createdDate;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-dd-mm HH:mm:ss")
	private String updatedDate;

	@Column(name = "extra1")
	private String extra1;

	@Column(name = "extra2")
	private String extra2;

	@Column(name = "extra3")
	private String extra3;

	public OperatorInvoice(Long id, Integer operatorId, String invoiceDate, Long invoiceNo, BigDecimal baseAmount,
			BigDecimal addonBase, BigDecimal alacarteBase, String createdDate, String updatedDate, String extra1,
			String extra2, String extra3) {
		super();
		this.id = id;
		this.operatorId = operatorId;
		this.invoiceDate = invoiceDate;
		this.invoiceNo = invoiceNo;
		this.baseAmount = baseAmount;
		this.addonBase = addonBase;
		this.alacarteBase = alacarteBase;
		this.createdDate = createdDate;
		this.updatedDate = updatedDate;
		this.extra1 = extra1;
		this.extra2 = extra2;
		this.extra3 = extra3;
	}

	public OperatorInvoice(Integer operatorId, String invoiceDate, Long invoiceNo, BigDecimal ftaBaseAmount,
			BigDecimal baseAmount, BigDecimal addonBase, BigDecimal alacarteBase, String extra1, String createdDate) {
		super();
//		System.out.println("");
		this.operatorId = operatorId;
		this.invoiceDate = invoiceDate;
		this.invoiceNo = invoiceNo;
		this.ftaBaseAmount = ftaBaseAmount;
		this.baseAmount = baseAmount;
		this.addonBase = addonBase;
		this.alacarteBase = alacarteBase;
		this.createdDate = createdDate;
		this.extra1 = extra1;
	}

}
