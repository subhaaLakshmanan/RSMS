package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "PackageMaster.getListByCastype", query = "select reference_id as channelid,cas_product_id as productid,product_name as channelname from package_master where find_in_set(cas_product_id,:allchanlist) and cas_type=:castype and type=:type", resultSetMapping = "Mapping.getavailablechanDetails")
@SqlResultSetMapping(name = "Mapping.getavailablechanDetails", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "channelname", type = String.class) }) })

@NamedNativeQuery(name = "PackageMaster.getCardActiveProductIdListOldRecord", query = "SELECT  sp.package_id as packageid,pm.reference_id as referenceid,sp.expiry_date as expirydate,sp.is_recuring as isrecurring,pm.product_name as productname,ROUND((pm.rate + pm.tax), 2) AS customeramount,pm.type,'BASE' AS ptype,pm.cas_product_id as casproductid,pm.rate,ROUND(pm.lco_commission, 2) AS lcocommission, ROUND(pm.tax, 2) AS tax,ROUND(((pm.rate + pm.tax) - pm.lco_commission), 2) AS lcoamount FROM smartcard_package AS sp JOIN package_master AS pm ON pm.id = sp.package_id WHERE sp.smartcard =:smartcard AND pm.type = 1 AND pm.cas_type = :castype AND sp.expiry_date > NOW() UNION SELECT am.package_id as packageid,pm.reference_id as referenceid,am.expiry_date as expirydate,am.is_recuring as isrecurring,pm.product_name as productname,ROUND((pm.rate + pm.tax), 2) AS customeramount,pm.type, 'ADDON' AS ptype,pm.cas_product_id as casproductid,pm.rate,ROUND(pm.lco_commission, 2) AS lcocommission,ROUND(pm.tax, 2) AS tax,ROUND(((pm.rate + pm.tax) - pm.lco_commission), 2) AS lcoamount FROM addonpackage_mst AS am JOIN package_master AS pm ON pm.id = am.package_id WHERE pm.type = 2 AND pm.cas_type = :castype AND am.expiry_date > NOW() and am.smartcard=:smartcard UNION  SELECT al.channel_id AS packageid, pm.reference_id as referenceid,al.expiry_date as expirydate,al.is_recuring as isrecurring,pm.product_name as productname,ROUND((pm.rate + pm.tax), 2) AS customeramount,pm.type,'ALACARTE' AS ptype,pm.cas_product_id as casproductid,pm.rate,ROUND(pm.lco_commission, 2) AS lcocommission, ROUND(pm.tax, 2) AS tax,ROUND(((pm.rate + pm.tax) - pm.lco_commission), 2) AS lcoamount FROM alacarte AS al join package_master AS pm ON pm.reference_id = al.channel_id WHERE  pm.type = 3 AND pm.cas_type = :castype AND al.expiry_date > NOW() and al.smartcard=:smartcard", resultSetMapping = "Mapping.PackageMasterDTO")
@SqlResultSetMapping(name = "Mapping.PackageMasterDTO", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "isrecurring", type = Boolean.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "type", type = Integer.class), @ColumnResult(name = "ptype", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "rate", type = Double.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "tax", type = Double.class), @ColumnResult(name = "lcoamount", type = Double.class)

		}) })

@NamedNativeQuery(name = "PackageMaster.getallChannellist", query = "SELECT COALESCE(CASE WHEN RIGHT(all_channel_lists, 1) = ',' THEN SUBSTRING(all_channel_lists, 1, LENGTH(all_channel_lists) - 1) ELSE all_channel_lists END,  '0') AS channellist FROM (SELECT GROUP_CONCAT(COALESCE(CASE WHEN RIGHT(channel_list, 1) = ',' THEN SUBSTRING(channel_list, 1, LENGTH(channel_list) - 1) ELSE channel_list END)  SEPARATOR ',') AS all_channel_lists FROM (SELECT COALESCE(CASE WHEN RIGHT(pk.channel_list, 1) = ',' THEN SUBSTRING(pk.channel_list, 1, LENGTH(pk.channel_list) - 1) ELSE  pk.channel_list END) AS channel_list FROM packages pk JOIN package_master pm ON pm.reference_id = pk.order_id JOIN smartcard_package sp ON sp.package_id = pm.id WHERE sp.smartcard = :smartcard AND pm.type = 1 UNION ALL SELECT COALESCE(CASE WHEN RIGHT(ak.addon_channel_list, 1) = ',' THEN SUBSTRING(ak.addon_channel_list, 1, LENGTH(ak.addon_channel_list) - 1) ELSE ak.addon_channel_list END) AS channel_list FROM  addonpackage ak JOIN package_master pm ON pm.reference_id = ak.order_id JOIN addonpackage_mst am ON am.package_id = ak.id WHERE am.smartcard = :smartcard AND am.expiry_date > NOW() AND am.is_active = TRUE AND pm.type = 2 UNION ALL    SELECT  COALESCE( CASE  WHEN RIGHT(GROUP_CONCAT(c.channel_id), 1) = ',' THEN  SUBSTRING(GROUP_CONCAT(c.channel_id), 1, LENGTH(GROUP_CONCAT(c.channel_id)) - 1) ELSE                    GROUP_CONCAT(c.channel_id) END) AS channel_list FROM  alacarte a  JOIN  channel c ON c.channel_id = a.channel_id  WHERE a.smartcard = :smartcard AND a.expiry_date > NOW()) AS combined_channel_lists) AS final_combined_list;", resultSetMapping = "Mapping.getallchannel")
@SqlResultSetMapping(name = "Mapping.getallchannel", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {

				@ColumnResult(name = "channellist", type = String.class) }) })

