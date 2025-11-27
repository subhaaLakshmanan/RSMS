package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.LcoCommissionDTO;
import com.ridsys.rsms.comm.Dateformat;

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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "LcoCommissionMaster.getlcoCommissionlistBylcogroupId", query = "SELECT id, isactive, product_id as productid,product_name as productname, 0 AS producttype,'Default' as productTypeDisplay,0 AS customeramount,0 AS msoamount, commission_value as commissionvalue,is_percentage as ispercentage, lco_group_id as lcogroupid,0 AS rate FROM lco_commission_master WHERE product_id = 0 AND lco_group_id = :lcogroupid and  isDistributor = false  UNION SELECT lc.id, lc.isactive, lc.product_id as productid,pm.product_name as productname, pm.type as producttype,case when pm.type=0 then 'Default' when pm.type=1 then 'Base package' when pm.type=2 then 'Addon package' else 'Alacarte' end AS productTypeDisplay, pm.customer_amount as customeramount,IF(lc.is_percentage = 0,ROUND((pm.customer_amount - lc.commission_value), 2),ROUND((pm.customer_amount - (pm.rate / 100 * lc.commission_value)), 2)) AS msoamount,lc.commission_value as commissionvalue,lc.is_percentage as ispercentage,lc.lco_group_id as lcogroupid,pm.rate AS rate FROM lco_commission_master AS lc JOIN package_master AS pm ON pm.reference_id = lc.product_id AND pm.type = lc.product_type WHERE lc.product_id > 0 AND pm.is_active = 1 AND pm.is_delete = 0 AND lc.isactive = 1 AND lc.isDistributor=false and lc.lco_group_id = :lcogroupid group by pm.reference_id,pm.type", resultSetMapping = "Mapping.GetLcoCommissionList")
//@NamedNativeQuery(name = "LcoCommissionMaster.getlcoCommissionlistBylcogroupId", query = "SELECT MAX(id) AS id,MAX(isactive) AS isactive,product_id AS productid,product_name AS productname, 0 AS producttype,'Default' AS productTypeDisplay, 0 AS customeramount,0 AS msoamount,  MAX(commission_value) AS commissionvalue,MAX(is_percentage) AS ispercentage,lco_group_id AS lcogroupid,0 AS rate FROM lco_commission_master WHERE  product_id = 0 AND lco_group_id = :lcogroupid  AND isDistributor = FALSE GROUP BY product_id UNION SELECT MAX(lc.id) AS id, MAX(lc.isactive) AS isactive,lc.product_id AS productid,pm.product_name AS productname,pm.type AS producttype,CASE    WHEN pm.type = 0 THEN 'Default' WHEN pm.type = 1 THEN 'Base package' WHEN pm.type = 2 THEN 'Addon package' ELSE 'Alacarte' END AS productTypeDisplay,MAX(pm.customer_amount) AS customeramount,MAX(IF(lc.is_percentage = 0,ROUND((pm.customer_amount - lc.commission_value), 2),ROUND((pm.customer_amount - (pm.rate / 100 * lc.commission_value)), 2))) AS msoamount,  MAX(lc.commission_value) AS commissionvalue,MAX(lc.is_percentage) AS ispercentage,MAX(lc.lco_group_id) AS lcogroupid,MAX(pm.rate) AS rate FROM lco_commission_master AS lc JOIN package_master AS pm  ON pm.reference_id = lc.product_id AND pm.type = lc.product_type WHERE lc.product_id > 0  AND pm.is_active = 1 AND pm.is_delete = 0 AND lc.isactive = 1 AND lc.isDistributor = FALSE AND lc.lco_group_id = :lcogroupid GROUP BY  lc.product_id", resultSetMapping = "Mapping.GetLcoCommissionList")
//@NamedNativeQuery(name = "LcoCommissionMaster.getDistributorCommissionlistBylcogroupId", query = "select id,isactive,product_id as productid,product_name as productname,0 as producttype,'Default' as productTypeDisplay,0 as customeramount,0 as msoamount,commission_value as commissionvalue,is_percentage as ispercentage,lco_group_id as lcogroupid,0 as rate from lco_commission_master  where product_id=0 and lco_group_id=:lcogroupid and isDistributor=true Union select lc.id,lc.isactive,lc.product_id as productid,pm.product_name as productname,pm.type as producttype,case when pm.type=0 then 'Default' when pm.type=1 then 'Base package' when pm.type=2 then 'Addon package' else 'Alacarte' end AS productTypeDisplay,pm.customer_amount as customeramount,round((pm.mso_amount+lc.commission_value),2) as msoamount,lc.commission_value as commissionvalue,lc.is_percentage as ispercentage,lc.lco_group_id as lcogroupid,pm.rate as rate from lco_commission_master as lc join package_master as pm on pm.reference_id=lc.product_id and pm.type=lc.product_type where lc.product_id>0 and pm.is_active=1 and pm.is_delete=0 and lc.isactive=1 and lc.isDistributor=true and lc.lco_group_id=:lcogroupid", resultSetMapping = "Mapping.GetLcoCommissionList")
@NamedNativeQuery(name = "LcoCommissionMaster.getLcoCommissionDetailsById", query = "select id,isactive,product_id as productid,product_name as productname,product_type as producttype,case when product_type=0 then 'Default' when product_type=1 then 'Base package' when product_type=2 then 'Addon package' else 'Alacarte' end AS productTypeDisplay,0 as customeramount,0 as msoamount,commission_value as commissionvalue,is_percentage as ispercentage,lco_group_id as lcogroupid,0 as rate from lco_commission_master where id=:id", resultSetMapping = "Mapping.GetLcoCommissionList")
@SqlResultSetMapping(name = "Mapping.GetLcoCommissionList", classes = {
		@ConstructorResult(targetClass = LcoCommissionMaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "productTypeDisplay", type = String.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "msoamount", type = Double.class),
				@ColumnResult(name = "commissionvalue", type = Double.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "rate", type = Double.class)

		}) })
