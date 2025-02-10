package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.AsonDateProductwiseSubscriptionDTO;
import com.ridsys.rsms.DTO.DashboardChannelDTO;
import com.ridsys.rsms.DTO.DashboardPackageDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.WeeklySubscriptionDTO;

import java.math.BigDecimal;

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

@NamedNativeQuery(name = "PackageMaster.getListByCastype", query = "select id,reference_id as channelid,cas_product_id as productid,product_name as channelname from package_master where find_in_set(cas_product_id,:allchanlist) and cas_type=:castype and type=:type", resultSetMapping = "Mapping.getavailablechanDetails")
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
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "type", type = Integer.class), @ColumnResult(name = "ptype", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "rate", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "tax", type = Double.class), @ColumnResult(name = "lcoamount", type = Double.class)

		}) })

//@NamedNativeQuery(name = "PackageMaster.getallChannellist", query = "SELECT COALESCE(CASE WHEN RIGHT(all_channel_lists, 1) = ',' THEN SUBSTRING(all_channel_lists, 1, LENGTH(all_channel_lists) - 1) ELSE all_channel_lists END,  '0') AS channellist FROM (SELECT GROUP_CONCAT(COALESCE(CASE WHEN RIGHT(channel_list, 1) = ',' THEN SUBSTRING(channel_list, 1, LENGTH(channel_list) - 1) ELSE channel_list END)  SEPARATOR ',') AS all_channel_lists FROM (SELECT COALESCE(CASE WHEN RIGHT(pk.channel_list, 1) = ',' THEN SUBSTRING(pk.channel_list, 1, LENGTH(pk.channel_list) - 1) ELSE  pk.channel_list END) AS channel_list FROM packages pk JOIN package_master pm ON pm.reference_id = pk.order_id JOIN smartcard_package sp ON sp.package_id = pm.id WHERE sp.smartcard = :smartcard AND pm.type = 1 UNION ALL SELECT COALESCE(CASE WHEN RIGHT(ak.addon_channel_list, 1) = ',' THEN SUBSTRING(ak.addon_channel_list, 1, LENGTH(ak.addon_channel_list) - 1) ELSE ak.addon_channel_list END) AS channel_list FROM  addonpackage ak JOIN package_master pm ON pm.reference_id = ak.order_id JOIN addonpackage_mst am ON am.package_id = ak.id WHERE am.smartcard = :smartcard AND am.expiry_date > NOW() AND am.is_active = TRUE AND pm.type = 2 UNION ALL    SELECT  COALESCE( CASE  WHEN RIGHT(GROUP_CONCAT(c.channel_id), 1) = ',' THEN  SUBSTRING(GROUP_CONCAT(c.channel_id), 1, LENGTH(GROUP_CONCAT(c.channel_id)) - 1) ELSE                    GROUP_CONCAT(c.channel_id) END) AS channel_list FROM  alacarte a  JOIN  channel c ON c.channel_id = a.channel_id  WHERE a.smartcard = :smartcard AND a.expiry_date > NOW()) AS combined_channel_lists) AS final_combined_list", resultSetMapping = "Mapping.getallchannel")
//@SqlResultSetMapping(name = "Mapping.getallchannel", classes = {
//		@ConstructorResult(targetClass = PackageInformation.class, columns = {
//
//				@ColumnResult(name = "channellist", type = String.class) }) })

//@NamedNativeQuery(name = "PackageMaster.getcasproductid", query = "select cas_product_id as casproductid from package_master where find_in_set(id,:packageid) and cas_type=:castype and is_delete=0", resultSetMapping = "Mapping.GetProductId")
//@SqlResultSetMapping(name = "Mapping.GetProductId", classes = {
//		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
//
//				@ColumnResult(name = "casproductid", type = Integer.class) }) })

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
@NamedNativeQuery(name = "PackageMaster.getAddonlistByCastype", query = "SELECT pm.id, pm.product_name as productname,rate as packagerate, pm.reference_id  as orderid,cas_product_id as casproductid FROM package_master pm JOIN  addonpackage a ON a.order_id = pm.reference_id WHERE pm.is_active = TRUE AND pm.cas_type =:castype AND pm.type = 2 order by pm.product_name", resultSetMapping = "Mapping.GetproductReferenceDetails")
@NamedNativeQuery(name = "PackageMaster.getAlacartelistByCastype", query = "SELECT pm.id, pm.product_name as productname,rate as packagerate, pm.reference_id  as orderid,cas_product_id as casproductid FROM package_master pm JOIN  channel ch ON ch.channel_id = pm.reference_id WHERE pm.is_active = TRUE and pm.is_delete=0 AND pm.cas_type =:castype AND pm.type = 3 order by pm.product_name", resultSetMapping = "Mapping.GetproductReferenceDetails")
@NamedNativeQuery(name = "PackageMaster.getBaselistByCastype", query = "SELECT pm.id, pm.product_name as productname,rate as packagerate, pm.reference_id  as orderid,cas_product_id as casproductid FROM package_master pm JOIN  channel ch ON ch.channel_id = pm.reference_id WHERE pm.is_active = TRUE and pm.is_delete=0 AND pm.cas_type =:castype AND pm.type = 1 order by pm.product_name", resultSetMapping = "Mapping.GetproductReferenceDetails")
@SqlResultSetMapping(name = "Mapping.GetproductReferenceDetails", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "packagerate", type = double.class),
				@ColumnResult(name = "orderid", type = Integer.class),
				@ColumnResult(name = "casproductid", type = Integer.class) }) })

@NamedNativeQuery(name = "PackageMaster.getallPackageListByType", query = "select pm.product_name as productname,pm.id as packageid,cm.cas_name as casname,pm.cas_product_id as casproductid from package_master as pm join cas_master cm on cm.id=pm.cas_type where cm.isactive=1 and pm.type=:type and pm.is_delete=false and pm.is_active=1 order by pm.product_name", resultSetMapping = "Mapping.GetPackageList")
@NamedNativeQuery(name = "PackageMaster.getBaseListAdminByTypeCastype", query = "select pm.product_name as productname,pm.id as packageid,cm.cas_name as casname,pm.cas_product_id as casproductid from package_master pm join cas_master cm on cm.id=pm.cas_type where pm.is_active=1 and pm.is_delete=false and pm.type=:type and pm.cas_type=:castype order by pm.product_name", resultSetMapping = "Mapping.GetPackageList")
@NamedNativeQuery(name = "PackageMaster.getBaseListAdminByTypeCastypeExceptPackid", query = "select pm.product_name as productname,pm.id as packageid,cm.cas_name as casname,pm.cas_product_id as casproductid from package_master pm join cas_master cm on cm.id=pm.cas_type where pm.is_active=1 and pm.is_delete=false and pm.type=:type and pm.cas_type=:castype and pm.id not in(select id from package_master where id=:packageid) order by pm.product_name", resultSetMapping = "Mapping.GetPackageList")
@SqlResultSetMapping(name = "Mapping.GetPackageList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {

				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class)

		}) })

//@NamedNativeQuery(name = "PackageMaster.getPerDayAmountUnderLcoGroup", query = "select pm.id as packageid,pm.type,pm.product_name as productname,pm.cas_product_id as casproductid,round((pm.rate/30),2) as rate,round((pm.tax/30),2) as tax,pm.customer_amount as customeramount,lcm.commission_value as lcocommission,lcm.is_percentage as ispercentage,pm.reference_id as referenceid from  package_master pm, lco_commission_master lcm where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.isDistributor=0 and lcm.lco_group_id=:lcogroupid and pm.id=:packid", resultSetMapping = "Mapping.PackageMasterDTORenamed")
//@SqlResultSetMapping(name = "Mapping.PackageMasterDTORenamed", classes = {
//		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
//				@ColumnResult(name = "packageid", type = Integer.class),
//				@ColumnResult(name = "productname", type = String.class),
//				@ColumnResult(name = "casproductid", type = String.class),
//				@ColumnResult(name = "type", type = Integer.class),
//				@ColumnResult(name = "rate", type = BigDecimal.class), @ColumnResult(name = "tax", type = double.class),
//				@ColumnResult(name = "customeramount", type = BigDecimal.class),
//				@ColumnResult(name = "commissionvalue", type = double.class),
//				@ColumnResult(name = "ispercentage", type = boolean.class),
//				@ColumnResult(name = "referenceid", type = Integer.class), }) })

@NamedNativeQuery(name = "PackageMaster.findByProductSubscriptionDetails", query = "SELECT pm.id,pm.reference_id as referenceid,pm.product_name as productname,pm.cas_product_id as casproductid,pm.type,CASE WHEN pm.type = 1 THEN 'BASE' WHEN pm.type = 2 THEN 'ADDON'  ELSE 'ALACARTE' END AS ptype,:days as days FROM  package_master pm WHERE pm.is_active = TRUE AND pm.is_delete = FALSE AND find_in_set(pm.id, :productlist)", resultSetMapping = "Mapping.GetSubscriptionDetails")
@SqlResultSetMapping(name = "Mapping.GetSubscriptionDetails", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "type", type = Integer.class), @ColumnResult(name = "ptype", type = String.class),
				@ColumnResult(name = "days", type = Integer.class)

		}) })

