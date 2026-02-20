package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@Table(name = "discount_mst", uniqueConstraints = { @UniqueConstraint(columnNames = "discount_reason") })
public class DiscountMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "discount_reason")
	private String discountReason;

	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updatedDate;

	@Column(name = "is_delete")
	private boolean isDelete = false;

	@Column(name = "is_active")
	private boolean isActive = true;

	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createdDate;

	@Column(name = "mso_id")
	private Integer msoId = 0;

	private String remarks;

	@Column(name = "no_of_days")
	private Integer noOfDays = 0;

	private Boolean isPercentage = false;

	@Column(name = "discount_value")
	private Double discountValue = 0.00;

	@Column(name = "area_id")
	private Integer areaId = 0;

	@Column(name = "package_id")
	private Integer packageId = 0;

	@Column(name = "operator_id")
	private Integer operatorId = 0;

	private String smartcard;

	@Column(name = "sub_discount_type")
	private Integer subDiscountType = 0;

	@Column(name = "no_of_month")
	private Integer noOfMonth = 0;

	@Column(name = "order_id")
	private Integer orderId = 0;
	
	@Column(name="ismsodiscount")
	private boolean ismsodiscount=false;
	
	@Column(name="commission")
	private double commission=0;
	
	@Column(name="package_type")
	private int packagetype;

	public DiscountMst(Integer packageId, Integer operatorId, Integer areaId, Boolean isPercentage,
			Double discountValue, String createdDate, boolean isActive, boolean isDelete, Integer subDiscountType,double commission,int packagetype) {
		super();
		this.packageId = packageId;
		this.operatorId = operatorId;
		this.areaId = areaId;
		this.isPercentage = isPercentage;
		this.discountValue = discountValue;
		this.createdDate = createdDate;
		this.isActive = isActive;
		this.isDelete = isDelete;
		this.subDiscountType = subDiscountType;
		this.commission=commission;
		this.packagetype=packagetype;
		
	}

	public DiscountMst(Integer packageId, Integer operatorId, String smartcard, Boolean isPercentage,
			Double discountValue, String createdDate, boolean isActive, boolean isDelete, Integer subDiscountType,double commission,int packagetype) {
		super();

		this.packageId = packageId;
		this.operatorId = operatorId;
		this.smartcard = smartcard;
		this.isPercentage = isPercentage;
		this.discountValue = discountValue;
		this.createdDate = createdDate;
		this.isActive = isActive;
		this.isDelete = isDelete;
		this.subDiscountType = subDiscountType;
		this.commission=commission;
		this.packagetype=packagetype;
	}

	public DiscountMst(Integer packageId, Integer operatorId, Boolean isPercentage, Double discountValue,
			String createdDate, boolean isActive, boolean isDelete, Integer noOfMonth, Integer subDiscountType,boolean ismsodiscount,double commission,int packagetype) {
		super();
		this.packageId = packageId;
		this.operatorId = operatorId;
		this.isPercentage = isPercentage;
		this.discountValue = discountValue;
		this.createdDate = createdDate;
		this.isActive = isActive;
		this.isDelete = isDelete;
		this.noOfMonth = noOfMonth;
		this.subDiscountType = subDiscountType;
		this.ismsodiscount=ismsodiscount;
		this.commission=commission;
		this.packagetype=packagetype;

	}

}
