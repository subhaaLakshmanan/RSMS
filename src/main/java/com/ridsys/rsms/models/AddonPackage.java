package com.ridsys.rsms.models;

import javax.persistence.SqlResultSetMapping;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AddonPackDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;

import javax.annotation.Generated;
import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedNativeQuery;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "AddonPackage.getReferenceById", query = "select ap.addon_package_name,round(ap.addon_package_rate,2) as addon_package_rate,ap.order_id,ap.is_active from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name", resultSetMapping = "Mapping.GetaddonDetails")
@SqlResultSetMapping(name = "Mapping.GetaddonDetails", classes = {
		@ConstructorResult(targetClass = AddonPackage.class, columns = {
				@ColumnResult(name = "addon_package_name", type = String.class),
				@ColumnResult(name = "addon_package_rate", type = Double.class),
				@ColumnResult(name = "order_id", type = Integer.class),
				@ColumnResult(name = "is_active", type = Boolean.class),

		}) })
//@NamedNativeQuery(name="addonpackage.getaddoniddetails",query = " select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where find_in_set(order_id,:addonlist)",resultSetMapping = "Mapping.GetaddonIdDetails")
//@SqlResultSetMapping(name = "Mapping.GetaddonIdDetails",classes = {
//				@ConstructorResult(targetClass = addonpackage.class,columns = {
//				@ColumnResult(name="id",type = Integer.class),
//				@ColumnResult(name="addon_package_name",type = String.class),
//				@ColumnResult(name="order_id",type=Integer.class),
//				@ColumnResult(name="addon_package_rate",type=Double.class),
//				@ColumnResult(name="is_active",type = Boolean.class),
//							
//				
//		})
//})

@NamedNativeQuery(name = "AddonPackage.getaddoniddetails", query = " select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where find_in_set(order_id,:addonlist)", resultSetMapping = "Mapping.Getaddondetail")
//@NamedNativeQuery(name="addonpackage.getavilablechan",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name = "AddonPackage.getavilablechan", query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and excluded.id is null  and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null", resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name = "AddonPackage.getavilablechans", query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and excluded.id is null  and addon_channel_list !='' and a.id!=:id and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null", resultSetMapping = "Mapping.Getaddondetail")
//@NamedNativeQuery(name = "AddonPackage.getavilablechans", query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id left join(select id from addonpackage where find_in_set(id,:existingaddonlist)) notincluded on notincluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and excluded.id is null and notincluded.id is null and addon_channel_list !='' and a.id!=:id and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null", resultSetMapping = "Mapping.Getaddondetail")

//@NamedNativeQuery(name="addonpackage.getavilablechanbyChAddBroad",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name = "AddonPackage.getavilablechanbyChAddBroad", query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and excluded.id is null and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid", resultSetMapping = "Mapping.Getaddondetail")

@NamedNativeQuery(name = "AddonPackage.getaddonavilablechanbyChAddBroad", query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist)  and product_type=:producttype group by package_id) and excluded.id is null and a.id!=:id and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid", resultSetMapping = "Mapping.Getaddondetail")
//@NamedNativeQuery(name = "AddonPackage.getaddonavilablechanbyChAddBroad", query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id left join(select id from addonpackage where find_in_set(id,:existingaddonlist)) notincluded on notincluded.id=a.id   where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist)  and product_type=:producttype group by package_id) and excluded.id is null and notincluded.id is null and a.id!=:id and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid", resultSetMapping = "Mapping.Getaddondetail")

//@NamedNativeQuery(name="addonpackage.getaddedaddonlist",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id in(select cp.reference_id from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name) and addon_channel_list is not null",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name = "AddonPackage.getAddedaddonlist", query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id in(select cp.reference_id from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name) and addon_channel_list is not null", resultSetMapping = "Mapping.Getaddondetail")
@SqlResultSetMapping(name = "Mapping.Getaddondetail", classes = {
		@ConstructorResult(targetClass = AddonPackage.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "addon_package_name", type = String.class),
				@ColumnResult(name = "order_id", type = Integer.class),
				@ColumnResult(name = "addon_package_rate", type = Double.class),
				@ColumnResult(name = "is_active", type = Boolean.class),

		}) })