@NamedNativeQuery(name = "PackageMaster.getAllBaseByCastypeTypeAndProductList", query = "SELECT pm.product_name as productname,pm.id AS id,pm.mso_amount AS msoamount,ROUND(pm.tax) AS tax,ROUND(pm.rate) AS rate,ROUND(pm.lco_commission) AS lcocommission,pm.cas_product_id as casproductid, pm.reference_id as referenceid,p.disply_order as displayorder,ROUND((pm.rate + pm.tax), 2) AS customeramount,ROUND(((pm.rate + pm.tax) - pm.lco_commission), 2) AS lcoamount,pm.type, case when (pm.type=1) then 'BASE' else  (case when (pm.type=2) then 'ADDON' else 'ALACARTE ' end )  end as ptype FROM package_master AS pm JOIN packages AS p ON p.order_id = pm.reference_id WHERE  pm.cas_type = :castype AND pm.type = :type AND pm.is_delete = FALSE AND pm.is_active = 1 AND find_in_set(p.package_id,:productlist) ORDER BY pm.product_name", resultSetMapping = "Mapping.GetallBaseproductlist")
@NamedNativeQuery(name = "PackageMaster.getAllBaseByCastypeTypeAndProductListPackid", query = "SELECT pm.product_name as productname,pm.id AS id,pm.mso_amount AS msoamount,ROUND(pm.tax) AS tax,ROUND(pm.rate) AS rate,ROUND(pm.lco_commission) AS lcocommission,pm.cas_product_id as casproductid, pm.reference_id as referenceid,p.disply_order as displayorder,ROUND((pm.rate + pm.tax), 2) AS customeramount,ROUND(((pm.rate + pm.tax) - pm.lco_commission), 2) AS lcoamount,pm.type, case when (pm.type=1) then 'BASE' else  (case when (pm.type=2) then 'ADDON' else 'ALACARTE ' end )  end as ptype FROM package_master AS pm JOIN packages AS p ON p.order_id = pm.reference_id WHERE  pm.cas_type = :castype AND pm.type = :type AND pm.is_delete = FALSE AND pm.is_active = 1 AND find_in_set(p.package_id,:productlist) and pm.id not in(select id from package_master where id=:packageid) ORDER BY pm.product_name", resultSetMapping = "Mapping.GetallBaseproductlist")
@SqlResultSetMapping(name = "Mapping.GetallBaseproductlist", classes = {
		@ConstructorResult(targetClass = PackageMaster.class, columns = {
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "tax", type = Double.class), @ColumnResult(name = "rate", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "displayorder", type = Integer.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcoamount", type = Double.class),
				@ColumnResult(name = "type", type = Integer.class), @ColumnResult(name = "ptype", type = String.class)

		}) })

//@NamedNativeQuery(name = "PackageMaster.getPerDayAmountUnderLcoGroup", query = "select pm.id as packageid,pm.product_name as productname,pm.cas_product_id as casproductid,0 as msoamount,pm.type as producttype,round((pm.rate/30),2) as rate,round((pm.tax/30),2) as tax,pm.customer_amount as customeramount,lcm.commission_value as lcocommission,lcm.is_percentage as ispercentage,pm.reference_id as referenceid from  package_master pm, lco_commission_master lcm where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=:packid", resultSetMapping = "Mapping.getPerDayAmountdetails")
@NamedNativeQuery(name = "PackageMaster.getPerDayAmountUnderLcoGroup", query = "select pm.id as packageid,pm.product_name as productname,pm.cas_product_id as casproductid,if(lcm.is_percentage,((pm.customer_amount - (pm.customer_amount/100 * lcm.commission_value))/30),(pm.customer_amount-lcm.commission_value)/30) as msoamount,pm.type as producttype,round((pm.rate/30),2) as rate,round((pm.tax/30),2) as tax,(pm.customer_amount/30) as customeramount,(lcm.commission_value/30) as lcocommission,lcm.is_percentage as ispercentage,pm.reference_id as referenceid,:days as days from  package_master pm, lco_commission_master lcm where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=:packid and lcm.isDistributor=false", resultSetMapping = "Mapping.getPerDayAmountdetails")
@NamedNativeQuery(name = "PackageMaster.getPerDayAmountUnderDistributorGroup", query = "SELECT pm.id as packageid,pm.product_name as productname,pm.cas_product_id as casproductid, if(lcm.is_percentage,((pm.mso_amount+((pm.mso_amount/100) * lcm.commission_value))/30),(pm.mso_amount+lcm.commission_value)/30) as msoamount,pm.type as producttype, round((pm.rate / 30),2) AS rate,round((pm.tax / 30),2) AS tax, (pm.customer_amount/30) as customeramount,(lcm.commission_value/30) as lcocommission,lcm.is_percentage as ispercentage,pm.reference_id as referenceid,0 as days FROM package_master pm INNER JOIN lco_commission_master lcm ON pm.type = lcm.product_type AND pm.reference_id = lcm.product_id WHERE lcm.isDistributor = 1 AND lcm.lco_group_id = :lcogroupid AND pm.id = :packageid", resultSetMapping = "Mapping.getPerDayAmountdetails")
@NamedNativeQuery(name = "PackageMaster.getPerDayAmount", query = "select id as packageid,product_name as productname,cas_product_id as casproductid,round((mso_amount/30),2) as msoamount,type as producttype,round((rate/30),2) as rate,round((tax/30),2) as tax,round((customer_amount/30),2) as customeramount,round((lco_commission/30),2) as lcocommission,0 as ispercentage,reference_id as referenceid,0 as days from package_master  where id=:packid", resultSetMapping = "Mapping.getPerDayAmountdetails")
@SqlResultSetMapping(name = "Mapping.getPerDayAmountdetails", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "rate", type = BigDecimal.class), @ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name="days",type = Integer.class)
		}) })

@NamedNativeQuery(name = "PackageMaster.getAllProductDetails", query = "select pm.cas_product_id as casproductid,pm.id as packageid, sp.smartcard as smartcard,sp.expiry_date as expirydate from smartcard_package  as sp join package_master pm on pm.id=sp.package_id where sp.smartcard=:smartcard and pm.type=1 and sp.expiry_date>now() and pm.cas_type=:castype  union all select  pm.cas_product_id as casproductid,pm.id as packageid,am.smartcard as smartcard,am.expiry_date as expirydate from addonpackage_mst  as am join package_master pm on pm.id=am.package_id where am.smartcard=:smartcard and am.expiry_date>now() and pm.type=2 and pm.cas_type=:castype union all select  pm.cas_product_id as casproductid,pm.id as packageid,al.smartcard as smartcard,al.expiry_date as expirydate from alacarte as al join package_master pm on pm.reference_id=al.channel_id where al.smartcard=:smartcard and al.expiry_date>now() and pm.type=3 and pm.cas_type=:castype", resultSetMapping = "Mapping.GetAllProductDetails")
@SqlResultSetMapping(name = "Mapping.GetAllProductDetails", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "expirydate", type = Double.class),

		}) })

@NamedNativeQuery(name = "PackageMaster.getPackageInfo", query = "select product_name as productname,id as packageid,round(mso_amount,2) as msoamount,round(tax,2) as tax,round(rate,2) as rate,round(lco_commission,2) as lcocommission,cas_product_id as casproductid,reference_id as referenceid,round(customer_amount,2) as customeramount,type as producttype, case when (type=1) then 'BASE' else  (case when (type=2) then 'ADDON' else 'ALACARTE ' end )  end as producttypename from package_master where find_in_set(id,:productlist) and cas_type=:castype and id!=0 order by type", resultSetMapping = "Mapping.GetPackageInfo")
@NamedNativeQuery(name = "PackageMaster.getPackInfoRefund", query = "SELECT pm.product_name as productname,pm.id as packageid,coalesce(((rl.lco_amount /days) * 30),0.00) AS msoamount, coalesce(((rl.tax /days) * 30),0.00) AS tax,coalesce(((rl.mrp /days) * 30),0.00) AS rate,  coalesce(((rl.lco_commission /days) * 30),0.00) AS lcocommission,pm.cas_product_id as casproductid,pm.reference_id as referenceid,coalesce(((rl.customer_amount /days) * 30),0.00) AS customeramount,(rl.transaction_group_type - 1) AS producttype,CASE WHEN pm.type = 1 THEN 'BASE' WHEN pm.type =2 THEN 'ADDON' ELSE 'ALACARTE' END AS producttypename FROM package_master pm JOIN recharge_log rl ON pm.id = rl.package_id WHERE find_in_set(rl.id, :productlist)", resultSetMapping = "Mapping.GetPackageInfo")
@NamedNativeQuery(name = "PackageMaster.getPerDayAmountComm", query = "select product_name as productname, id as packageid,(mso_amount/30) as msoamount,(tax/30) as tax,(rate/30) as rate,(lco_commission/30) as lcocommission,cas_product_id as casproductid,reference_id as referenceid,(customer_amount/30) as customeramount,type as producttype,CASE WHEN type = 1 THEN 'BASE' WHEN type =2 THEN 'ADDON' ELSE 'ALACARTE' END AS producttypename from package_master  where id=:packageid", resultSetMapping = "Mapping.GetPackageInfo")
@SqlResultSetMapping(name = "Mapping.GetPackageInfo", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "tax", type = Double.class), @ColumnResult(name = "rate", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "producttypename", type = String.class)

		}) })

