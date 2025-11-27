package com.ridsys.rsms.models;

import java.math.BigDecimal;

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
import javax.persistence.Transient;

import com.ridsys.rsms.DTO.OpDashboardRetailerDTO;
import com.ridsys.rsms.comm.Dateformat;

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "RetailerMaster.getAllRetailerByOperatorId", query = "select retailer_id as retailerId,retailer_name as retailerName,operator_id as operatorId,username,password,isactive,created_date as createdDate,area_id as areaId,balance,contact_no2 as contactNo2,updated_date as updatedDate,address,sublco_discount as sublcoDiscount,0 as activecount,contact_no as contactNo,false as iswallet,0 as deactivecount,0 as newcount from retailer_master where operator_id=:operatorid", resultSetMapping = "Mapping.GetRetailerDetails")
@SqlResultSetMapping(name = "Mapping.GetRetailerDetails", classes = {
		@ConstructorResult(targetClass = RetailerMaster.class, columns = {
				@ColumnResult(name = "retailerId", type = Integer.class),
				@ColumnResult(name = "retailerName", type = String.class),
				@ColumnResult(name = "operatorId", type = Integer.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "areaId", type = String.class),
				@ColumnResult(name = "balance", type = BigDecimal.class),
				@ColumnResult(name = "contactNo2", type = String.class),
				@ColumnResult(name = "updatedDate", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "sublcoDiscount", type = Integer.class),
				@ColumnResult(name = "activecount", type = Integer.class),
				@ColumnResult(name = "contactNo", type = String.class),
				@ColumnResult(name = "iswallet", type = Boolean.class),
				@ColumnResult(name = "deactivecount", type = Integer.class),
				@ColumnResult(name = "newcount", type = Integer.class)

		}) })

@NamedNativeQuery(name = "RetailerMaster.getRetailerMasterByRetailerId", query = "SELECT r.retailer_id as retailerId, r.retailer_name as retailerName,r.contact_no as contactNo,r.area_id as areaId,GROUP_CONCAT(a.name) AS areaname,r.address FROM retailer_master r JOIN area_mst a ON FIND_IN_SET(a.id, r.area_id) > 0 WHERE r.retailer_id = :retailerid GROUP BY r.retailer_id", resultSetMapping = "Mapping.GetRetailer")
@SqlResultSetMapping(name = "Mapping.GetRetailer", classes = {
		@ConstructorResult(targetClass = RetailerMaster.class, columns = {
				@ColumnResult(name = "retailerId", type = Integer.class),
				@ColumnResult(name = "retailerName", type = String.class),
				@ColumnResult(name = "contactNo", type = String.class),
				@ColumnResult(name = "areaId", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "address", type = String.class),

		}) })

@NamedNativeQuery(name = "RetailerMaster.getRetailerPermissionByRetailerId", query = "SELECT  retailer_id as retailerId,retailer_name as retailerName,operator_id as operatorId,username,password,isactive,created_date as createdDate,area_id as areaId,balance,contact_no2 as contactNo2,updated_date as updatedDate,address,sublco_discount as sublcoDiscount,0 as activecount,contact_no as contactNo,CASE WHEN permission IS NULL THEN 0 ELSE permission END AS permission FROM retailer_master WHERE retailer_id = :retailerid", resultSetMapping = "Mapping.GetRetailerPermission")
@SqlResultSetMapping(name = "Mapping.GetRetailerPermission", classes = {
		@ConstructorResult(targetClass = RetailerMaster.class, columns = {
				@ColumnResult(name = "retailerId", type = Integer.class),
				@ColumnResult(name = "retailerName", type = String.class),
				@ColumnResult(name = "operatorId", type = Integer.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "createdDate", type = String.class),
				@ColumnResult(name = "areaId", type = String.class),
				@ColumnResult(name = "balance", type = BigDecimal.class),
				@ColumnResult(name = "contactNo2", type = String.class),
				@ColumnResult(name = "updatedDate", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "sublcoDiscount", type = Integer.class),
				@ColumnResult(name = "activecount", type = Integer.class),
				@ColumnResult(name = "contactNo", type = String.class),
				@ColumnResult(name = "permission", type = String.class)

		}) })

@NamedNativeQuery(name = "RetailerMaster.getRetailerListByOperatorId", query = "select rl.retailer_id as retailerid,rl.retailer_name as retailername,rl.contact_no2 as mobileno,am.name as areaname,rl.username,rl.balance,if(isactive,'Active','Deactive') as statusdisplay from retailer_master rl join area_mst am on am.id=rl.area_id where rl.operator_id=:operatorid", resultSetMapping = "Mapping.GetOpDashboardRetailerReport")
@SqlResultSetMapping(name = "Mapping.GetOpDashboardRetailerReport", classes = {
		@ConstructorResult(targetClass = OpDashboardRetailerDTO.class, columns = {
				@ColumnResult(name = "retailerid", type = Integer.class),
				@ColumnResult(name = "retailername", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "balance", type = BigDecimal.class),
				@ColumnResult(name = "statusdisplay", type = String.class),

		}) })