@NamedNativeQuery(name = "LcoCommissionMaster.getBaseProductMembsershipDetailsByProductTypeAndLcogroupId", query = "SELECT p.package_id as packageid,p.package_name AS productname,p.package_rate AS rate,p.order_id AS productid,pm.customer_amount AS customeramount,ROUND(pm.customer_amount - pm.lco_commission, 2) AS msoamount,0 as commission,false as ispercentage,1 as producttype FROM packages p JOIN package_master pm ON p.order_id = pm.reference_id WHERE p.isactive = 1 AND p.order_id NOT IN (SELECT product_id  FROM  lco_commission_master WHERE isDistributor=false and product_type = :producttype AND lco_group_id = :lcogroupid) AND pm.is_active = 1 AND pm.is_delete = 0 AND pm.type = 1 GROUP BY  p.package_id", resultSetMapping = "Mapping.GetProductMembershipDetails")
@NamedNativeQuery(name = "LcoCommissionMaster.getAddonProductMembsershipDetailsByProductTypeAndLcogroupId", query = "select p.id as packageid,p.addon_package_name as productname,p.addon_package_rate as rate,p.order_id as productid,pm.customer_amount as customeramount,round(pm.customer_amount-pm.lco_commission,2) as msoamount,0 as commission,false as ispercentage,2 as producttype  from addonpackage as p join package_master pm on p.order_id=pm.reference_id where p.is_active=1 and p.order_id not in(select product_id from lco_commission_master where isDistributor=false and product_type=:producttype and lco_group_id=:lcogroupid) and pm.is_active=1 and pm.is_delete=0 and pm.type=2 group by p.id", resultSetMapping = "Mapping.GetProductMembershipDetails")
@NamedNativeQuery(name = "LcoCommissionMaster.getAlacartProductMembershipDetailsByProductTypeAndLcogroupId", query = "select p.channel_id as packageid,p.channel_name as productname,p.inr_amt as rate,p.channel_id as productid,pm.customer_amount as customeramount,round(pm.customer_amount-pm.lco_commission,2) as msoamount,0 as commission,false as ispercentage,3 as producttype  from channel as p join package_master as pm on pm.reference_id=p.channel_id where p.isactive=1 and p.channel_id not in(select product_id from lco_commission_master where isDistributor=false and product_type=:producttype and lco_group_id=:lcogroupid) and pm.is_active=1 and pm.is_delete=0 and pm.type=3 group by p.channel_id", resultSetMapping = "Mapping.GetProductMembershipDetails")
@NamedNativeQuery(name = "LcoCommissionMaster.getDistributorBaseProductMembsershipDetailsByProductTypeAndLcogroupId", query = "SELECT p.package_id as packageid,p.package_name AS productname,p.package_rate AS rate,p.order_id AS productid,pm.customer_amount AS customeramount,ROUND(pm.customer_amount - pm.lco_commission, 2) AS msoamount,0 as commission,false as ispercentage,1 as producttype FROM packages p JOIN package_master pm ON p.order_id = pm.reference_id WHERE p.isactive = 1 AND p.order_id NOT IN (SELECT product_id  FROM  lco_commission_master WHERE isDistributor=true and product_type = :producttype AND lco_group_id = :lcogroupid) AND pm.is_active = 1 AND pm.is_delete = 0 AND pm.type = 1 GROUP BY  p.package_id", resultSetMapping = "Mapping.GetProductMembershipDetails")
@NamedNativeQuery(name = "LcoCommissionMaster.getDistributorAddonProductMembsershipDetailsByProductTypeAndLcogroupId", query = "  select p.id as packageid,p.addon_package_name as productname,p.addon_package_rate as rate,p.order_id as productid,pm.customer_amount as customeramount,round(pm.customer_amount-pm.lco_commission,2) as msoamount,0 as commission,false as ispercentage,2 as producttype  from addonpackage as p join package_master pm on p.order_id=pm.reference_id where p.is_active=1 and p.order_id not in(select product_id from lco_commission_master where isDistributor=true and product_type=:producttype and lco_group_id=:lcogroupid) and pm.is_active=1 and pm.is_delete=0 and pm.type=2 group by p.id", resultSetMapping = "Mapping.GetProductMembershipDetails")
@NamedNativeQuery(name = "LcoCommissionMaster.getDistributorAlacartProductMembershipDetailsByProductTypeAndLcogroupId", query = "select p.channel_id as packageid,p.channel_name as productname,p.inr_amt as rate,p.channel_id as productid,pm.customer_amount as customeramount,round(pm.customer_amount-pm.lco_commission,2) as msoamount,0 as commission,false as ispercentage,3 as producttype  from channel as p join package_master as pm on pm.reference_id=p.channel_id where p.isactive=1 and p.channel_id not in(select product_id from lco_commission_master where isDistributor=true  and product_type=:producttype and lco_group_id=:lcogroupid) and pm.is_active=1 and pm.is_delete=0 and pm.type=3 group by p.channel_id", resultSetMapping = "Mapping.GetProductMembershipDetails")
@SqlResultSetMapping(name = "Mapping.GetProductMembershipDetails", classes = {
		@ConstructorResult(targetClass = LcoCommissionDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "rate", type = Double.class),
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "msoamount", type = Double.class),
				@ColumnResult(name = "commission", type = Double.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class),
				@ColumnResult(name = "producttype", type = Integer.class)

		}) })