@NamedNativeQuery(name = "PackageMaster.getBaseAddonAlacart", query = "SELECT  IFNULL(GROUP_CONCAT(CASE WHEN type = 1 THEN id END ORDER BY id ASC SEPARATOR ','), '0') AS base,IFNULL(GROUP_CONCAT(CASE WHEN type = 2 THEN id END ORDER BY id ASC SEPARATOR ','), '0') AS addon,IFNULL(GROUP_CONCAT(CASE WHEN type = 3 THEN id END ORDER BY id ASC SEPARATOR ','), '0') AS alacarte FROM package_master WHERE find_in_set(id,:channellist)", resultSetMapping = "Mapping.GetBaseAddonAlacarteDetails")
@SqlResultSetMapping(name = "Mapping.GetBaseAddonAlacarteDetails", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "base", type = String.class), @ColumnResult(name = "addon", type = String.class),
				@ColumnResult(name = "alacarte", type = String.class) }) })

@NamedNativeQuery(name = "PackageMaster.getPerDayAmountRefund", query = "SELECT pm.id as packageid, (rl.transaction_group_type - 1) as producttype, pm.product_name as productname,(rl.lco_amount /days) as msoamount, (rl.lco_commission /days) as lcocommissions, (rl.mrp / days) as rate, (rl.customer_amount /days) as customeramount, (rl.tax /days) as tax, pm.reference_id as referenceid,COALESCE(rl.extra3, 0) as useragent, COALESCE(NULLIF(rl.extra1, ''), NULLIF(rl.extra1, 'NULL'), 0) AS retailerid,case when (pm.type=1) then 'BASE' else  (case when (pm.type=2) then 'ADDON' else 'ALACARTE ' end )  end as producttypename FROM package_master pm JOIN recharge_log rl ON pm.id = rl.package_id WHERE  find_in_set(rl.id,:idList)", resultSetMapping = "Mapping.getRefundAmount")
@SqlResultSetMapping(name = "Mapping.getRefundAmount", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "rate", type = BigDecimal.class), @ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcocommissions", type = BigDecimal.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "useragent", type = Integer.class),
				@ColumnResult(name = "retailerid", type = Integer.class),
				@ColumnResult(name = "producttypename", type = String.class) }) })

@NamedNativeQuery(name = "PackageMaster.CancelCalculationForAll", query = "SELECT product_name as productname, id as packageid, cas_product_id as casproductid, customer_amount as customeramount, mso_amount AS lcoamount,ROUND((mso_amount / 30) * :days, 2) AS msoamount, reference_id as referenceid, type as producttype,CASE WHEN type = 1 THEN 'BASE' ELSE CASE WHEN type = 2 THEN 'ADDON' ELSE 'ALACARTE' END END AS producttypename,0 as days FROM package_master WHERE find_in_set(id,:productlist) ORDER BY cas_product_id,type", resultSetMapping = "Mapping.GetcancelCalculation")
@NamedNativeQuery(name = "PackageMaster.CancelCalculationFcas", query = "SELECT product_name as productname, id as packageid, cas_product_id as casproductid, customer_amount as customeramount, mso_amount AS lcoamount,IF(fcas_mso_amount = 0, ROUND((mso_amount / 30) * :days, 2),ROUND((fcas_mso_amount / 30) *:days, 2)) AS msoamount, reference_id as referenceid, type as producttype, CASE WHEN type = 1 THEN 'BASE' ELSE CASE WHEN type = 2 THEN 'ADDON' ELSE 'ALACARTE' END END AS producttypename,0 as days FROM package_master WHERE find_in_set(id,:productlist) ORDER BY cas_product_id, type", resultSetMapping = "Mapping.GetcancelCalculation")
@NamedNativeQuery(name = "PackageMaster.RemoveProdIdList", query = "SELECT pm.product_name as productname,pm.id as packageid,pm.cas_product_id as casproductid,coalesce(ROUND((rl.customer_amount / days) * :days , 2),0.00) AS customeramount, rl.lco_amount as lcoamount,coalesce(ROUND((rl.lco_amount / days) * :days , 2),0.00) AS msoamount,pm.reference_id as referenceid,pm.type as producttype, CASE WHEN pm.type = 1 THEN 'BASE' WHEN pm.type = 2 THEN 'ADDON' ELSE 'ALACARTE' END AS producttypename,:days as days FROM recharge_log rl JOIN package_master pm ON pm.id = rl.package_id WHERE pm.type IN (2, 3) AND rl.id IN ( SELECT MAX(id) FROM recharge_log WHERE transaction_type = 2 AND reference_id = :smartcard AND find_in_set (package_id,:productlist) GROUP BY package_id) ORDER BY pm.type", resultSetMapping = "Mapping.GetcancelCalculation")
@NamedNativeQuery(name = "PackageMaster.getCurrentPackages", query = "SELECT product_name as productname, id as packageid,cas_product_id as casproductid, customer_amount as customeramount, mso_amount AS lcoamount,mso_amount as msoamount,reference_id as referenceid, type as producttype,CASE WHEN type = 1 THEN 'BASE'   WHEN type = 2 THEN 'ADDON' ELSE 'ALACARTE' END AS producttypename,0 as days FROM package_master WHERE find_in_set(id, :productlist)  ORDER BY cas_product_id,type", resultSetMapping = "Mapping.GetcancelCalculation")
@SqlResultSetMapping(name = "Mapping.GetcancelCalculation", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcoamount", type = Double.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "producttypename", type = String.class),
				@ColumnResult(name = "days", type = Integer.class)

		}) })
@NamedNativeQuery(name = "PackageMaster.getallAddonPackageUI", query = "SELECT pm.id,pm.product_name as productname,ROUND(pm.rate, 2) AS rate,pm.mso_amount as msoamount,  pm.cas_product_id as casproductid,ROUND((pm.rate + pm.tax), 2) AS customeramount,ROUND(((pm.rate + pm.tax) - pm.lco_commission), 2) AS lcoamount,ROUND(pm.tax, 2) AS tax,ROUND(pm.lco_commission, 2) AS lcocommission,(LENGTH(ap.addon_channel_list) - LENGTH(REPLACE(ap.addon_channel_list, ',', '')) + 1) - 1 AS channellist,bm.broadcaster_name as broadcastername,pm.type,pm.reference_id as referenceid FROM package_master pm JOIN  addonpackage ap ON pm.reference_id = ap.order_id JOIN broadcaster_master bm ON ap.broadcaster_id = bm.id WHERE  pm.type = 2 AND pm.cas_type = :castype AND pm.is_active = TRUE AND pm.is_delete = 0  AND pm.id NOT IN (SELECT package_id FROM addonpackage_mst WHERE smartcard = :smartcard AND expiry_date > NOW() )  AND ap.id NOT IN (SELECT cp.reference_id FROM packages AS p JOIN package_master AS pm ON pm.reference_id = p.order_id JOIN combo_packages AS cp ON cp.package_id = p.package_id WHERE  pm.id = :baseid AND cp.package_type = :packagetype  AND cp.product_type = :producttype ) AND  find_in_set(trim(ap.id),:productlist)  ORDER BY  pm.product_name", resultSetMapping = "Mapping.getAddonlist")
@SqlResultSetMapping(name = "Mapping.getAddonlist", classes = {
		@ConstructorResult(targetClass = PackageMaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "lcoamount", type = Double.class),
				@ColumnResult(name = "lcocommission", type = double.class),
				@ColumnResult(name = "channellist", type = String.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "broadcastername", type = String.class), }) })