@NamedNativeQuery(name = "RetailerMaster.getAllRetailerNameIdByOperatorId", query = "select retailer_id as retailerId,retailer_name as retailerName,operator_id as operatorId from retailer_master where operator_id=:operatorid and Isactive=1", resultSetMapping = "Mapping.GetRetailerList")
@SqlResultSetMapping(name = "Mapping.GetRetailerList", classes = {
		@ConstructorResult(targetClass = RetailerMaster.class, columns = {
				@ColumnResult(name = "retailerId", type = Integer.class),
				@ColumnResult(name = "retailerName", type = String.class),
				@ColumnResult(name = "operatorId", type = Integer.class),

		}) })

@Data
@Entity
@NoArgsConstructor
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
	private BigDecimal balance = BigDecimal.ZERO;

	@Column(name = "updated_date")
	private String updatedDate;

	@Column(name = "address", length = 255)
	private String address;

	@Column(name = "contact_no2", length = 255)
	private String contactNo2;
	@Lob
	private String permission;

	@Column(name = "credit_limit")
	private BigDecimal creditLimit = BigDecimal.ZERO;

//	@Column(name = "lco_group_updated_date", length = 255)
//	private String lcoGroupUpdatedDate;

	@Column(name = "sublco_discount", nullable = true)
	private int sublcoDiscount = 0;
	
	@Column(name="hybrid_id")
	private Long hybridid;

	@Transient
	private int activecount;

	@Transient
	private String areaname;

	@Transient
	private boolean iswallet;
	@Transient
	private int deactivecount;
	@Transient
	private int newcount;

	public RetailerMaster(int retailerId, String retailerName, Integer operatorId, String username, String password,
			Boolean isactive, String createdDate, String areaId, BigDecimal balance, String contactNo2,
			String updatedDate, String address, int sublcoDiscount, int activecount, String contactNo, boolean iswallet,
			int deactivecount, int newcount) {
		super();
		this.retailerId = retailerId;
		this.retailerName = retailerName;
		this.operatorId = operatorId;
		this.username = username;
		this.password = password;
		this.isactive = isactive;
		this.createdDate = createdDate;
		this.areaId = areaId;
		this.balance = balance;
		this.updatedDate = updatedDate;
		this.address = address;
		this.contactNo2 = contactNo2;
		this.sublcoDiscount = sublcoDiscount;
		this.activecount = activecount;
		this.contactNo = contactNo;
		this.iswallet = iswallet;
		this.deactivecount = deactivecount;
		this.newcount = newcount;
	}

	public RetailerMaster(String retailerName, String contactNo, String contactNo2, String address, String password,
			Integer operatorId, Boolean isactive, String username, String createdDate, String areaId,Long hybridid) {
		super();
		this.retailerName = retailerName;
		this.operatorId = operatorId;
		this.username = username;
		this.password = password;
		this.contactNo = contactNo;
		this.isactive = isactive;
		this.createdDate = createdDate;
		this.areaId = areaId;
		this.contactNo2 = contactNo2;
		this.address = address;
		this.username = username;
		this.hybridid=hybridid;
//		this.retailerId = retailerId;
	}

	public RetailerMaster(int retailerId, String retailerName, String contactNo, String areaId, String areaname,
			String address) {
		super();
		this.retailerId = retailerId;
		this.retailerName = retailerName;
		this.contactNo = contactNo;
		this.areaId = areaId;
		this.address = address;
		this.areaname = areaname;
	}

	public RetailerMaster(int retailerId, String retailerName, Integer operatorId, String username, String password,
			Boolean isactive, String createdDate, String areaId, BigDecimal balance, String contactNo2,
			String updatedDate, String address, int sublcoDiscount, int activecount, String contactNo,
			String permission) {
		super();
		this.retailerId = retailerId;
		this.retailerName = retailerName;
		this.operatorId = operatorId;
		this.username = username;
		this.password = password;
		this.isactive = isactive;
		this.createdDate = createdDate;
		this.areaId = areaId;
		this.balance = balance;
		this.updatedDate = updatedDate;
		this.address = address;
		this.contactNo2 = contactNo2;
		this.sublcoDiscount = sublcoDiscount;
		this.activecount = activecount;
		this.contactNo = contactNo;
		this.permission = permission;
	}

	public RetailerMaster(int retailerId, String retailerName, Integer operatorId) {
		super();
		this.retailerId = retailerId;
		this.retailerName = retailerName;
		this.operatorId = operatorId;
	}

//	    @Column(name = "online_sublco",nullable = true)
//	    private Boolean onlineSublco = false;

}
