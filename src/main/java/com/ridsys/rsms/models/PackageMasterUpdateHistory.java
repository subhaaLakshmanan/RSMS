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
@AllArgsConstructor
@NoArgsConstructor
@Table(name="package_master_update_history")
public class PackageMasterUpdateHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="product_name_pre")
	private String product_name_pre;
	@Column(name="product_name_cur")
	private String product_name_cur;
	@Column(name="reference_id_pre")
	private int reference_id_pre;
	@Column(name="reference_id_cur")
	private int reference_id_cur;
	@Column(name="rate_pre")
	private double rate_pre;
	@Column(name="rate_cur")
	private double rate_cur;
	@Column(name="cas_type_pre")
	private int cas_type_pre;
	@Column(name="cas_type_cur")
	private int cas_type_cur;
	@Column(name="type_pre")
	private int type_pre;
	@Column(name="type_cur")
	private int type_cur;
	@Column(name="isdefault_package_pre")
	private boolean isdefault_package_pre;
	@Column(name="isdefault_package_cur")
	private boolean isdefault_package_cur;
	@Column(name="log_date")
	private String log_date;
	@Column(name="package_id")
	private int package_id;
	@Column(name="cas_product_id_pre")
	private int cas_product_id_pre;
	@Column(name="cas_product_id_cur")
	private int cas_product_id_cur;
	@Column(name="tax_pre")
	private double tax_pre;
	@Column(name="tax_cur")
	private double tax_cur;
	@Column(name="lco_commission_pre")
	private double lco_commission_pre;
	@Column(name="lco_commission_cur")
	private double lco_commission_cur;
	public PackageMasterUpdateHistory(String product_name_pre, String product_name_cur, int reference_id_pre,
			int reference_id_cur, double rate_pre, double rate_cur, int cas_type_pre, int cas_type_cur, int type_pre,
			int type_cur, boolean isdefault_package_pre, boolean isdefault_package_cur, String log_date, int package_id,
			int cas_product_id_pre, int cas_product_id_cur, double tax_pre, double tax_cur, double lco_commission_pre,
			double lco_commission_cur) {
		super();
		this.product_name_pre = product_name_pre;
		this.product_name_cur = product_name_cur;
		this.reference_id_pre = reference_id_pre;
		this.reference_id_cur = reference_id_cur;
		this.rate_pre = rate_pre;
		this.rate_cur = rate_cur;
		this.cas_type_pre = cas_type_pre;
		this.cas_type_cur = cas_type_cur;
		this.type_pre = type_pre;
		this.type_cur = type_cur;
		this.isdefault_package_pre = isdefault_package_pre;
		this.isdefault_package_cur = isdefault_package_cur;
		this.log_date = log_date;
		this.package_id = package_id;
		this.cas_product_id_pre = cas_product_id_pre;
		this.cas_product_id_cur = cas_product_id_cur;
		this.tax_pre = tax_pre;
		this.tax_cur = tax_cur;
		this.lco_commission_pre = lco_commission_pre;
		this.lco_commission_cur = lco_commission_cur;
	}
	public PackageMasterUpdateHistory( String product_name_pre, String product_name_cur,int cas_type_pre, int cas_type_cur, boolean isdefault_package_pre, boolean isdefault_package_cur, 
			double rate_pre, double rate_cur, int cas_product_id_pre, int cas_product_id_cur,int reference_id_pre,
			int reference_id_cur, int type_pre,
			int type_cur, 
			int package_id,String log_date) {
		super();
		
		this.product_name_pre = product_name_pre;
		this.product_name_cur = product_name_cur;
		this.reference_id_pre = reference_id_pre;
		this.reference_id_cur = reference_id_cur;
		this.rate_pre = rate_pre;
		this.rate_cur = rate_cur;
		this.cas_type_pre = cas_type_pre;
		this.cas_type_cur = cas_type_cur;
		this.type_pre = type_pre;
		this.type_cur = type_cur;
		this.isdefault_package_pre = isdefault_package_pre;
		this.isdefault_package_cur = isdefault_package_cur;
		this.package_id = package_id;
		this.log_date = log_date;
		this.cas_product_id_pre = cas_product_id_pre;
		this.cas_product_id_cur = cas_product_id_cur;
		
	}
	
	
	

}