//When isChecked is true (package is under LCO group)
@NamedNativeQuery(name = "PackageMaster.findWhenChecked", query = "SELECT 0 AS sublcorate, pm.id as packageid,  pm.type AS producttype,  pm.product_name as productname, pm.cas_product_id as casproductid, (SUM(CASE WHEN lc.is_percentage = 0 THEN ROUND((pm.customer_amount - lc.commission_value), 2) ELSE ROUND((pm.customer_amount - (pm.rate / 100 * lc.commission_value)), 2)  END) / 30) AS msoamount, (pm.lco_commission / 30) AS lcocommission, (pm.rate / 30) AS rate, (pm.customer_amount / 30) AS customeramount, (pm.tax / 30) AS tax,  pm.reference_id as referenceid FROM package_master pm JOIN lco_commission_master lc ON pm.reference_id = lc.product_id AND pm.type = lc.product_type WHERE lc.product_id > 0  AND lc.is_active = 1 AND lc.lco_group_id = :lcogroupid  AND pm.is_delete = 0 AND FIND_IN_SET(pm.id, :channellist) AND pm.type IN (1) GROUP BY pm.id, pm.type, pm.product_name, pm.cas_product_id, pm.lco_commission, pm.rate, pm.customer_amount, pm.tax, pm.reference_id UNION SELECT 0 AS sublco_rate,  pm.id, pm.type AS product_type, pm.product_name, pm.cas_product_id, (pm.mso_amount / 30) AS mso_amount,  (pm.lco_commission / 30) AS lco_commission, (pm.rate / 30) AS rate, (pm.customer_amount / 30) AS customer_amount,  (pm.tax / 30) AS tax,  pm.reference_id FROM package_master pm WHERE  FIND_IN_SET(pm.id, :channellist)  AND pm.type IN (2, 3);", resultSetMapping = "Mapping.getPerDayAmountBysublco")
@NamedNativeQuery(name = "PackageMaster.findWhenNotChecked", query = "SELECT 0 AS sublcorate, pm.id as packageid, pm.type AS producttype, pm.product_name as productname,  pm.cas_product_id as casproductid, (pm.mso_amount / 30) AS msoamount,  (pm.lco_commission / 30) AS lcocommission,  (pm.rate / 30) AS rate,  (pm.customer_amount / 30) AS customeramount, (pm.tax / 30) AS tax, pm.reference_id as referenceid FROM package_master pm WHERE FIND_IN_SET(pm.id, :channellist) AND pm.type IN (1) UNION SELECT  0 AS sublcorate, pm.id, pm.type AS producttype, pm.product_name as productname, pm.cas_product_id as casproductid,  (pm.mso_amount / 30) AS msoamount, (pm.lco_commission / 30) AS lcocommission, (pm.rate / 30) AS rate,  (pm.customer_amount / 30) AS customeramount, (pm.tax / 30) AS tax, pm.reference_id as referenceid FROM  package_master pm WHERE FIND_IN_SET(pm.id, :channellist) AND pm.type IN (2, 3)", resultSetMapping = "Mapping.getPerDayAmountBysublco")
@NamedNativeQuery(name = "PackageMaster.findWhenSublcoRateExists", query = "SELECT ((sr.sublco_rate / 30) * :days) AS sublcorate, pm.id as packageid, pm.type AS producttype, pm.product_name as productname, pm.cas_product_id as casproductid, (pm.mso_amount / 30) AS msoamount,  (pm.lco_commission / 30) AS lcocommission, (pm.rate / 30) AS rate, (pm.customer_amount / 30) AS customeramount, (pm.tax / 30) AS tax,  pm.reference_id as referenceid FROM package_master pm JOIN  packages p ON pm.reference_id = p.order_id JOIN  sublco_rate sr ON p.package_id = sr.package_id WHERE FIND_IN_SET(pm.id, :channellist)  AND sr.retailer_id = :retailerid GROUP BY pm.id, pm.type, pm.product_name, pm.cas_product_id, pm.mso_amount, pm.lco_commission, pm.rate, pm.customer_amount, pm.tax, pm.reference_id UNION SELECT 0 AS sublcorate,  pm.id, pm.type AS producttype,pm.product_name as productname, pm.cas_product_id as casproductid, (pm.mso_amount / 30) AS msoamount, (pm.lco_commission / 30) AS lcocommission,  (pm.rate / 30) AS rate,  (pm.customer_amount / 30) AS customeramount,  (pm.tax / 30) AS tax,  pm.reference_id  as referenceid FROM package_master pm WHERE FIND_IN_SET(pm.id, :channellist)  AND pm.type IN (2, 3)", resultSetMapping = "Mapping.getPerDayAmountBysublco")
@SqlResultSetMapping(name = "Mapping.getPerDayAmountBysublco", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "sublcorate", type = Double.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "producttype", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "referenceid", type = Integer.class), }) })

@NamedNativeQuery(name = "PackageMaster.getAddondetailsBySmartcard", query = "select pm.product_name as productname,pm.reference_id as referenceid,pm.cas_product_id as casproductid,am.smartcard as smartcard,am.expiry_date as expirydate,pm.id  as packageid from addonpackage_mst as am join package_master pm on am.package_id=pm.id where smartcard=:smartcard and am.expiry_date>now() order by pm.product_name", resultSetMapping = "Mapping.GetAddonDetails")
@NamedNativeQuery(name = "PackageMaster.getAlacartedetailsBySmartcard", query = "select c.channel_name as productname,al.channel_id as referenceid,pm.cas_product_id as casproductid,al.smartcard,al.expiry_date as expirydate,pm.id as packageid from alacarte  as al join package_master pm on pm.reference_id=al.channel_id join channel as c on al.channel_id=c.channel_id where al.expiry_date>now()  and pm.type=3 and al.smartcard=:smartcard and pm.cas_type=al.castype and c.isactive=1 and pm.is_delete=0", resultSetMapping = "Mapping.GetAddonDetails")
@NamedNativeQuery(name = "PackageMaster.getExpiryAlacartedetailsBySmartcard", query = "select c.channel_name as productname,al.channel_id as referenceid,pm.cas_product_id as casproductid,al.smartcard,al.expiry_date as expirydate,pm.id as packageid from alacarte  as al join package_master pm on pm.reference_id=al.channel_id join channel as c on al.channel_id=c.channel_id where al.expiry_date<now()  and pm.type=3 and al.smartcard=:smartcard and pm.cas_type=al.castype and c.isactive=1 and pm.is_delete=0", resultSetMapping = "Mapping.GetAddonDetails")
@SqlResultSetMapping(name = "Mapping.GetAddonDetails", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class)

		}) })

@NamedNativeQuery(name = "PackageMaster.getPackInfoByLcogrupidPackidAndDays", query = "select pm.cas_product_id as casproductid, coalesce(round((sum(round((pm.mso_amount+lc.commission_value),2)/30))*:days,2),0)  as msoamount from package_master as pm join lco_commission_master lc on pm.type=lc.product_type and lc.product_id=pm.reference_id where lc.isDistributor=true and lc.product_id>0 and lc.isactive=1 and lc.lco_group_id=:lcogroupid and pm.is_delete=0 and pm.id=:packid", resultSetMapping = "Mapping.getMsoAmount")
@NamedNativeQuery(name = "PackageMaster.getPackInfoByLcogrouidPackidOpIdRetailerIdAndDays", query = "SELECT pm.cas_product_id as casproductid, ROUND((pm.mso_amount + lc.commission_value), 2) / 30 * :days + (sr.sublco_rate / 30) * :days AS msoamount FROM package_master pm  JOIN  packages p ON p.order_id = pm.reference_id join sublco_rate sr  ON p.package_id = sr.package_id JOIN lco_commission_master lc ON pm.reference_id = lc.product_id AND pm.type = lc.product_type WHERE  lc.isDistributor = TRUE AND lc.product_id > 0 AND lc.isactive = 1 AND lc.lco_group_id = :lcogroupid AND pm.is_delete = 0 AND sr.operator_id = :opid AND sr.retailer_id = :retailerid  AND sr.package_id = :packid GROUP BY p.package_id", resultSetMapping = "Mapping.getMsoAmount")
@NamedNativeQuery(name = "PackageMaster.getPackInfoByPackidAndDays", query = "SELECT pm.cas_product_id as casproductid,ROUND((pm.mso_amount / 30) * :days, 2) AS msoamount FROM package_master pm WHERE pm.id = :pmId", resultSetMapping = "Mapping.getMsoAmount")
@NamedNativeQuery(name = "PackageMaster.getLcoPackInfoByForLcoGroupIdPackIdAndDays", query = "SELECT pm.cas_product_id as casproductid,ROUND((SUM(IF(lc.is_percentage=0, ROUND((pm.customer_amount-lc.commission_value),2),ROUND((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) /30)) * :days, 2) AS msoamount FROM package_master AS pm JOIN lco_commission_master AS lc ON pm.reference_id = lc.product_id WHERE  lc.isDistributor=0  and lc.product_id>0 and pm.id = :pmId AND lc.lco_group_id = :lcoGroupId AND lc.isactive = 1 AND pm.is_delete = 0", resultSetMapping = "Mapping.getMsoAmount")
@NamedNativeQuery(name = "PackageMaster.getLcoPackInfoByOpIdRetailerIdPackIdLcogroupIdAndDays", query = "SELECT pm.cas_product_id as casproductid, (IF(lc.is_percentage = 0, ROUND((pm.customer_amount-lc.commission_value),2),ROUND((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) / 30) * :days + ((sr.sublco_rate / 30) * :days) AS msoamount FROM sublco_rate sr JOIN package_master pm ON pm.reference_id = sr.package_id JOIN packages p ON p.package_id = sr.package_id JOIN lco_commission_master lc ON pm.reference_id = lc.product_id WHERE lc.isDistributor=0 and lc.product_id>0 and sr.operator_id = :opId AND sr.retailer_id = :retailerId AND sr.package_id = :packageId AND lc.lco_group_id = :lcoGroupId AND lc.isactive = 1 AND pm.is_delete = 0 GROUP BY p.package_id", resultSetMapping = "Mapping.getMsoAmount")
@SqlResultSetMapping(name = "Mapping.getMsoAmount", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),

		}) })

