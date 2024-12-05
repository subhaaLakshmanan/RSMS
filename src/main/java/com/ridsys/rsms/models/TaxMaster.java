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
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "TaxMaster.getAllTaxMasterList", query = "select id,tax_name as taxname,percentage,tax_applicable as taxapplicable,is_delete as isdelete,if(is_delete,'Deactive','Active')as statusdisplay,tax_type as taxtype,updated_date as updateddate from tax_mst", resultSetMapping = "Mapping.GetAllTaxList")
@NamedNativeQuery(name = "TaxMaster.getTaxMasterById", query = "select id,tax_name as taxname,percentage,tax_applicable as taxapplicable,is_delete as isdelete,if(is_delete,'Deactive','Active')as statusdisplay,tax_type as taxtype,updated_date as updateddate from tax_mst where id=:id", resultSetMapping = "Mapping.GetAllTaxList")
@SqlResultSetMapping(name = "Mapping.GetAllTaxList", classes = {
		@ConstructorResult(targetClass = TaxMaster.class, columns = { @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "taxname", type = String.class),
				@ColumnResult(name = "percentage", type = Double.class),
				@ColumnResult(name = "taxapplicable", type = Boolean.class),
				@ColumnResult(name = "isdelete", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "taxtype", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tax_mst", uniqueConstraints = { @UniqueConstraint(columnNames = "tax_name") })
public class TaxMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "tax_name")
	private String taxname;
	@Column(name = "percentage")
	private double percentage=0.00;
	@Column(name = "tax_applicable")
	private boolean taxapplicable=false;
	@Column(name = "created_by")
	private int created_by=0;
	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private String updateddate;
	@Column(name = "is_delete")
	private boolean isdelete=false;
	@Column(name = "mso_id")
	private int mso_id=0;
	@Column(name = "tax_type")
	private String taxtype;
	@Transient
	private String statusdisplay;

	public TaxMaster(int id, String taxname, double percentage, boolean taxapplicable, boolean isdelete,
			String statusdisplay, String taxtype, String updateddate) {
		super();
		this.id = id;
		this.taxname = taxname;
		this.taxapplicable = taxapplicable;
		this.updateddate = updateddate;
		this.isdelete = isdelete;
		this.taxtype = taxtype;
		this.statusdisplay = statusdisplay;
		this.percentage = percentage;
	}

	public TaxMaster(String taxname, boolean taxapplicable, double percentage, String taxtype, boolean isdelete,
			String updateddate) {
		super();
		this.taxname = taxname;
		this.percentage = percentage;
		this.taxapplicable = taxapplicable;
		this.updateddate = updateddate;
		this.isdelete = isdelete;
		this.taxtype = taxtype;
	}

}