@NamedNativeQuery(name = "AddonPackage.getById", query = "select id,addon_package_name,addon_package_rate,order_id,is_active,broadcaster_id,addon_channel_list,addon_package_description from addonpackage where id=:id", resultSetMapping = "Mapping.getIddetails")
@SqlResultSetMapping(name = "Mapping.getIddetails", classes = {
		@ConstructorResult(targetClass = AddonPackage.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "addon_package_name", type = String.class),
				@ColumnResult(name = "addon_package_rate", type = Double.class),
				@ColumnResult(name = "order_id", type = Integer.class),
				@ColumnResult(name = "is_active", type = Boolean.class),
				@ColumnResult(name = "broadcaster_id", type = Integer.class),
				@ColumnResult(name = "addon_channel_list", type = String.class),
				@ColumnResult(name = "addon_package_description", type = String.class)

		}) })

@NamedNativeQuery(name = "AddonPackage.getAddonIdDetails", query = "select ap.id,ucase(ap.addon_package_name) as addon_package_name,ap.addon_package_rate,ap.order_id,ap.broadcaster_id,ap.is_active,ap.addon_channel_list,addon_package_description,ucase(bm.broadcaster_name) as broadcaster_name, case when ap.is_active=true then 'Active' else 'De-Active' end as status from addonpackage ap,broadcaster_master bm where ap.broadcaster_id=bm.id and ap.id=:id", resultSetMapping = "Mapping.getviewlist")
@SqlResultSetMapping(name = "Mapping.getviewlist", classes = {
		@ConstructorResult(targetClass = AddonPackage.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "addon_package_name", type = String.class),
				@ColumnResult(name = "addon_package_rate", type = Double.class),
				@ColumnResult(name = "order_id", type = Integer.class),
				@ColumnResult(name = "is_active", type = Boolean.class),
				@ColumnResult(name = "broadcaster_id", type = Integer.class),
				@ColumnResult(name = "addon_channel_list", type = String.class),
				@ColumnResult(name = "addon_package_description", type = String.class),
				@ColumnResult(name = "broadcaster_name", type = String.class),
				@ColumnResult(name = "status", type = String.class)

		}) })

@NamedNativeQuery(name = "AddonPackage.getAddonListByType", query = "SELECT ap.id as packageid, ap.addon_package_name as productname, ap.order_id as orderid FROM addonpackage AS ap JOIN package_master AS pm ON pm.reference_id = ap.order_id WHERE pm.is_delete = 0 GROUP BY ap.id, ap.addon_package_name, ap.order_id", resultSetMapping = "Mapping.GetAddonList")
@SqlResultSetMapping(name = "Mapping.GetAddonList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "orderid", type = Integer.class)

		}) })

@NamedNativeQuery(name = "AddonPackage.getOperatorListByProductid", query = " select case when (operator_list IS NULL OR operator_list = '' OR operator_list = 'null') THEN 0 ELSE operator_list END AS operatorlist from addonpackage where id=:productid", resultSetMapping = "Mapping.GetAddonOperatorList")
@SqlResultSetMapping(name = "Mapping.GetAddonOperatorList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "operatorlist", type = String.class),

		}) })

@NamedNativeQuery(name = "AddonPackage.GetAllCasPackagesByBroadcasterid", query = "SELECT ap.id AS id, UCASE(ap.addon_package_name) AS addon_package_name, ap.order_id, pm.cas_type AS castype,pm.id AS pid, UCASE(ca.cas_name) AS casname FROM addonpackage ap JOIN package_master pm ON pm.reference_id = ap.order_id JOIN cas_master ca ON ca.id = pm.cas_type WHERE pm.type = 2 AND pm.is_active = true AND ap.id IN (SELECT ap.id FROM addonpackage ap JOIN package_master pm ON pm.reference_id = ap.order_id JOIN cas_master ca ON ca.id = pm.cas_type WHERE ap.broadcaster_id =:broadcasterId AND pm.type = 2 AND pm.is_active = true UNION ALL SELECT package_id FROM combo_packages WHERE package_id IN (SELECT ap.id FROM addonpackage ap JOIN package_master pm ON pm.reference_id = ap.order_id JOIN cas_master ca ON ca.id = pm.cas_type WHERE ap.broadcaster_id =:broadcasterId AND pm.type = 2 AND pm.is_active = true) AND product_type = 1 AND package_type = 2 GROUP BY package_id) AND ca.isactive = 1 ORDER BY ap.addon_package_name", resultSetMapping = "Mapping.getaddonpacklist")
@SqlResultSetMapping(name = "Mapping.getaddonpacklist", classes = {
		@ConstructorResult(targetClass = AddonPackage.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "addon_package_name", type = String.class),
				@ColumnResult(name = "order_id", type = Integer.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "pid", type = Integer.class), @ColumnResult(name = "casname", type = String.class),

		}) })