@NamedNativeQuery(name = "PackageMaster.getPackageMasterListByType", query = "select pm.id,pm.product_name as productname,cm.cas_name as casname,pm.reference_id as referenceid,pm.cas_product_id as casproductid,CASE WHEN type = 1 THEN 'Base Package' ELSE CASE WHEN type = 2 THEN 'Addon Package' ELSE 'Alacarte' END END AS producttypename,pm.rate as rate,round(customer_amount,2) as customeramount,round(mso_amount,2) as msoamount,pm.lco_commission as lcocommission,pm.created_date as createddate,if(pm.is_delete,'Deactive','Active') as statusdisplay,if(isdefault_package,'Yes','No') as isdefaultdisplay,pm.is_active as isactive,pm.is_delete as isdelete,pm.tax as tax,pm.type as type,pm.cas_type as castype from package_master pm join cas_master cm on cm.id=pm.cas_type where pm.type=:type order by pm.cas_product_id,pm.is_active asc", resultSetMapping = "Mapping.GetPackageDetailsByCasType")
@NamedNativeQuery(name = "PackageMaster.getPackageMasterList", query = "select pm.id,pm.product_name as productname,cm.cas_name as casname,pm.reference_id as referenceid,pm.cas_product_id as casproductid,CASE WHEN type = 1 THEN 'Base Package' ELSE CASE WHEN type = 2 THEN 'Addon Package' ELSE 'Alacarte' END END AS producttypename,pm.rate as rate,round(customer_amount,2) as customeramount,round(mso_amount,2) as msoamount,pm.lco_commission as lcocommission,pm.created_date as createddate,if(pm.is_delete,'Deactive','Active') as statusdisplay,if(isdefault_package,'Yes','No') as isdefaultdisplay,pm.is_active as isactive,pm.is_delete as isdelete,pm.tax as tax,pm.type as type,pm.cas_type as castype from package_master pm join cas_master cm on cm.id=pm.cas_type  order by pm.cas_product_id,pm.is_active asc", resultSetMapping = "Mapping.GetPackageDetailsByCasType")
@NamedNativeQuery(name = "PackageMaster.getPackageMasterListByTypeAndCastype", query = "select pm.id,pm.product_name as productname,cm.cas_name as casname,pm.reference_id as referenceid,pm.cas_product_id as casproductid,CASE WHEN type = 1 THEN 'Base Package' ELSE CASE WHEN type = 2 THEN 'Addon Package' ELSE 'Alacarte' END END AS producttypename,pm.rate as rate,round(customer_amount,2) as customeramount,round(mso_amount,2) as msoamount,pm.lco_commission as lcocommission,pm.created_date as createddate,if(pm.is_delete,'Deactive','Active') as statusdisplay,if(isdefault_package,'Yes','No') as isdefaultdisplay,pm.is_active as isactive,pm.is_delete as isdelete,pm.tax as tax,pm.type as type,pm.cas_type as castype from package_master pm join cas_master cm on cm.id=pm.cas_type where pm.type=:type and pm.cas_type=:castype order by pm.cas_product_id,pm.is_active asc", resultSetMapping = "Mapping.GetPackageDetailsByCasType")
@NamedNativeQuery(name = "PackageMaster.getPackageMasterListAndCastype", query = "select pm.id,pm.product_name as productname,cm.cas_name as casname,pm.reference_id as referenceid,pm.cas_product_id as casproductid,CASE WHEN type = 1 THEN 'Base Package' ELSE CASE WHEN type = 2 THEN 'Addon Package' ELSE 'Alacarte' END END AS producttypename,pm.rate as rate,round(customer_amount,2) as customeramount,round(mso_amount,2) as msoamount,pm.lco_commission as lcocommission,pm.created_date as createddate,if(pm.is_delete,'Deactive','Active') as statusdisplay,if(isdefault_package,'Yes','No') as isdefaultdisplay,pm.is_active as isactive,pm.is_delete as isdelete,pm.tax as tax,pm.type as type,pm.cas_type as castype from package_master pm join cas_master cm on cm.id=pm.cas_type where pm.cas_type=:castype  order by pm.cas_product_id,pm.is_active asc", resultSetMapping = "Mapping.GetPackageDetailsByCasType")
@SqlResultSetMapping(name = "Mapping.GetPackageDetailsByCasType", classes = {
		@ConstructorResult(targetClass = PackageMaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "producttypename", type = String.class),
				@ColumnResult(name = "rate", type = BigDecimal.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "msoamount", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "isdefaultdisplay", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "isdelete", type = Boolean.class),
				@ColumnResult(name = "tax", type = Double.class), @ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "castype", type = Integer.class),

		}) })

@NamedNativeQuery(name = "PackageMaster.getWeeklyActiveySubscriberReport", query = "select 'BASE' as type,ucase(sm.customer_name) as customername,ucase(cm.cas_name) as casname,pm.product_name as productname,pm.cas_product_id as casproductid,sm.id as subid,sa.smartcard,sa.boxid,sph.expiry_date as expirydate,sph.created_date as logdate from subscriber_package_history sph join smartcard_allocation sal on sal.smartcard=sph.smartcard  join subscriber_accounts sa on sa.smartcard=sph.smartcard join subscriber_mst sm on sm.id=sa.sub_id join cas_master cm on cm.id=sal.castype join package_master pm on pm.id=sph.new_package_id join operator op on op.operator_id=sm.operator_id where cm.isactive=1 and  sph.id in(select max(id) from subscriber_package_history where created_date<=:todate group by smartcard) and sph.created_date<=:todate and sph.expiry_date>=:todate and pm.type=1  union  select 'ADDON' as type,ucase(sm.customer_name) as customername,ucase(cm.cas_name) as casname,pm.product_name as productname,pm.cas_product_id as casproductid,sm.id as subid,sa.smartcard,sa.boxid,sph.updated_date as expirydate,sph.prev_date as logdate from  subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join subscriber_mst sm on sm.id=sa.sub_id join package_master pm on pm.id=sph.addon_new_package_id join operator op on op.operator_id=sm.operator_id join cas_master cm on cm.id=sa.castype where   cm.isactive=1 and  sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:todate  group by smartcard,addon_new_package_id) and sph.prev_date<=:todate  and sph.updated_date>=:todate  and pm.type=2 union select 'ALACARTE' as type ,ucase(sm.customer_name) as customername,ucase(cm.cas_name) as casname,pm.product_name as productname,pm.cas_product_id as casproductid,sm.id as subid,sa.smartcard,sa.boxid,sph.expiry_date as expirydate,sph.log_date as logdate from alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join subscriber_mst sm on sm.id=sa.sub_id  join package_master pm on pm.reference_id=sph.new_product_id join smartcard_allocation sal on sal.smartcard=sph.smartcard join cas_master cm on cm.id=sal.castype join operator op on op.operator_id=sm.operator_id where cm.isactive=1 and  sph.id in(select max(id) from alacarte_history where log_date<=:todate group by smartcard,new_product_id) and sph.log_date<=:todate and sph.expiry_date>=:todate and pm.type=3 and pm.cas_type=sa.castype  order by logdate", resultSetMapping = "Mapping.GetWeeklySubscriptionReport")
@NamedNativeQuery(name = "PackageMaster.getWeeklyDeactiveySubscriberReport", query = "select 'BASE' as type,upper(sm.customer_name) as customername,upper(cm.cas_name) as casname, pm.product_name as productname,pm.cas_product_id as casproductid,sm.id as subid,sph.smartcard,sa.boxid,sph.expiry_date as expirydate,sph.created_date as logdate from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master as cm on cm.id=sal.castype join operator op on op.operator_id=sm.operator_id where  cm.isactive=1 and sph.id in(select max(id) from subscriber_package_history where created_date <=:todate group by smartcard) and sph.created_date < :todate and sph.expiry_date < :todate and  pm.type=1 union select 'ADDON' as type,upper(sm.customer_name) as customername,upper(cm.cas_name) as casname,pm.product_name as product_name,pm.cas_product_id as casproductid,sm.id as subid,sa.smartcard,sa.boxid as boxid,sph.updated_date as expirydate,sph.prev_date as logdate from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join cas_master cm on cm.id=sa.castype where  cm.isactive=1 and sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:todate group by smartcard,addon_new_package_id) and sph.prev_date<:todate and sph.updated_date < :todate  and pm.type=2  union select 'ALACARTE' as type, upper(sm.customer_name) as customername,upper(cm.cas_name) as casname,pm.product_name as productname,pm.cas_product_id as casproductid,  sm.id as subid,sa.smartcard,sa.boxid,sph.expiry_date as expirydate,sph.log_date as logdate from alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel ch on ch.channel_id=sph.new_product_id join package_master pm on pm.reference_id=ch.channel_id join subscriber_mst sm on sm.id=sa.sub_id join cas_master cm on cm.id=sa.castype join operator op on op.operator_id=sm.operator_id where cm.isactive=1 and  sph.id in(select max(id) from alacarte_history where log_date<=:todate group by smartcard,new_product_id) and sph.log_date<:todate and sph.expiry_date<:todate and  pm.type=3  and  pm.cas_type=sa.castype order by logdate", resultSetMapping = "Mapping.GetWeeklySubscriptionReport")
@SqlResultSetMapping(name = "Mapping.GetWeeklySubscriptionReport", classes = {
		@ConstructorResult(targetClass = WeeklySubscriptionDTO.class, columns = {
				@ColumnResult(name = "type", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),

		}) })

