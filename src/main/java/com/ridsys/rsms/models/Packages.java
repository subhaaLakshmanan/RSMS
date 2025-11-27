package com.ridsys.rsms.models;

//import org.hibernate.validator.constraints.NotBlank;

import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PackagesDTO;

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
import javax.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Packages.getBaseListByType", query = "SELECT p.package_id as packageid, p.package_name as productname, p.order_id as orderid FROM packages AS p JOIN package_master AS pm ON pm.reference_id = p.order_id WHERE pm.is_delete = 0 and pm.type=:type GROUP BY p.package_id, p.package_name, p.order_id", resultSetMapping = "Mapping.GetBaseList")
@SqlResultSetMapping(name = "Mapping.GetBaseList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {

				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "orderid", type = Integer.class) }) })

@NamedNativeQuery(name = "Packages.getOperatorListByProductid", query = "SELECT CASE WHEN (operator_list IS NULL OR operator_list = '' OR operator_list = 'null') THEN 0 ELSE operator_list END AS operatorlist FROM packages WHERE package_id = :productid", resultSetMapping = "Mapping.GetOperatorList")
@SqlResultSetMapping(name = "Mapping.GetOperatorList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "operatorlist", type = String.class),

		}) })

@NamedNativeQuery(name = "Packages.getPackageDetailsById", query = "select ps.package_id as packageid,ps.package_name as packagename,round(pm.rate, 2) as mrp,round(pm.tax, 2) as tax,round(round(pm.rate, 2)+round(pm.tax, 2), 2) as customeramount,round(pm.rate-(pm.rate*20/100)+pm.tax, 2) as lcoamount,ps.channel_list as channellist,cm.cas_name as casname from packages ps join package_master pm on pm.reference_id=ps.order_id join cas_master cm on cm.id=pm.cas_type where ps.package_id=:packageid and  pm.type =1 group by ps.package_id", resultSetMapping = "Mapping.GetPackageDetails")
@SqlResultSetMapping(name = "Mapping.GetPackageDetails", classes = {
		@ConstructorResult(targetClass = PackagesDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "mrp", type = BigDecimal.class), @ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "channellist", type = String.class),
				@ColumnResult(name = "casname", type = String.class),

		}) })

@NamedNativeQuery(name = "Packages.getBaselistByCastype", query = "select pm.cas_product_id as casproductid,pk.package_name as packagename,ifnull(pk.channel_list,'0') as channellistname,pm.is_active as isactive from package_master as pm join packages as pk  on pk.order_id=pm.reference_id where pm.type=1 and pm.cas_type=:castype", resultSetMapping = "Mapping.GetBaselist")
@SqlResultSetMapping(name = "Mapping.GetBaselist", classes = {
		@ConstructorResult(targetClass = PackagesDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "channellistname", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),

		}) })

@NamedNativeQuery(name = "Packages.getallactivelist", query = "select p.package_id,p.package_name,p.package_logo,p.package_desc,p.channel_list,p.package_rate,p.isactive,p.created_date,if(p.mso_id is null,0,p.mso_id) as mso_id,p.order_id,p.isoperator,p.updated_date,if(p.disply_order is null,0,p.disply_order) as disply_order,p.operator_list,p.is_fta,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as customeramount from packages p left join lco_commission_master lcm on lcm.product_id=p.order_id  where p.isactive=true and lcm.product_type=1 and lcm.lco_group_id=1 and lcm.isDistributor=false  order by p.package_name", resultSetMapping = "Mapping.GetPackagesList")
//@NamedNativeQuery(name = "Packages.getallactivelist", query = "select p.package_id,p.package_name,p.package_logo,p.package_desc,p.channel_list,p.package_rate,p.isactive,p.created_date,if(p.mso_id is null,0,p.mso_id) as mso_id,p.order_id,p.isoperator,p.updated_date,if(p.disply_order is null,0,p.disply_order) as disply_order,p.operator_list,p.is_fta,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as customeramount from packages p left join lco_commission_master lcm on lcm.product_id=p.order_id join package_master pm on pm.reference_id=p.order_id where p.isactive=true and pm.is_delete=0 and lcm.product_type=1 and lcm.lco_group_id=1 and lcm.isDistributor=false and pm.type=1  group by pm.reference_id order by p.package_name", resultSetMapping = "Mapping.GetPackagesList")
@SqlResultSetMapping(name = "Mapping.GetPackagesList", classes = {
		@ConstructorResult(targetClass = Packages.class, columns = {
				@ColumnResult(name = "package_id", type = Integer.class),
				@ColumnResult(name = "package_name", type = String.class),
				@ColumnResult(name = "package_logo", type = String.class),
				@ColumnResult(name = "package_desc", type = String.class),
				@ColumnResult(name = "channel_list", type = String.class),
				@ColumnResult(name = "package_rate", type = Double.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "created_date", type = String.class),
				@ColumnResult(name = "mso_id", type = Integer.class),
				@ColumnResult(name = "order_id", type = Integer.class),
				@ColumnResult(name = "isoperator", type = Boolean.class),
				@ColumnResult(name = "updated_date", type = String.class),
				@ColumnResult(name = "disply_order", type = Integer.class),
				@ColumnResult(name = "operator_list", type = String.class),
				@ColumnResult(name = "is_fta", type = Boolean.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class),
				@ColumnResult(name = "customeramount", type = Double.class),

		}) })