@NamedNativeQuery(name = "AddonPackage.getAddonPackDetails", query = "select ap.id,ap.addon_package_name as addonpackagename,ap.addon_package_rate as rate,round((ap.addon_package_rate*18/100), 2) as tax,bm.broadcaster_name as broadcastername,ap.addon_channel_list as addonchannellist,round(ap.addon_package_rate+(ap.addon_package_rate*18/100), 2) as customeramount,ap.order_id as casproductid from addonpackage ap join broadcaster_master bm on bm.id=ap.broadcaster_id where ap.is_active=1 and find_in_set(ap.id,:addonlist)  order by addon_package_rate", resultSetMapping = "Mapping.GetAddonPackDetails")
@SqlResultSetMapping(name = "Mapping.GetAddonPackDetails", classes = {
		@ConstructorResult(targetClass = AddonPackDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "addonpackagename", type = String.class),
				@ColumnResult(name = "rate", type = Double.class), @ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "broadcastername", type = String.class),
				@ColumnResult(name = "addonchannellist", type = String.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "casproductid", type = Integer.class)

		}) })

//@NamedNativeQuery(name = "AddonPackage.getAddonListByCastype", query = "select pm.cas_product_id as casproductid,ap.addon_package_name as addonpackagename,ifnull(ap.addon_channel_list,'0') as addonchannellist,pm.is_active as isactive from addonpackage ap join package_master as pm on pm.reference_id=ap.order_id where pm.type=2 and pm.cas_type=:castype", resultSetMapping = "Mapping.GetAddonlistByCastype")
@NamedNativeQuery(name = "AddonPackage.getAddonListByCastype", query = "select pm.cas_product_id as casproductid,ap.addon_package_name as addonpackagename,ifnull(ap.addon_channel_list,'0') as addonchannellist,pm.is_active as isactive,coalesce(bm.broadcaster_name,'-') as broadcastername from addonpackage ap join package_master as pm on pm.reference_id=ap.order_id join broadcaster_master bm on bm.id=ap.broadcaster_id where pm.type=2 and pm.cas_type=:castype", resultSetMapping = "Mapping.GetAddonlistByCastype")
@SqlResultSetMapping(name = "Mapping.GetAddonlistByCastype", classes = {
		@ConstructorResult(targetClass = AddonPackDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "addonpackagename", type = String.class),
				@ColumnResult(name = "addonchannellist", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name="broadcastername",type = String.class)


		}) })