@NamedNativeQuery(name = "PackageMaster.getcasproductid", query = "select cas_product_id as casproductid from package_master where id=:packageid and cas_type=:castype", resultSetMapping = "Mapping.GetProductId")
@SqlResultSetMapping(name = "Mapping.GetProductId", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {

				@ColumnResult(name = "casproductid", type = Integer.class) }) })

@NamedNativeQuery(name = "PackageMaster.getBaseSubscriptionDetails", query = "SELECT sp.package_id AS packageid,COUNT(sp.smartcard) AS count,UPPER(pm.product_name) AS productname FROM smartcard_package sp JOIN package_master pm ON sp.package_id = pm.id JOIN packages p ON pm.reference_id = p.order_id  JOIN smartcard_allocation sal ON sal.smartcard = sp.smartcard JOIN cas_master cm ON cm.id = sal.castype WHERE cm.isactive = 1 AND sp.smartcard IN (SELECT smartcard FROM subscriber_accounts WHERE status = 1) AND pm.type = 1 AND sp.expiry_date >= NOW() GROUP BY sp.package_id, pm.product_name ORDER BY count DESC LIMIT 10", resultSetMapping = "Mapping.GetSubcriptionDetails")
@NamedNativeQuery(name = "PackageMaster.getAddonSubscriptionDetails", query = "select sp.package_id as packageid,count(sp.smartcard) as count,ucase(pm.product_name) as productname from addonpackage_mst sp join package_master pm on sp.package_id=pm.id join addonpackage ap on pm.reference_id=ap.order_id join smartcard_allocation sal on sal.smartcard=sp.smartcard join cas_master cm on cm.id=sal.castype where cm.isactive=1 and sp.smartcard in(select smartcard from subscriber_accounts where status=1) and sp.expiry_date >=now() and pm.type=2 group by ap.order_id order by count desc limit 10", resultSetMapping = "Mapping.GetSubcriptionDetails")
@NamedNativeQuery(name = "PackageMaster.getAlacarteSubscriptionDetails", query = "select cl.channel_id as packageid,ucase(cl.channel_name) as productname,count(al.smartcard) as count from alacarte al join channel cl on cl.channel_id=al.channel_id join smartcard_allocation sal on sal.smartcard=al.smartcard join cas_master cm on cm.id=sal.castype where cm.isactive=1 and al.smartcard in(select smartcard from subscriber_accounts where status=1) and al.expiry_date>=now() group by al.channel_id order by count desc limit 10", resultSetMapping = "Mapping.GetSubcriptionDetails")
@SqlResultSetMapping(name = "Mapping.GetSubcriptionDetails", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "count", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class) }) })

@NamedNativeQuery(name = "PackageMaster.getBaseProductReferenceDetails", query = "SELECT p.package_id as id,p.package_name as productname,p.package_rate as packagerate,p.order_id as orderid,CASE WHEN COALESCE(pm.cas_product_id, 0) = 0 THEN p.order_id ELSE COALESCE(pm.cas_product_id, 0) END AS casproductid FROM packages p LEFT JOIN package_master pm ON p.order_id = pm.reference_id AND pm.type =1 AND pm.cas_type = :castype WHERE p.isactive = true", resultSetMapping = "Mapping.GetproductReferenceDetails")
@NamedNativeQuery(name = "PackageMaster.getAddonProductReferenceDetails", query = "select ap.id,ap.addon_package_name as productname,ap.addon_package_rate as packagerate,ap.order_id as orderid,case when coalesce(pm.cas_product_id,0)=0 then ap.order_id else coalesce(pm.cas_product_id,0) end as casproductid from addonpackage ap left join package_master pm on ap.order_id=pm.reference_id and pm.type=2 and pm.cas_type=:castype where ap.is_active=true", resultSetMapping = "Mapping.GetproductReferenceDetails")
@NamedNativeQuery(name = "PackageMaster.getAlacarteProductReferenceDetails", query = "select ch.channel_id as id,ch.channel_name as productname,ch.inr_amt as packagerate,ch.channel_id as orderid,case when coalesce(pm.cas_product_id,0)=0 then ch.product_id else coalesce(pm.cas_product_id,0) end as casproductid from channel ch left join package_master pm on pm.reference_id=ch.channel_id and pm.type=3 and pm.cas_type=:castype where ch.isactive=true", resultSetMapping = "Mapping.GetproductReferenceDetails")
@SqlResultSetMapping(name = "Mapping.GetproductReferenceDetails", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name="id",type=Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "packagerate", type = Double.class),
				@ColumnResult(name = "orderid", type = Integer.class),
				@ColumnResult(name = "casproductid", type = Integer.class) 
				}) 
		})