@Entity
@Data
@NoArgsConstructor
@Table(name = "packages", uniqueConstraints = { @UniqueConstraint(columnNames = "package_name") })
public class Packages {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "package_id")
	private int packageid;
	@Column(name = "package_name")
	private String packagename;
	@Column(name = "package_desc")
	private String packagedesc;
	@Column(name = "package_logo")
	private String packagelogo;
	@Lob
	@Column(name = "channel_list")
	private String channellist;
	@Column(name = "package_rate")
	private double packagerate = 0.00;
	@Column(name = "isactive")
	private boolean isactive = true;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "mso_id")
	private int msoid = 0;
	@Column(name = "order_id")
	private int orderid = 0;
	@Column(name = "isoperator")
	private boolean isoperator = false;
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "operator_list")
	private String operatorlist;
	@Column(name = "disply_order")
	private int displayorder = 0;
	@Column(name = "is_fta")
	private boolean isfta = false;
	@Transient
	private double customeramount;
	@Transient
	private boolean ispercentage;

	public Packages(String created_date, boolean isactive, int orderid, String packagedesc, String packagename,
			double packagerate) {
		super();
		this.packagename = packagename;
		this.packagedesc = packagedesc;
		this.packagerate = packagerate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.orderid = orderid;
//		this.package_logo=package_logo;
	}

	public Packages(String createddate, boolean isactive, int orderid, String packagedesc, String packagename,
			double packagerate, String channellist, String packagelogo) {
		super();
		this.packagename = packagename;
		this.packagedesc = packagedesc;
		this.packagerate = packagerate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.orderid = orderid;
		this.channellist = channellist;
		this.packagelogo = packagelogo;

	}

	public Packages(String createddate, boolean isactive, int orderid, String packagedesc, String packagename,
			String operatorlist, double packagerate, String packagelogo, String channellist) {
		super();
		this.packagename = packagename;
		this.packagedesc = packagedesc;
		this.packagerate = packagerate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.orderid = orderid;
		this.packagelogo = packagelogo;
		this.operatorlist = operatorlist;
		this.channellist = channellist;

	}

	public Packages(int packageid, String packagename, String packagelogo, String packagedesc, String channellist,
			double packagerate, boolean isactive, String createddate, int msoid, int orderid, boolean isoperator,
			String updateddate, int displayorder, String operatorlist, boolean isfta, boolean ispercentage,
			double customeramount) {
		super();
		this.packageid = packageid;
		this.packagename = packagename;
		this.packagedesc = packagedesc;
		this.packagelogo = packagelogo;
		this.channellist = channellist;
		this.packagerate = packagerate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.msoid = msoid;
		this.orderid = orderid;
		this.isoperator = isoperator;
		this.updateddate = updateddate;
		this.operatorlist = operatorlist;
		this.displayorder = displayorder;
		this.isfta = isfta;
		this.customeramount = customeramount;
		this.ispercentage = ispercentage;
	}

}