//@NamedNativeQuery(name = "AddonPackage.getallactivelist", query = "select a.id,a.created_date,if(created_by is null,0,created_by)as created_by,a.updated_date,is_active,addon_package_name,addon_package_rate,addon_channel_list,addon_package_description,order_id,broadcaster_id,operator_list,bm.broadcaster_name,0.00 as customeramount,false as ispercentage  from addonpackage a join broadcaster_master bm on bm.id=a.broadcaster_id where is_active=true  order by addon_package_name", resultSetMapping = "Mapping.MappingAddonDetails")
@NamedNativeQuery(name = "AddonPackage.getallactivelist", query = "select a.id,a.created_date,if(a.created_by is null,0,a.created_by)as created_by,a.updated_date,is_active,addon_package_name,addon_package_rate,addon_channel_list,addon_package_description,order_id,broadcaster_id,operator_list,bm.broadcaster_name,coalesce(lcm.commission_value,0.00) as customeramount,coalesce(lcm.is_percentage,false) as ispercentage  from addonpackage a left join broadcaster_master bm on bm.id=a.broadcaster_id left join lco_commission_master lcm on lcm.product_id=a.order_id where is_active=true and lcm.product_type=2 and lcm.lco_group_id=1 and lcm.isDistributor=false  order by a.addon_package_name", resultSetMapping = "Mapping.MappingAddonDetails")
@NamedNativeQuery(name = "AddonPackage.getallAddonlistForOperator", query = "select a.id,a.created_date,if(a.created_by is null,0,a.created_by) as created_by,a.updated_date,is_active,addon_package_name,addon_package_rate,addon_channel_list,addon_package_description,order_id,broadcaster_id,operator_list,bm.broadcaster_name,coalesce(lcm.commission_value,0.00) as customeramount,coalesce(lcm.is_percentage,false) as ispercentage  from addonpackage a left join broadcaster_master bm on bm.id=a.broadcaster_id left join lco_commission_master lcm on lcm.product_id=a.order_id where is_active=true and lcm.product_type=2 and lcm.lco_group_id=1 and lcm.isDistributor=false and find_in_set(a.id,:productlist) order by a.addon_package_name", resultSetMapping = "Mapping.MappingAddonDetails")
@SqlResultSetMapping(name = "Mapping.MappingAddonDetails", classes = {
		@ConstructorResult(targetClass = AddonPackage.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "created_date", type = String.class),
				@ColumnResult(name = "created_by", type = Integer.class),
				@ColumnResult(name = "updated_date", type = String.class),
				@ColumnResult(name = "is_active", type = Boolean.class),
				@ColumnResult(name = "addon_package_name", type = String.class),
				@ColumnResult(name = "addon_package_rate", type = Double.class),
				@ColumnResult(name = "addon_channel_list", type = String.class),
				@ColumnResult(name = "addon_package_description", type = String.class),
				@ColumnResult(name = "order_id", type = Integer.class),
				@ColumnResult(name = "broadcaster_id", type = Integer.class),
				@ColumnResult(name = "operator_list", type = String.class),
				@ColumnResult(name = "broadcaster_name", type = String.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class)

		}) })