@NamedNativeQuery(name = "PackageMaster.getAsonDateAllOperatorActiveAllProductSubscriptionReport", query = "select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,sph.new_package_id as packageid,sph.created_date as logdate,'BASE' as type,cm.cas_name as casname from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master as cm on cm.id=sal.castype join operator as op on op.operator_id=sm.operator_id where  cm.isactive=1 and  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<=:date and sph.expiry_date>=:date  and pm.type=1 and sa.isblock_box=0 union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard as smartcard,sa.boxid as boxid,sph.updated_date as expirydate,pm.product_name as productname,sph.addon_new_package_id as packageid,sph.prev_date as logdate,'ADDON' as type,cm.cas_name as casname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join operator as op on op.operator_id=sm.operator_id join cas_master as cm on cm.id=sa.castype where   cm.isactive=1 and sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<=:date and sph.updated_date>=:date and pm.type=2 and sa.isblock_box=0 union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sa.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,pm.id as packageid,sph.log_date as logdate,'ALACARTE' as type,cm.cas_name as casname from alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join package_master pm on pm.reference_id=ch.channel_id join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=sa.castype join operator as op on op.operator_id=sm.operator_id where   cm.isactive=1 and  sph.id in(select max(id) from alacarte_history where log_date<=:date group by smartcard,new_product_id) and sph.log_date<=:date and sph.expiry_date>=:date and pm.type=3 and sa.isblock_box=0 and pm.cas_type=sa.castype order by logdate", resultSetMapping = "Mapping.GetAsonDateAllProductSubscriptionReport")
@NamedNativeQuery(name = "PackageMaster.getAsonDateOperatorwiseActiveAllProductwiseSubscriptionReport", query = "select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,sph.new_package_id as packageid,sph.created_date as logdate,'BASE' as type,cm.cas_name as casname from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master as cm on cm.id=sal.castype join operator as op on op.operator_id=sm.operator_id where  cm.isactive=1 and  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<=:date and sph.expiry_date>=:date  and pm.type=1 and sa.isblock_box=0 and sm.operator_id=:operatorid union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard as smartcard,sa.boxid as boxid,sph.updated_date as expirydate,pm.product_name as productname,sph.addon_new_package_id as packageid,sph.prev_date as logdate,'ADDON' as type,cm.cas_name as casname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join operator as op on op.operator_id=sm.operator_id join cas_master as cm on cm.id=sa.castype where   cm.isactive=1 and sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<=:date and sph.updated_date>=:date and pm.type=2 and sa.isblock_box=0 and sm.operator_id=:operatorid union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sa.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,pm.id as packageid,sph.log_date as logdate,'ALACARTE' as type,cm.cas_name as casname from alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join package_master pm on pm.reference_id=ch.channel_id join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=sa.castype join operator as op on op.operator_id=sm.operator_id where   cm.isactive=1 and  sph.id in(select max(id) from alacarte_history where log_date<=:date group by smartcard,new_product_id) and sph.log_date<=:date and sph.expiry_date>=:date and pm.type=3 and sa.isblock_box=0 and sm.operator_id=:operatorid and pm.cas_type=sa.castype order by logdate", resultSetMapping = "Mapping.GetAsonDateAllProductSubscriptionReport")
@NamedNativeQuery(name = "PackageMaster.getAsonDateAllOperatorDectiveAllProductSubscriptionReport", query = "select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,sph.new_package_id as packageid,sph.created_date as logdate,'BASE' as type,cm.cas_name as casname from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master as cm on cm.id=sal.castype join operator as op on op.operator_id=sm.operator_id where  cm.isactive=1 and  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<=:date and sph.expiry_date<:date  and pm.type=1 and sa.isblock_box=0 union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard as smartcard,sa.boxid as boxid,sph.updated_date as expirydate,pm.product_name as productname,sph.addon_new_package_id as packageid,sph.prev_date as logdate,'ADDON' as type,cm.cas_name as casname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join operator as op on op.operator_id=sm.operator_id join cas_master as cm on cm.id=sa.castype where   cm.isactive=1 and sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<=:date and sph.updated_date<:date and pm.type=2 and sa.isblock_box=0 union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sa.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,pm.id as packageid,sph.log_date as logdate,'ALACARTE' as type,cm.cas_name as casname from alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join package_master pm on pm.reference_id=ch.channel_id join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=sa.castype join operator as op on op.operator_id=sm.operator_id where   cm.isactive=1 and  sph.id in(select max(id) from alacarte_history where log_date<=:date group by smartcard,new_product_id) and sph.log_date<=:date and sph.expiry_date<:date and pm.type=3 and sa.isblock_box=0 and pm.cas_type=sa.castype order by logdate", resultSetMapping = "Mapping.GetAsonDateAllProductSubscriptionReport")
@NamedNativeQuery(name = "PackageMaster.getAsonDateOperatorwiseDectiveAllProductwiseSubscriptionReport", query = "select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,sph.new_package_id as packageid,sph.created_date as logdate,'BASE' as type,cm.cas_name as casname from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master as cm on cm.id=sal.castype join operator as op on op.operator_id=sm.operator_id where  cm.isactive=1 and  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<=:date and sph.expiry_date<:date  and pm.type=1 and sa.isblock_box=0  and sm.operator_id=:operatorid union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sph.smartcard as smartcard,sa.boxid as boxid,sph.updated_date as expirydate,pm.product_name as productname,sph.addon_new_package_id as packageid,sph.prev_date as logdate,'ADDON' as type,cm.cas_name as casname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst as sm on sm.id=sa.sub_id join operator as op on op.operator_id=sm.operator_id join cas_master as cm on cm.id=sa.castype where   cm.isactive=1 and sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<=:date and sph.updated_date<:date and pm.type=2 and sa.isblock_box=0  and sm.operator_id=:operatorid union select pm.cas_product_id as casproductid,op.operator_name as operatorname,sm.customer_name as customername,sm.id as subid,sa.smartcard,sa.boxid,sph.expiry_date as expirydate,UPPER(pm.product_name) as productname,pm.id as packageid,sph.log_date as logdate,'ALACARTE' as type,cm.cas_name as casname from alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join package_master pm on pm.reference_id=ch.channel_id join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=sa.castype join operator as op on op.operator_id=sm.operator_id where   cm.isactive=1 and  sph.id in(select max(id) from alacarte_history where log_date<=:date group by smartcard,new_product_id) and sph.log_date<=:date and sph.expiry_date<:date and pm.type=3 and sa.isblock_box=0 and pm.cas_type=sa.castype and sm.operator_id=:operatorid order by logdate", resultSetMapping = "Mapping.GetAsonDateAllProductSubscriptionReport")
@SqlResultSetMapping(name = "Mapping.GetAsonDateAllProductSubscriptionReport", classes = {
		@ConstructorResult(targetClass = AsonDateProductwiseSubscriptionDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "logdate", type = String.class), @ColumnResult(name = "type", type = String.class),
				@ColumnResult(name = "casname", type = String.class),

		}) })