@NamedNativeQuery(name = "LcoCommissionMaster.getDistributorCommissionlistBylcogroupId", query = "select id,isactive,product_id as productid,product_name as productname,0 as producttype,'Default' as productTypeDisplay,0 as customeramount,0 as submsoamount,commission_value as commissionvalue,is_percentage as ispercentage,lco_group_id as lcogroupid,0 as rate,0 as msoamount,0 as commission from lco_commission_master  where product_id=0 and lco_group_id=:lcogroupid and isDistributor=true Union select lc.id,lc.isactive,lc.product_id as productid,pm.product_name as productname,pm.type as producttype,case when pm.type=0 then 'Default' when pm.type=1 then 'Base package' when pm.type=2 then 'Addon package' else 'Alacarte' end AS productTypeDisplay,pm.customer_amount as customeramount,round((pm.mso_amount+lc.commission_value),2) as submsoamount,lc.commission_value as commissionvalue,lc.is_percentage as ispercentage,lc.lco_group_id as lcogroupid,pm.rate as rate,round(pm.mso_amount,2) as msoamount,pm.lco_commission as commission from lco_commission_master as lc join package_master as pm on pm.reference_id=lc.product_id and pm.type=lc.product_type where lc.product_id>0 and pm.is_active=1 and pm.is_delete=0 and lc.isactive=1 and lc.isDistributor=true and lc.lco_group_id=:lcogroupid group by pm.reference_id", resultSetMapping = "Mapping.GetDistributorCommissionList")
//@NamedNativeQuery(name = "LcoCommissionMaster.getDistributorCommissionlistBylcogroupId", query = "SELECT  MAX(id) AS id, MAX(isactive) AS isactive, product_id AS productid, product_name AS productname,0 AS producttype,'Default' AS productTypeDisplay,0 AS customeramount, 0 AS submsoamount,    MAX(commission_value) AS commissionvalue, MAX(is_percentage) AS ispercentage, lco_group_id AS lcogroupid, 0 AS rate, 0 AS msoamount,0 AS commission FROM  lco_commission_master  WHERE  product_id = 0 AND lco_group_id = :lcogroupid AND isDistributor = TRUE GROUP BY  product_id UNION SELECT  MAX(lc.id) AS id, MAX(lc.isactive) AS isactive,lc.product_id AS productid, pm.product_name AS productname, pm.type AS producttype, CASE WHEN pm.type = 0 THEN 'Default'WHEN pm.type = 1 THEN 'Base package'WHEN pm.type = 2 THEN 'Addon package' ELSE 'Alacarte' END AS productTypeDisplay,  MAX(pm.customer_amount) AS customeramount, ROUND(MAX(pm.mso_amount + lc.commission_value), 2) AS submsoamount, MAX(lc.commission_value) AS commissionvalue,MAX(lc.is_percentage) AS ispercentage,  MAX(lc.lco_group_id) AS lcogroupid,MAX(pm.rate) AS rate,ROUND(MAX(pm.mso_amount), 2) AS msoamount,MAX(pm.lco_commission) AS commission FROM lco_commission_master AS lc JOIN package_master AS pm  ON pm.reference_id = lc.product_id AND pm.type = lc.product_type WHERE lc.product_id > 0 AND pm.is_active = 1 AND pm.is_delete = 0 AND lc.isactive = 1 AND lc.isDistributor = TRUE AND lc.lco_group_id = :lcogroupid GROUP BY lc.product_id", resultSetMapping = "Mapping.GetDistributorCommissionList")
@SqlResultSetMapping(name = "Mapping.GetDistributorCommissionList", classes = {
		@ConstructorResult(targetClass = LcoCommissionMaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "productTypeDisplay", type = String.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "submsoamount", type = Double.class),
				@ColumnResult(name = "commissionvalue", type = Double.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "rate", type = Double.class),
				@ColumnResult(name = "msoamount", type = Double.class),
				@ColumnResult(name = "commission", type = Double.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "lco_commission_master")
public class LcoCommissionMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "product_id")
	private int productid = 0;
	@Column(name = "commission_value")
	private double commissionvalue = 0.00;
	@Column(name = "percentage_value")
	private double percentagevalue = 0.00;
	@Column(name = "isactive")
	private boolean isactive = true;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "created_by")
	private String createdby;
	@Column(name = "updated_by")
	private String updatedby;
	@Column(name = "product_type")
	private int producttype = 0;
	@Column(name = "is_default")
	private boolean isdefault = false;
	@Column(name = "product_name")
	private String productname;
	@Column(name = "is_percentage")
	private boolean ispercentage = false;
	@Column(name = "submso_percent_value")
	private int submsopercentvalue = 0;
	@Column(name = "lco_group_id")
	private int lcogroupid = 0;
	private boolean isDistributor = false;
	@Transient
	private double customeramount;
	@Transient
	private double msoamount;
	@Transient
	private double rate;
	@Transient
	private String productTypeDisplay;
	@Transient
	private double submsoamount;
	@Transient
	private double commission;

	public LcoCommissionMaster(int productid, double commissionvalue, double percentagevalue, boolean isactive,
			String createddate, String createdby, int producttype, String productname, boolean ispercentage,
			int lcogroupid) {
		super();
		this.productid = productid;
		this.commissionvalue = commissionvalue;
		this.percentagevalue = percentagevalue;
		this.isactive = isactive;
		this.createddate = createddate;
		this.createdby = createdby;
		this.producttype = producttype;
		this.productname = productname;
		this.ispercentage = ispercentage;
		this.lcogroupid = lcogroupid;
	}

	public LcoCommissionMaster(int id, boolean isactive, int productid, String productname, int producttype,
			String productTypeDisplay, double customeramount, double msoamount, double commissionvalue,
			boolean ispercentage, int lcogroupid, double rate) {
		super();
		this.productid = productid;
		this.commissionvalue = commissionvalue;
		this.isactive = isactive;
		this.producttype = producttype;
		this.productname = productname;
		this.ispercentage = ispercentage;
		this.lcogroupid = lcogroupid;
		this.customeramount = customeramount;
		this.msoamount = msoamount;
		this.id = id;
		this.productTypeDisplay = productTypeDisplay;
		this.rate = rate;
	}

	public LcoCommissionMaster(int productid, double commissionvalue, double percentagevalue, boolean isactive,
			String createddate, String createdby, int producttype, String productname, boolean ispercentage,
			int lcogroupid, int submsopercentvalue) {
		super();
		this.productid = productid;
		this.commissionvalue = commissionvalue;
		this.percentagevalue = percentagevalue;
		this.isactive = isactive;
		this.createddate = createddate;
		this.createdby = createdby;
		this.producttype = producttype;
		this.productname = productname;
		this.ispercentage = ispercentage;
		this.lcogroupid = lcogroupid;
		this.submsopercentvalue = submsopercentvalue;
	}

	public LcoCommissionMaster(int productid, double commissionvalue, boolean isactive, String createddate,
			int producttype, String productname, int lcogroupid, boolean isDistributor) {
		super();
		this.productid = productid;
		this.commissionvalue = commissionvalue;
		this.isactive = isactive;
		this.createddate = createddate;
		this.lcogroupid = lcogroupid;
		this.isDistributor = isDistributor;
		this.producttype = producttype;
		this.productname = productname;
	}

	public LcoCommissionMaster(int id, boolean isactive, int productid, String productname, int producttype,
			String productTypeDisplay, double customeramount, double submsoamount, double commissionvalue,
			boolean ispercentage, int lcogroupid, double rate, double msoamount, double commission) {
		super();
		this.productid = productid;
		this.commissionvalue = commissionvalue;
		this.isactive = isactive;
		this.producttype = producttype;
		this.productname = productname;
		this.ispercentage = ispercentage;
		this.lcogroupid = lcogroupid;
		this.customeramount = customeramount;
		this.msoamount = msoamount;
		this.submsoamount = submsoamount;
		this.id = id;
		this.productTypeDisplay = productTypeDisplay;
		this.rate = rate;
		this.commission = commission;
	}

}