//@NamedNativeQuery(name = "AddonPackage.getAddonDetails", query = "select ap.id,ap.addon_package_name as addonpackagename,ap.addon_package_rate as rate,round((ap.addon_package_rate*18/100), 2) as tax,bm.broadcaster_name as broadcastername,ap.addon_channel_list as addonchannellist,round(ap.addon_package_rate+(ap.addon_package_rate*18/100), 2) as customeramount,round(ap.addon_package_rate-(ap.addon_package_rate*20/100)+(ap.addon_package_rate*18/100), 2) as lcoamount from addonpackage ap join broadcaster_master bm on bm.id=ap.broadcaster_id where ap.is_active=1 and find_in_set(ap.id,:id)  order by addon_package_rate", resultSetMapping = "Mapping.GetAddonPackDetails")
//@NamedNativeQuery(name = "AddonPackage.getAllAddonDetails", query = "select ap.id,ap.addon_package_name as addonpackagename,ap.addon_package_rate as rate,round((ap.addon_package_rate*18/100), 2) as tax,bm.broadcaster_name as broadcastername,ap.addon_channel_list as addonchannellist,round(ap.addon_package_rate+(ap.addon_package_rate*18/100), 2) as customeramount,round(ap.addon_package_rate-(ap.addon_package_rate*20/100)+(ap.addon_package_rate*18/100), 2) as lcoamount from addonpackage ap join broadcaster_master bm on bm.id=ap.broadcaster_id where ap.is_active=1 and find_in_set(ap.id,:id)  order by addon_package_rate", resultSetMapping = "Mapping.GetAddonPackDetails")
//@SqlResultSetMapping(name = "Mapping.GetAddonPackDetails", classes = {
//		@ConstructorResult(targetClass = AddonPackDTO.class, columns = {
//				@ColumnResult(name = "id", type = Integer.class),
//				@ColumnResult(name = "addonpackagename", type = String.class),
//				@ColumnResult(name = "rate", type = Double.class), @ColumnResult(name = "tax", type = Double.class),
//				@ColumnResult(name = "broadcastername", type = String.class),
//				@ColumnResult(name = "addonchannellist", type = String.class),
//				@ColumnResult(name = "customeramount", type = Double.class),
//				@ColumnResult(name = "lcoamount", type = Double.class)
//
//		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "addonpackage", uniqueConstraints = { @UniqueConstraint(columnNames = "addon_package_name") })
public class AddonPackage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String addon_package_name;
	private Double addon_package_rate;
	private String addon_package_description;
	private String addon_package_logo;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String created_date;
	private int order_id = 0;
	private int broadcaster_id = 0;
	private String updated_date;
	private int created_by = 0;
	private boolean is_active = true;
	@Lob
	@Column(name = "addon_channel_list")
	private String addon_channel_list;
	private int mso_id = 0;
	@Lob
	@Column(name = "operator_list")
	private String operator_list;
	@Transient
	private String role;
	@Transient
	private String username;
	@Transient
	private String broadcaster_name;
	@Transient
	private String status;
	@Transient
	private double customeramount;
	@Transient
	private boolean ispercentage;

	//
	@Transient
	private int pid;
	@Transient
	private String casname;
	@Transient
	private int castype;

	public AddonPackage(String addon_package_name, Double addon_package_rate, int order_id, boolean is_active) {
		super();
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
	}

	public AddonPackage(int id, String addon_package_name, int order_id, Double addon_package_rate, boolean is_active) {
		super();
		this.id = id;
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
	}

	public AddonPackage(String addon_package_name, Double addon_package_rate, String addon_package_description,
			String created_date, int order_id, int broadcaster_id, int created_by, boolean is_active,
			String operator_list) {
		super();
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.addon_package_description = addon_package_description;
		this.created_date = created_date;
		this.order_id = order_id;
		this.broadcaster_id = broadcaster_id;
		this.created_by = created_by;
		this.is_active = is_active;
		this.operator_list = operator_list;
	}

	public AddonPackage(int id, String addon_package_name, Double addon_package_rate, int order_id, boolean is_active,
			int broadcaster_id, String addon_channel_list, String addon_package_description) {
		super();
		this.id = id;
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
		this.broadcaster_id = broadcaster_id;
		this.addon_channel_list = addon_channel_list;
		this.addon_package_description = addon_package_description;
	}

	public AddonPackage(int id, String addon_package_name, Double addon_package_rate, int order_id, boolean is_active,
			int broadcaster_id, String addon_channel_list, String addon_package_description, String broadcaster_name,
			String status) {
		super();
		this.id = id;
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
		this.broadcaster_id = broadcaster_id;
		this.addon_channel_list = addon_channel_list;
		this.addon_package_description = addon_package_description;
		this.broadcaster_name = broadcaster_name;
		this.status = status;
	}

	public AddonPackage(int id, String addon_package_name, int order_id, int castype, int pid, String casname) {
		super();
		this.id = id;
		this.addon_package_name = addon_package_name;
		this.order_id = order_id;
		this.castype = castype;
		this.pid = pid;
		this.casname = casname;
	}

	public AddonPackage(int id, String created_date, int created_by, String updated_date, boolean is_active,
			String addon_package_name, Double addon_package_rate, String addon_channel_list,
			String addon_package_description, int order_id, int broadcaster_id, String operator_list,
			String broadcaster_name, double customeramount, boolean ispercentage) {
		super();
//		System.out.println("broadcastername:"+broadcaster_name);
		this.id = id;
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.addon_package_description = addon_package_description;
		this.created_date = created_date;
		this.order_id = order_id;
		this.broadcaster_id = broadcaster_id;
		this.updated_date = updated_date;
		this.created_by = created_by;
		this.is_active = is_active;
		this.addon_channel_list = addon_channel_list;
		this.operator_list = operator_list;
		this.broadcaster_name = broadcaster_name;
		this.customeramount = customeramount;
		this.ispercentage = ispercentage;
	}
}