@NamedNativeQuery(name = "PackageMaster.getDashboardReceptionBaseReport", query = "SELECT p.order_id as referenceid,p.package_name as productname,p.package_rate as rate,pm.cas_product_id as casproductid,ca.cas_name as casname,p.package_id as packageid FROM package_master AS pm JOIN packages AS p ON p.order_id = pm.reference_id join cas_master ca on ca.id=pm.cas_type WHERE pm.is_active = 1 AND pm.is_delete = 0 AND pm.type = 1 group by p.order_id", resultSetMapping = "Mapping.GetDashboardPackReport")
@NamedNativeQuery(name = "PackageMaster.getDashboardAllBaseReport", query = "SELECT p.order_id as referenceid,p.package_name as productname,p.package_rate as rate,pm.cas_product_id as casproductid,ca.cas_name as casname,p.package_id as packageid FROM package_master AS pm JOIN packages AS p ON p.order_id = pm.reference_id join cas_master ca on ca.id=pm.cas_type WHERE pm.is_active = 1 AND pm.is_delete = 0 AND pm.type = 1 and ca.isactive=1 group by p.order_id", resultSetMapping = "Mapping.GetDashboardPackReport")
@NamedNativeQuery(name = "PackageMaster.getDashboardReceptionAddonReport", query = "select a.order_id as referenceid,a.addon_package_name as productname,a.addon_package_rate as rate,pm.cas_product_id as casproductid,ca.cas_name as casname,a.id as packageid from addonpackage as a join package_master pm on pm.reference_id=a.order_id join cas_master ca on ca.id=pm.cas_type where pm.is_active=1 and is_delete=0 and pm.type=2 group by a.order_id", resultSetMapping = "Mapping.GetDashboardPackReport")
@NamedNativeQuery(name = "PackageMaster.getDashboardAllAddonReport", query = "select a.order_id as referenceid,a.addon_package_name as productname,a.addon_package_rate as rate,pm.cas_product_id as casproductid,ca.cas_name as casname,a.id as packageid from addonpackage as a join package_master pm on pm.reference_id=a.order_id join cas_master ca on ca.id=pm.cas_type where pm.is_active=1 and is_delete=0 and pm.type=2 and ca.isactive=1 group by a.order_id", resultSetMapping = "Mapping.GetDashboardPackReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardPackReport", classes = {
		@ConstructorResult(targetClass = DashboardPackageDTO.class, columns = {
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "rate", type = Double.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class)

		}) })

@NamedNativeQuery(name = "PackageMaster.getDashboardPayChannelReport", query = "select c.channel_name as channelname,c.product_id as productid,c.service_id as serviceid,c.created_date as createddate,c.inr_amt as rate from channel as c where  c.isactive=1 and c.inr_amt>0", resultSetMapping = "Mapping.GetDashboardChannelReport")
@NamedNativeQuery(name = "PackageMaster.getDashboardFTAChannelReport", query = "select c.channel_name as channelname,c.product_id as productid,c.service_id as serviceid,c.created_date as createddate,c.inr_amt as rate from channel as c where  c.isactive=1 and c.inr_amt=0", resultSetMapping = "Mapping.GetDashboardChannelReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardChannelReport", classes = {
		@ConstructorResult(targetClass = DashboardChannelDTO.class, columns = {
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "serviceid", type = Integer.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "rate", type = Double.class)

		}) })


//
@NamedNativeQuery(name = "PackageMaster.getBaseData", query = "select obr.package_id as casproductid,obr.product_name as productname,castype,w1,w2,w3,w4,avg from overall_broadcaster_report obr,package_master pm where obr.package_id=pm.id and pm.is_delete=0 and obr.type=1 and month=:month and year=:year order by obr.product_name", resultSetMapping = "Mapping.overallbase")
@SqlResultSetMapping(name = "Mapping.overallbase", classes = {
		@ConstructorResult(targetClass = OverallReportDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class), @ColumnResult(name = "w1", type = Integer.class),
				@ColumnResult(name = "w2", type = Integer.class), @ColumnResult(name = "w3", type = Integer.class),
				@ColumnResult(name = "w4", type = Integer.class), @ColumnResult(name = "avg", type = Integer.class),

		}) })
@NamedNativeQuery(name = "PackageMaster.getpackagelistCombinedCasewise", query = "select obr.reference_id as casproductid,obr.product_name as productname,obr.castype,sum(w1) as w1,sum(w2) as w2,sum(w3) as w3,sum(w4) as w4,avg  from overall_broadcaster_report obr,package_master pm,cas_master cm where pm.id=obr.package_id and obr.castype=pm.cas_type and cm.id=pm.cas_type and cm.isactive=1 and pm.is_delete=0 and obr.broadcaster_id=:broadcasterid and obr.type=:type and month=:month and year=:year and castype=:castype group by obr.reference_id order by obr.product_name", resultSetMapping = "Mapping.getpackagelistbp")
@NamedNativeQuery(name = "PackageMaster.getpackagelistGroupCasewise", query = "select obr.reference_id as casproductid,obr.product_name as productname,obr.castype,w1,w2,w3,w4,avg from overall_broadcaster_report obr,package_master pm,cas_master cm where pm.id=obr.package_id and obr.castype=pm.cas_type and cm.id=pm.cas_type and cm.isactive=1 and pm.is_delete=0 and obr.broadcaster_id=:broadcasterid and obr.type=:type and month=:month and year=:year and castype=:castype order by obr.product_name", resultSetMapping = "Mapping.getpackagelistbp")
@NamedNativeQuery(name = "PackageMaster.getAddonpackageSkyvision", query = "select obr.reference_id as casproductid,obr.product_name as productname,obr.castype,w1,w2,w3,w4,avg from overall_broadcaster_report obr  where product_name like :productname and month =:month and year =:year and type=:type", resultSetMapping = "Mapping.getpackagelistbp")
@NamedNativeQuery(name = "PackageMaster.getaddonwiseGrouped", query = "select reference_id as casproductid,product_name as productname,castype,w1,w2,w3,w4,avg from overall_broadcaster_report where broadcaster_id=0 and castype=:castype and reference_id=:refid and type=:type and month=:month and year=:year", resultSetMapping = "Mapping.getpackagelistbp")
@NamedNativeQuery(name = "PackageMaster.getaddonwiseCombined", query = "select reference_id as casproductid,product_name as productname,castype,sum(w1) as w1,sum(w2) as w2,sum(w3) as w3,sum(w4) as w4,avg from overall_broadcaster_report where broadcaster_id=0 and reference_id=:refid and type=:type and month=:month and year=:year group by reference_id", resultSetMapping = "Mapping.getpackagelistbp")
@NamedNativeQuery(name = "PackageMaster.getpackagelistCombined", query = "select obr.reference_id as casproductid,obr.product_name as productname,obr.castype,sum(w1) as w1,sum(w2) as w2,sum(w3) as w3,sum(w4) as w4,avg  from overall_broadcaster_report obr,package_master pm,cas_master cm where pm.id=obr.package_id and obr.castype=pm.cas_type and cm.id=pm.cas_type and cm.isactive=1 and pm.is_delete=0 and obr.broadcaster_id=:broadcasterid and obr.type=:type and month=:month and year=:year  group by obr.reference_id order by obr.product_name", resultSetMapping = "Mapping.getpackagelistbp")
//@NamedNativeQuery(name = "PackageMaster.getpackagelistGroupwise", query = "select obr.reference_id as casproductid,obr.product_name as productname,obr.castype,w1,w2,w3,w4,avg from overall_broadcaster_report obr where  obr.broadcaster_id=:broadcasterid and obr.type=:type and month=:month and year=:year order by obr.product_name", resultSetMapping = "Mapping.getpackagelistbp")
@NamedNativeQuery(name = "PackageMaster.getpackagelistGroupwise", query = "select obr.reference_id as casproductid,obr.product_name as productname,obr.castype,w1,w2,w3,w4,avg from overall_broadcaster_report obr,package_master pm,cas_master cm where pm.id=obr.package_id and obr.castype=pm.cas_type and cm.id=pm.cas_type and cm.isactive=1 and pm.is_delete=0 and obr.broadcaster_id=:broadcasterid and obr.type=:type and month=:month and year=:year order by obr.product_name", resultSetMapping = "Mapping.getpackagelistbp")
@SqlResultSetMapping(name = "Mapping.getpackagelistbp", classes = {
		
		@ConstructorResult(targetClass = OverallReportDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class), @ColumnResult(name = "w1", type = Integer.class),
				@ColumnResult(name = "w2", type = Integer.class), @ColumnResult(name = "w3", type = Integer.class),
				@ColumnResult(name = "w4", type = Integer.class), @ColumnResult(name = "avg", type = Integer.class),

		}) })
@NamedNativeQuery(name = "PackageMaster.getpackagelist", query = "select pm.id as casproductid,pm.cas_type as castype,a.order_id as id,pm.product_name as productname from package_master pm ,addonpackage a where pm.type=:type  and (a.broadcaster_id=:broadcasterid  or a.broadcaster_id=0)  and pm.reference_id=a.order_id and pm.rate>0 order by pm.product_name", resultSetMapping = "Mapping.getpackagecasewise")
@NamedNativeQuery(name = "PackageMaster.getpackagelistCaswise", query = "select pm.id as casproductid,pm.cas_type as castype,a.order_id as id,pm.product_name as productname  from package_master pm ,addonpackage a where pm.type=:type  and (a.broadcaster_id=:broadcasterid  or a.broadcaster_id=0)  and pm.reference_id=a.order_id and pm.rate>0 and pm.cas_type=:castype order by pm.product_name", resultSetMapping = "Mapping.getpackagecasewise")
@SqlResultSetMapping(name = "Mapping.getpackagecasewise", classes = {
		@ConstructorResult(targetClass = OverallReportDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "castype", type = Integer.class), @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),

		}) })

