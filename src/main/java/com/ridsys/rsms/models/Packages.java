package com.ridsys.rsms.models;

//import org.hibernate.validator.constraints.NotBlank;

import com.ridsys.rsms.DTO.PackageMasterDTO;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Packages.getBaseListByType", query = "SELECT p.package_id as packageid, p.package_name as productname, p.order_id as orderid FROM packages AS p JOIN package_master AS pm ON pm.reference_id = p.order_id WHERE pm.is_delete = 0 GROUP BY p.package_id, p.package_name, p.order_id;", resultSetMapping = "Mapping.GetBaseList")
@SqlResultSetMapping(name = "Mapping.GetBaseList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {

				@ColumnResult(name ="packageid", type = Integer.class),
				@ColumnResult(name="productname",type = String.class),
				@ColumnResult(name="orderid",type = Integer.class)
				}) 
		})

@NamedNativeQuery(name="Packages.getOperatorListByProductid",query = "SELECT CASE WHEN (operator_list IS NULL OR operator_list = '' OR operator_list = 'null') THEN 0 ELSE operator_list END AS operatorlist FROM packages WHERE package_id = :productid",resultSetMapping = "Mapping.GetOperatorList")
@SqlResultSetMapping(name = "Mapping.GetOperatorList",classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class,columns = {
				@ColumnResult(name="operatorlist",type=String.class),
					
				
				
		})
})

@Entity
@Data
@NoArgsConstructor
@Table(name="packages",uniqueConstraints = {@UniqueConstraint(columnNames = "package_name")})
public class Packages {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="package_id")
	private int packageid;
	@Column(name="package_name")
	private String packagename;
	@Column(name="package_desc")
	private String packagedesc;
//	@NotBlank
	@Column(name="package_logo")
	private String packagelogo;
	@Lob
	@Column(name="channel_list")
	private String channellist;
	@Column(name="package_rate")
	private double packagerate;
	@Column(name="isactive")
	private boolean isactive;
	@Column(name="created_date")
	private String createddate;
	@Column(name="mso_id")
	private int msoid;
	@Column(name="order_id")
	private int orderid;
	@Column(name="isoperator")
	private boolean isoperator;
	@Column(name="updated_date")
	private String updateddate;
	@Column(name="operator_list")
	private String operatorlist;
	@Column(name="disply_order")
	private int displayorder;
	@Column(name="is_fta")
	private boolean isfta;
	@Transient
	private double customeramount;
	@Transient
	private boolean ispercentage;
	public Packages(String created_date,boolean isactive, int orderid,String packagedesc,String packagename, double packagerate) {
		super();
		this.packagename = packagename;
		this.packagedesc = packagedesc;
		this.packagerate = packagerate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.orderid = orderid;
//		this.package_logo=package_logo;
	}
	public Packages(String createddate,boolean isactive, int orderid,String packagedesc,String packagename, double packagerate,String channellist,String packagelogo) {
		super();
		this.packagename = packagename;
		this.packagedesc = packagedesc;
		this.packagerate = packagerate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.orderid = orderid;
		this.channellist=channellist;
		this.packagelogo=packagelogo;

	}	
	public Packages(String createddate,boolean isactive, int orderid,String packagedesc,String packagename, double packagerate,String packagelogo) {
		super();
		this.packagename = packagename;
		this.packagedesc = packagedesc;
		this.packagerate = packagerate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.orderid = orderid;
		this.packagelogo=packagelogo;
	}

}