@NamedNativeQuery(name = "PackageMaster.getallPackageListByType", query = "select pm.product_name as productname,pm.id as packageid,cm.cas_name as casname from package_master as pm join cas_master cm on cm.id=pm.cas_type where cm.isactive=1 and pm.type=:type and pm.is_delete=false and pm.is_active=1 order by pm.product_name", resultSetMapping = "Mapping.GetPackageList")
@SqlResultSetMapping(name = "Mapping.GetPackageList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {

				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name="packageid",type = Integer.class),
				@ColumnResult(name="casname",type = String.class)
				}) 
		})

@NamedNativeQuery(name = "PackageInfo.getPerDayAmountUnderLcoGroup",query = "select pm.id,pm.type,pm.product_name as productname,pm.cas_product_id as casproductid,(pm.rate/30) as rate,(pm.tax/30) as tax,pm.customer_amount as customeramount,lcm.commission_value as lcocommission,lcm.is_percentage as ispercentage,pm.reference_id as referenceid from  package_master pm, lco_commission_master lcm where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=:packid",resultSetMapping = "Mapping.PackageMasterDTORenamed")
@SqlResultSetMapping(
	    name = "Mapping.PackageMasterDTORenamed",classes= {
	    @ConstructorResult(
	        targetClass = PackageMasterDTO.class,
	        columns = {
	            @ColumnResult(name = "id", type =Integer.class),
	            @ColumnResult(name = "productname",type =String.class),
	            @ColumnResult(name = "casproductid",type =String.class),
	            @ColumnResult(name = "type",type =Integer.class), 
	            @ColumnResult(name = "rate",type =double.class), 
	            @ColumnResult(name = "tax",type =double.class), 
	            @ColumnResult(name = "customeramount",type =double.class), 
	            @ColumnResult(name = "commissionvalue",type =double.class),
	            @ColumnResult(name = "ispercentage",type =boolean.class),
	            @ColumnResult(name = "referenceid",type =Integer.class),
	        }
	    )
	    }
	)

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "package_master")
public class PackageMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "product_name")
	private String productname;
	@Column(name = "reference_id")
	private int referenceid;
	@Column(name = "rate")
	private double rate;
	@Column(name = "is_delete")
	private boolean isdelete;
	@Column(name = "is_active")
	private boolean isactive;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "cas_type")
	private int castype;
	@Column(name = "type")
	private int type;
	@Column(name = "isdefault_package")
	private boolean isdefault_package;
	@Column(name = "cas_product_id")
	private int casproductid;
	@Column(name = "tax")
	private double tax;
	@Column(name = "lco_commission")
	private double lcocommission;
	@Column(name = "extra1")
	private String extra1;
	@Column(name = "extra2")
	private String extra2;
	@Column(name = "extra3")
	private String extra3;
	@Column(name = "default_expiry_date")
	private String defaultexpirydate;
	@Column(name = "lco_discount")
	private double lcodiscount;
	@Column(name = "mso_amount")
	private double msoamount;
	@Column(name = "customer_amount")
	private double customeramount;
	@Column(name = "lco_gst")
	private double lcogst;
	@Column(name = "mso_gst")
	private double msogst;
	@Column(name = "submso_commission")
	private double submsocommission;
	@Column(name = "is_fta")
	private boolean isfta;
	@Column(name = "fcas_mso_amount")
	private double fcasmsoamount;
	@Transient
	private String channellist;

	public PackageMaster(String productname, int referenceid, double rate, boolean isactive, String createddate,
			int castype, int type, int casproductid, double tax, double lcocommission, double customeramount,
			double mso_amount) {
		super();
		this.productname = productname;
		this.referenceid = referenceid;
		this.rate = rate;
		this.isactive = isactive;
		this.createddate = createddate;
		this.castype = castype;
		this.type = type;
		this.casproductid = casproductid;
		this.tax = tax;
		this.lcocommission = lcocommission;
		this.msoamount = msoamount;
		this.customeramount = customeramount;
	}

	public PackageMaster(boolean isdelete, String updateddate, int id) {
		super();
		this.id = id;
		this.isdelete = isdelete;
		this.updateddate = updateddate;
	}

	public PackageMaster(String channellist) {
		super();
		this.channellist = channellist;
	}

}