@NamedNativeQuery(name = "PackageMaster.getAddonlist", query = "select c.channel_id as casproductid,ucase(c.channel_name) as productname,pm.cas_type as castype,ucase(ca.cas_name) as casname from channel c,package_master pm,cas_master ca where c.isactive=true and pm.is_delete=false and pm.is_active=true and pm.reference_id=c.channel_id and pm.type=:type and ca.id=pm.cas_type and broadcaster_id=:broadcasterid and ca.isactive=1  order by channel_name", resultSetMapping = "Mapping.getpackage")
@NamedNativeQuery(name = "PackageMaster.getAddonlistCaswise", query = "select  c.channel_id as casproductid,ucase(c.channel_name) as productname,pm.cas_type as castype,ucase(ca.cas_name) as casname from channel c,package_master pm,cas_master ca where c.isactive=true and pm.is_delete=false and pm.is_active=true and pm.reference_id=c.channel_id and pm.type=:type and ca.id=pm.cas_type  and ca.isactive=1 and cas_type=:castype and broadcaster_id=:broadcasterid order by channel_name", resultSetMapping = "Mapping.getpackage")
@SqlResultSetMapping(name = "Mapping.getpackage", classes = {
		@ConstructorResult(targetClass = OverallReportDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class)

		}) })
//
@NamedNativeQuery(name = "PackageMaster.getPerDayAmountUnderSublcoGroup", query = "select id,product_type as type,product_name as productname,0 as  casproductid,0 as rate,0 as tax,0 as  customeramount,0 as  lcocommission,0  as sublcocommission,0 as ispercentage,0 as referenceid from sublco_commission_master where product_id=0 and sublco_group_id=:sublcogroupid union select pm.id,pm.type,pm.product_name as productname,pm.cas_product_id as casproductid,(pm.rate/30) as rate,(pm.tax/30) as tax,pm.customer_amount as customeramount,pm.lco_commission as lcocommission,lcm.commission_value as sublcocommission,lcm.is_percentage as ispercentage,pm.reference_id as referenceid from  package_master pm, sublco_commission_master lcm where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.sublco_group_id=:sublcogroupid and pm.id=:packageid", resultSetMapping = "Mapping.Getsublco")
@SqlResultSetMapping(name = "Mapping.Getsublco", classes = {
		@ConstructorResult(targetClass = PackageInformation.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casproductid", type = String.class),
				@ColumnResult(name = "rate", type = BigDecimal.class),
				@ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "sublcocommission", type = double.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class),
				@ColumnResult(name = "referenceid", type = Integer.class), }) })


//@NamedNativeQuery(name = "PackageMaster.getPerDayAmount", query = "select pm.id as packageid,pm.product_name as productname,pm.cas_product_id as casproductid,if(lcm.is_percentage,((pm.customer_amount - (pm.customer_amount/100 * lcm.commission_value))/30),(pm.customer_amount-lcm.commission_value)/30) as msoamount,pm.type as producttype,round((pm.rate/30),2) as rate,round((pm.tax/30),2) as tax,(pm.customer_amount/30) as customeramount,(lcm.commission_value/30) as lcocommission,lcm.is_percentage as ispercentage,pm.reference_id as referenceid,:days as days from  package_master pm, lco_commission_master lcm where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=packid", resultSetMapping = "Mapping.getPerDayAmountdetails")
//@SqlResultSetMapping(name = "Mapping.getPerDayAmountdetails", classes = {
//		@ConstructorResult(targetClass = PackageInformation.class, columns = {
//				@ColumnResult(name = "packageid", type = Integer.class),
//				@ColumnResult(name = "productname", type = String.class),
//				@ColumnResult(name = "casproductid", type = Integer.class),
//				@ColumnResult(name = "msoamount", type = BigDecimal.class),
//				@ColumnResult(name = "producttype", type = Integer.class),
//				@ColumnResult(name = "rate", type = BigDecimal.class), @ColumnResult(name = "tax", type = Double.class),
//				@ColumnResult(name = "customeramount", type = BigDecimal.class),
//				@ColumnResult(name = "lcocommission", type = Double.class),
//				@ColumnResult(name = "ispercentage", type = Boolean.class),
//				@ColumnResult(name = "referenceid", type = Integer.class), }) })



@Entity
@Data
@NoArgsConstructor
@Table(name = "package_master")
public class PackageMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "product_name")
	private String productname;
	@Column(name = "reference_id")
	private int referenceid = 0;
	@Column(name = "rate")
	private BigDecimal rate = BigDecimal.ZERO;
	@Column(name = "is_delete")
	private boolean isdelete = false;
	@Column(name = "is_active")
	private boolean isactive = true;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "cas_type")
	private int castype = 0;
	@Column(name = "type")
	private int type = 0;
	@Column(name = "isdefault_package")
	private boolean isdefault_package = false;
	@Column(name = "cas_product_id")
	private int casproductid = 0;
	@Column(name = "tax")
	private double tax = 0.00;
	@Column(name = "lco_commission")
	private double lcocommission = 0.00;
	@Column(name = "extra1")
	private String extra1;
	@Column(name = "extra2")
	private String extra2;
	@Column(name = "extra3")
	private String extra3;
	@Column(name = "default_expiry_date")
	private String defaultexpirydate;
	@Column(name = "lco_discount")
	private BigDecimal lcodiscount = BigDecimal.ZERO;
	@Column(name = "mso_amount")
	private BigDecimal msoamount = BigDecimal.ZERO;
	@Column(name = "customer_amount")
	private BigDecimal customeramount = BigDecimal.ZERO;
	@Column(name = "lco_gst")
	private BigDecimal lcogst = BigDecimal.ZERO;
	@Column(name = "mso_gst")
	private BigDecimal msogst = BigDecimal.ZERO;
	@Column(name = "submso_commission")
	private BigDecimal submsocommission = BigDecimal.ZERO;
	@Column(name = "is_fta")
	private boolean isfta = false;
	@Column(name = "fcas_mso_amount")
	private double fcasmsoamount = 0.00;
	@Transient
	private String channellist;
	@Transient
	private int displayorder = 0;
	@Transient
	private double lcoamount = 0.00;
	@Transient
	private String broadcastername;
	@Transient
	private String statusdisplay;
	@Transient
	private String isdefaultdisplay;
	@Transient
	private String producttypename;
	@Transient
	private String casname;

	public PackageMaster(String productname, int referenceid, BigDecimal rate, boolean isactive, String createddate,
			int castype, int type, int casproductid, double tax, double lcocommission, BigDecimal customeramount,
			BigDecimal mso_amount) {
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

	public PackageMaster(String productname, int id, BigDecimal msoamount, double tax, BigDecimal rate,
			double lcocommission, int casproductid, int referenceid, int displayorder, BigDecimal customeramount,
			double lcoamount, int type, String ptype) {
		super();
		this.id = id;
		this.productname = productname;
		this.referenceid = referenceid;
		this.rate = rate;
		this.casproductid = casproductid;
		this.tax = tax;
		this.lcocommission = lcocommission;
		this.msoamount = msoamount;
		this.customeramount = customeramount;
		this.displayorder = displayorder;
		this.lcoamount = lcoamount;
		this.type = type;

	}

	public PackageMaster(int id, String productname, BigDecimal msoamount, int casproductid, BigDecimal customeramount,
			double tax, double lcoamount, double lcocommission, String channellist, int referenceid, int type,
			String broadcastername) {
		super();
		this.id = id;
		this.productname = productname;
		this.referenceid = referenceid;
		this.type = type;
		this.casproductid = casproductid;
		this.tax = tax;
		this.lcocommission = lcocommission;
		this.msoamount = msoamount;
		this.customeramount = customeramount;
		this.channellist = channellist;
		this.lcoamount = lcoamount;
		this.broadcastername = broadcastername;
	}

	public PackageMaster(int id, String productname, String casname, int referenceid, int casproductid,
			String producttypename, BigDecimal rate, BigDecimal customeramount, BigDecimal msoamount,
			double lcocommission, String createddate, String statusdisplay, String isdefaultdisplay, boolean isactive,
			boolean isdelete, double tax, int type, int castype

	) {
		super();
		this.id = id;
		this.productname = productname;
		this.referenceid = referenceid;
		this.rate = rate;
		this.isdelete = isdelete;
		this.isactive = isactive;
		this.createddate = createddate;
		this.castype = castype;
		this.type = type;
		this.casproductid = casproductid;
		this.tax = tax;
		this.lcocommission = lcocommission;
		this.msoamount = msoamount;
		this.customeramount = customeramount;
		this.statusdisplay = statusdisplay;
		this.isdefaultdisplay = isdefaultdisplay;
		this.producttypename = producttypename;
		this.casname = casname;
	}

}
