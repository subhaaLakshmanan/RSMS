package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "retailer_master")
public class RetailerMaster {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "retailer_id", nullable = false)
	    private int retailerId;

	    @Column(name = "retailer_name", length = 255)
	    private String retailerName;

	    @Column(name = "operator_id")
	    private Integer operatorId;

	    @Column(name = "username", nullable = false, unique = true, length = 255)
	    private String username;

	    @Column(name = "password", nullable = false, unique = true, length = 255)
	    private String password;

	    @Column(name = "contact_no", unique = true, length = 255)
	    private String contactNo;

	    @Column(name = "isactive", nullable = true)
	    private Boolean isactive = true;

	    @Column(name = "created_date", nullable = false)
	    private String createdDate;

	    @Column(name = "area_id", length = 255)
	    private String areaId = "-1";

	    @Column(name = "balance")
	    private double balance =0.0;

	    @Column(name = "updated_date")
	    private String updatedDate;

	    @Column(name = "address", length = 255)
	    private String address;

	    @Column(name = "contact_no2", length = 255)
	    private String contactNo2;

	    private String permission;

	    @Column(name = "credit_limit")
	    private double creditLimit;

	    @Column(name = "lco_group_updated_date", length = 255)
	    private String lcoGroupUpdatedDate;

	    @Column(name = "sublco_discount", nullable = true)
	    private int sublcoDiscount = 0;

//	    @Column(name = "online_sublco",nullable = true)
//	    private Boolean onlineSublco = false;
}
