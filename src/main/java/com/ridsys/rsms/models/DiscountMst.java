package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Data
@Entity
@Table(name = "discount_mst",uniqueConstraints = {@UniqueConstraint(columnNames = "discount_reason")})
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
	    private boolean isDelete;

	    @Column(name = "is_active")
	    private boolean isActive;

	    @Column(name = "created_date")
	    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	    private String createdDate;

	    @Column(name = "mso_id")
	    private Integer msoId;

	    private String remarks;

	    @Column(name = "no_of_days")
	    private Integer noOfDays;

	    private Boolean isPercentage;

	    @Column(name = "discount_value")
	    private Double discountValue;

	    @Column(name = "area_id")
	    private Integer areaId;

	    @Column(name = "package_id")
	    private Integer packageId;

	    @Column(name = "operator_id")
	    private Integer operatorId;

	    private String smartcard;

	    @Column(name = "sub_discount_type")
	    private Integer subDiscountType;

	    @Column(name = "no_of_month")
	    private Integer noOfMonth;

	    @Column(name = "order_id")
	    private Integer orderId;

}
