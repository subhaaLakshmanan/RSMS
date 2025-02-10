package com.ridsys.rsms.models;

import java.math.BigDecimal;
import java.math.BigInteger;

import com.ridsys.rsms.DTO.AllServiceDTO;
import com.ridsys.rsms.DTO.AsonDateActiveOrDeactiveSubscriptionDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageDate;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberPackageDTO;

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
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListReception", query = "SELECT DISTINCT(SP.smartcard) as smartcard,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no as mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SA.current_product_list AS packageid,GROUP_CONCAT(pk.product_name) AS productname,SA.boxid FROM smartcard_package AS SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id JOIN operator AS op ON SM.operator_id = op.Operator_ID JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype JOIN package_master AS pk ON FIND_IN_SET(pk.id, TRIM(both ',' from SA.current_product_list)) > 0 WHERE DATE(SP.expiry_date) BETWEEN :fromdate AND :todate GROUP BY SP.smartcard,op.operator_name,SM.customer_name,SM.area_id,SM.mobile_no,SM.address,SP.id,SP.expiry_date,SA.current_product_list,SA.boxid ORDER BY SP.expiry_date", resultSetMapping = "Mapping.GetSmartDetails")
@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListAll", query = "select distinct(SP.smartcard) as smartcard,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no as mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SA.current_product_list as packageid,GROUP_CONCAT(pk.product_name) AS productname,SA.boxid from smartcard_package as SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id JOIN operator AS op ON SM.operator_id = op.Operator_ID JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype JOIN package_master AS pk ON FIND_IN_SET(pk.id, TRIM(both ',' from SA.current_product_list)) > 0 WHERE DATE(SP.expiry_date) BETWEEN '2023-08-15' AND '2024-08-15' and cm.isactive=1 GROUP BY SP.smartcard,op.operator_name,SM.customer_name,SM.area_id,SM.mobile_no,SM.address,SP.id,SP.expiry_date,SA.current_product_list,SA.boxid ORDER BY SP.expiry_date", resultSetMapping = "Mapping.GetSmartDetails")
@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListByOperatorReception", query = "select distinct(SP.smartcard) as smartcard,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no as mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SA.current_product_list as packageid,GROUP_CONCAT(pk.product_name) AS productname,SA.boxid from smartcard_package as SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id JOIN operator AS op ON SM.operator_id = op.Operator_ID JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype JOIN package_master AS pk ON FIND_IN_SET(pk.id, TRIM(both ',' from SA.current_product_list)) > WHERE DATE(SP.expiry_date) BETWEEN :fromdate AND :todate and SM.operator_id=:opid GROUP BY SP.smartcard,op.operator_name,SM.customer_name,SM.area_id,SM.mobile_no,SM.address,SP.id,SP.expiry_date,SA.current_product_list,SA.boxid ORDER BY SP.expiry_date", resultSetMapping = "Mapping.GetSmartDetails")
@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListByOperatorAll", query = "select distinct(SP.smartcard) as smartcard,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no as mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SA.current_product_list as packageid,GROUP_CONCAT(pk.product_name) AS productname,SA.boxid from smartcard_package as SP  JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id JOIN operator AS op ON SM.operator_id = op.Operator_ID JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype JOIN package_master AS pk ON FIND_IN_SET(pk.id, TRIM(both ',' from SA.current_product_list)) > 0 WHERE DATE(SP.expiry_date) BETWEEN :fromdate AND :todate and SM.operator_id=:opid and cm.isactive=1 GROUP BY SP.smartcard,op.operator_name,SM.customer_name,SM.area_id,SM.mobile_no,SM.address,SP.id,SP.expiry_date,SA.current_product_list,SA.boxid ORDER BY SP.expiry_date", resultSetMapping = "Mapping.GetSmartDetails")
@SqlResultSetMapping(name = "Mapping.GetSmartDetails", classes = {
		@ConstructorResult(targetClass = SubscriberDetails.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "areaid", type = Integer.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "address", type = String.class), @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListReceptions", query = "SELECT DISTINCT(SP.smartcard),IF((SA.customer_no IS NULL OR SA.customer_no LIKE '%NULL%'), '-', SA.customer_no) AS customerno,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no AS mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SP.package_id AS packageid,PM.product_name as productname,SA.boxid,SA.dummy_area as dummyarea FROM smartcard_package AS SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id  JOIN package_master AS PM ON SP.package_id = PM.id JOIN operator AS op ON SM.operator_id = op.operator_id  JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype WHERE DATE(SP.expiry_date) BETWEEN :fromdate AND :todate ORDER BY SA.dummy_area, SA.customer_no", resultSetMapping = "Mapping.GetSmartcardDetails")
@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListAlls", query = "SELECT DISTINCT(SP.smartcard),IF((SA.customer_no IS NULL OR SA.customer_no LIKE '%NULL%'), '-', SA.customer_no) AS customerno,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no as mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SP.package_id as packageid,PM.product_name as productname,SA.boxid,SA.dummy_area  as dummyarea from smartcard_package as SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id  JOIN package_master AS PM ON SP.package_id = PM.id JOIN operator AS op ON SM.operator_id = op.operator_id  JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype WHERE DATE(SP.expiry_date) BETWEEN :fromdate AND :todate and cm.isactive=1 ORDER BY SA.dummy_area, SA.customer_no", resultSetMapping = "Mapping.GetSmartcardDetails")
@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListByOperatorReceptions", query = "SELECT DISTINCT(SP.smartcard),IF((SA.customer_no IS NULL OR SA.customer_no LIKE '%NULL%'), '-', SA.customer_no) AS customerno,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no  as mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SP.package_id as packageid,PM.product_name as productname,SA.boxid,SA.dummy_area as dummyarea from smartcard_package as SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id  JOIN package_master AS PM ON SP.package_id = PM.id JOIN operator AS op ON SM.operator_id = op.operator_id  JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype WHERE DATE(SP.expiry_date) BETWEEN :fromdate AND :todate and SM.operator_id=:opid ORDER BY SA.dummy_area, SA.customer_no", resultSetMapping = "Mapping.GetSmartcardDetails")
@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberListByOperatorAlls", query = " SELECT DISTINCT(SP.smartcard),IF((SA.customer_no IS NULL OR SA.customer_no LIKE '%NULL%'), '-', SA.customer_no) AS customerno,op.operator_name as operatorname,SM.customer_name as customername,SM.area_id as areaid,SM.mobile_no  as mobileno,SM.address,SP.id,SP.expiry_date as expirydate,SP.package_id as packageid,PM.product_name as productname,SA.boxid,SA.dummy_area as dummyarea from smartcard_package as SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN subscriber_mst AS SM ON SA.sub_id = SM.id  JOIN package_master AS PM ON SP.package_id = PM.id JOIN operator AS op ON SM.operator_id = op.operator_id  JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard JOIN cas_master AS cm ON cm.id = sal.castype WHERE DATE(SP.expiry_date) BETWEEN :fromdate AND :todate and SM.operator_id=:opid and cm.isactive=1 ORDER BY SA.dummy_area, SA.customer_no", resultSetMapping = "Mapping.GetSmartcardDetails")
@SqlResultSetMapping(name = "Mapping.GetSmartcardDetails", classes = {
		@ConstructorResult(targetClass = SubscriberDetails.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "customerno", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "areaid", type = Integer.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "address", type = String.class), @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "dummyarea", type = Integer.class)

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getExistingActivePackageId", query = "select package_id as packageid from smartcard_package where smartcard=:smartcard and expiry_date>now()", resultSetMapping = "Mapping.GetOldSmartcardDetails")
@SqlResultSetMapping(name = "Mapping.GetOldSmartcardDetails", classes = {
		@ConstructorResult(targetClass = SmartcardPackage.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getActiveProductList_OldRecord", query = "SELECT pm.id as packageid,sp.expiry_date as expirydate,pm.product_name as productname,pm.type,'BASE' AS producttype,pm.cas_product_id as casproductid FROM smartcard_package AS sp JOIN package_master AS pm ON pm.id = sp.package_id WHERE sp.smartcard = :smartcard AND pm.type = 1 AND pm.cas_type = :castype UNION SELECT pm.id,am.expiry_date,pm.product_name,pm.type, 'ADDON' AS p_type,pm.cas_product_id FROM addonpackage_mst AS am JOIN package_master AS pm ON pm.id = am.package_id WHERE  am.smartcard = :smartcard AND pm.type = 2 AND pm.cas_type = :castype  AND am.expiry_date > NOW() UNION SELECT pm.id,al.expiry_date,pm.product_name,pm.type,'ALACARTE' AS p_type,pm.cas_product_id FROM alacarte AS al JOIN package_master AS pm ON pm.reference_id = al.channel_id WHERE al.smartcard = :smartcard AND pm.type = 3 AND pm.cas_type = :castype AND al.expiry_date > NOW()", resultSetMapping = "Mapping.GetActiveProductList")
@SqlResultSetMapping(name = "Mapping.GetActiveProductList", classes = {
		@ConstructorResult(targetClass = SmartcardPackageDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "producttype", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class)

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getSmartcardPackDate", query = "SELECT smartcard,:logdate AS logdate,DATE(:logdate) AS updateddate,DATE(new_expiry_date) AS expirydate,MONTH(:logdate) AS monthup,YEAR(:logdate) AS yearup,DAY(:logdate) AS dayup,MONTH(new_expiry_date) AS monthexp,YEAR(new_expiry_date) AS yearexp,DAY(new_expiry_date) AS dayexp FROM smartcard_recharge WHERE  smartcard =:smartcard ORDER BY id DESC LIMIT 1", resultSetMapping = "Mapping.GetSmartcardPackDetails")
@NamedNativeQuery(name = "SmartcardPackage.getSmartcardPackDates", query = "select smartcard,log_date as logdate,date(log_date) as updateddate,date(new_expiry_date) as expirydate,month(log_date) as monthup,year(log_date) as yearup,day(log_date) as dayup,month(new_expiry_date) as monthexp,year(new_expiry_date) as yearexp,day(new_expiry_date) as dayexp from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", resultSetMapping = "Mapping.GetSmartcardPackDetails")
@SqlResultSetMapping(name = "Mapping.GetSmartcardPackDetails", classes = {
		@ConstructorResult(targetClass = PackageDate.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "monthup", type = Integer.class),
				@ColumnResult(name = "yearup", type = Integer.class),
				@ColumnResult(name = "dayup", type = Integer.class),
				@ColumnResult(name = "monthexp", type = Integer.class),
				@ColumnResult(name = "yearexp", type = Integer.class),
				@ColumnResult(name = "dayexp", type = Integer.class),

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getallactivepackdetails", query = "SELECT  sp.smartcard,pm.cas_product_id AS casproductid, sp.expiry_date as expirydate,pm.type as type, 'BASE' AS packagetype FROM smartcard_package AS sp JOIN package_master AS pm ON pm.id = sp.package_id WHERE sp.smartcard = :smartcard AND sp.expiry_date > NOW() AND pm.type = 1 AND pm.cas_type = :castype UNION ALL SELECT am.smartcard,pm.cas_product_id AS casproductid,  am.expiry_date as expirydate,pm.type, 'ADDON' AS packagetype FROM addonpackage_mst AS am JOIN package_master AS pm ON pm.id = am.package_id WHERE am.smartcard = :smartcard AND am.expiry_date > NOW() AND pm.type = 2 AND pm.cas_type = :castype UNION ALL SELECT al.smartcard,pm.cas_product_id AS casproductid,  al.expiry_date as expirydate,pm.type, 'ALACARTE' AS packagetype FROM alacarte AS al JOIN package_master AS pm ON al.channel_id = pm.reference_id WHERE al.smartcard = :smartcard AND al.expiry_date > NOW() AND pm.type = 3 AND pm.cas_type = :castype", resultSetMapping = "Mapping.getallactivepackdetails")
@SqlResultSetMapping(name = "Mapping.getallactivepackdetails", classes = {
		@ConstructorResult(targetClass = SmartcardPackage.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "packagetype", type = String.class),

		}) })
@NamedNativeQuery(name = "SmartcardPackage.getSubscriberCurrentPackageDetails", query = "SELECT pm.product_name as packagename,DATE_FORMAT(sp.expiry_date, '%d-%m-%Y %H:%i:%s') AS expirydate, DATE_FORMAT(sp.updated_date, '%d-%m-%Y %H:%i:%s') AS startdate FROM   smartcard_package sp JOIN package_master pm ON pm.id = sp.package_id WHERE  sp.smartcard = :smartcard", resultSetMapping = "Mapping.Mappinggetsubscriberpackagedetails")
@NamedNativeQuery(name = "SmartcardPackage.getSubscriberCurrentAddonPackageDetails", query = "SELECT pm.product_name as packagename,DATE_FORMAT(ad.expiry_date, '%d-%m-%Y %H:%i:%s') AS expirydate,DATE_FORMAT(ad.created_at, '%d-%m-%Y %H:%i:%s') AS startdate FROM package_master pm JOIN addonpackage_mst ad ON pm.id = ad.package_id WHERE  ad.smartcard = :smartcard AND ad.expiry_date >= CURDATE() ORDER BY pm.product_name ASC", resultSetMapping = "Mapping.Mappinggetsubscriberpackagedetails")
@NamedNativeQuery(name = "SmartcardPackage.getSubscriberCurrentAlacartePackageDetails", query = "SELECT  c.channel_name as packagename, DATE_FORMAT(a.expiry_date, '%d-%m-%Y %H:%i:%s') AS expirydate,DATE_FORMAT(a.created_at, '%d-%m-%Y %H:%i:%s') AS startdate FROM alacarte a JOIN channel c ON c.channel_id = a.channel_id WHERE a.smartcard = :smartcard  AND a.expiry_date >= CURDATE() ORDER BY c.channel_name ASC", resultSetMapping = "Mapping.Mappinggetsubscriberpackagedetails")
@SqlResultSetMapping(name = "Mapping.Mappinggetsubscriberpackagedetails", classes = {
		@ConstructorResult(targetClass = SubscriberPackageDTO.class, columns = {

				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "startdate", type = String.class)

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListActive", query = "SELECT sp.smartcard AS smartcard,op.operator_id as operatorid,sp.package_id as packageid  FROM smartcard_package AS sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard join operator op on sa.operator_id=op.operator_id WHERE sp.expiry_date > NOW()", resultSetMapping = "Mapping.getSmartcardList")
@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListDeactive", query = "SELECT sp.smartcard AS smartcard,op.operator_id as operatorid,sp.package_id as packageid  FROM smartcard_package AS sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard join operator op on sa.operator_id=op.operator_id  WHERE sp.expiry_date < NOW()", resultSetMapping = "Mapping.getSmartcardList")
@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListByOperatorIdActive", query = "select sp.smartcard as smartcard,:operatorid as operatorid,sp.package_id as packageid from smartcard_package as sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard where sa.operator_id=:operatorid and  sp.smartcard=sa.smartcard and sp.expiry_date>now()", resultSetMapping = "Mapping.getSmartcardList")
@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListByOperatorIdDeactive", query = "select sp.smartcard as smartcard,:operatorid as operatorid,sp.package_id as packageid from smartcard_package as sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard where sa.operator_id=:operatorid and  sp.smartcard=sa.smartcard and sp.expiry_date<now()", resultSetMapping = "Mapping.getSmartcardList")

@SqlResultSetMapping(name = "Mapping.getSmartcardList", classes = {
		@ConstructorResult(targetClass = SmartcardPackage.class, columns = {

				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name="packageid",type = Integer.class)

		}) })
@NamedNativeQuery(name = "SmartcardPackage.getSubscribtionBy7DaysReception", query = "SELECT DATE_ADD(:date, INTERVAL :days DAY) AS smartcard,coalesce(COUNT(sp.id),0) AS operatorid FROM smartcard_package sp JOIN smartcard_allocation sal ON sal.smartcard = sp.smartcard WHERE sp.expiry_date BETWEEN DATE_ADD(:date, INTERVAL :days DAY) AND DATE_ADD(:date, INTERVAL :enddays DAY)  order by smartcard asc", resultSetMapping = "Mapping.GetSubscriptiondetails")
@NamedNativeQuery(name = "SmartcardPackage.getSubscribtionBy7DaysAll", query = "SELECT DATE_ADD(:date, INTERVAL :days DAY) AS smartcard,coalesce(COUNT(sp.id),0) AS operatorid FROM smartcard_package sp JOIN smartcard_allocation sal ON sal.smartcard = sp.smartcard WHERE sal.castype != 8 AND sp.expiry_date BETWEEN DATE_ADD(:date, INTERVAL :days DAY) AND DATE_ADD(:date, INTERVAL :enddays DAY)  order by smartcard asc", resultSetMapping = "Mapping.GetSubscriptiondetails")
@SqlResultSetMapping(name = "Mapping.GetSubscriptiondetails", classes = {
		@ConstructorResult(targetClass = SmartcardPackage.class, columns = {

				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class)
				

		}) })


@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberDetailsByDatePackOperatorid", query = "SELECT DISTINCT SP.smartcard AS smartcard,CASE WHEN new_addon != '0' THEN 1 ELSE 0 END AS addoncount,CASE WHEN new_alacarte != '0' THEN 1 ELSE 0 END AS alacartecount,CM.cas_name AS casname,CM.id AS castype,SM.customer_name as customername,SA.boxid,SP.id as smartpackid, PM.product_name as productname,SM.address,SM.mobile_no as mobileno,SP.expiry_date as expirydate,SP.package_id as packageid,op.operator_id as operatorid,op.operator_name as operatorname,op.balance  FROM smartcard_package AS SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN package_master AS PM ON SP.package_id = PM.id JOIN subscriber_mst AS SM ON SA.sub_id = SM.id JOIN cas_master AS CM ON CM.id = SP.castype JOIN smartcard_recharge AS sr ON sr.smartcard = SP.smartcard JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard join  operator op on op.operator_id=SM.operator_id WHERE  SA.status = 1 AND SM.operator_id = :operatorid AND DATE(SP.expiry_date) >= :fromdate AND DATE(SP.expiry_date) <= :todate AND SA.suspend_status = 0 AND SA.smartcard NOT IN (SELECT smartcard FROM bulk_operation  WHERE status = 0 GROUP BY smartcard) AND sr.id IN (SELECT MAX(id) FROM smartcard_recharge GROUP BY smartcard) and op.Isactive='true' ORDER BY SP.expiry_date LIMIT 300", resultSetMapping = "Mapping.GetExpiryCardDetails")
@NamedNativeQuery(name = "SmartcardPackage.getExpirySubscriberDetailsByDatePackOperatoridAndOrderId", query = "SELECT DISTINCT SP.smartcard AS smartcard,CASE WHEN new_addon != '0' THEN 1 ELSE 0 END AS addoncount,CASE WHEN new_alacarte != '0' THEN 1 ELSE 0 END AS alacartecount,CM.cas_name AS casname,CM.id AS castype,SM.customer_name as customername,SA.boxid, SP.id as smartpackid, PM.product_name as productname,SM.address,SM.mobile_no as mobileno,SP.expiry_date as expirydate,SP.package_id as packageid,op.operator_id as operatorid,op.operator_name as operatorname,op.balance  FROM  smartcard_package AS SP JOIN subscriber_accounts AS SA ON SP.smartcard = SA.smartcard JOIN package_master AS PM ON SP.package_id = PM.id JOIN subscriber_mst AS SM ON SA.sub_id = SM.id JOIN cas_master AS CM ON CM.id = SP.castype JOIN smartcard_recharge AS sr ON sr.smartcard = SP.smartcard JOIN packages AS p ON p.order_id = PM.reference_id JOIN smartcard_allocation AS sal ON sal.smartcard = SA.smartcard join operator op on op.operator_id=SM.operator_id WHERE  SA.status = 1 AND SM.operator_id = :operatorid AND DATE(SP.expiry_date) >=:fromdate AND DATE(SP.expiry_date) <= :todate AND p.order_id = :orderid AND PM.type = 1 AND SA.suspend_status = 0  AND SA.smartcard NOT IN (SELECT smartcard FROM bulk_operation WHERE status = 0 GROUP BY smartcard) AND sr.id IN (SELECT MAX(id) FROM smartcard_recharge GROUP BY smartcard) and op.Isactive='true' ORDER BY SP.expiry_date LIMIT 300", resultSetMapping = "Mapping.GetExpiryCardDetails")
@SqlResultSetMapping(name = "Mapping.GetExpiryCardDetails", classes = {
		@ConstructorResult(targetClass = SubscriberDetails.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "addoncount", type = Integer.class),
				@ColumnResult(name = "alacartecount", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "smartpackid", type = Long.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name="operatorid",type = Integer.class),
				@ColumnResult(name="operatorname",type = String.class),
				@ColumnResult(name="balance",type =Double.class)

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getReceptionAllOperatorActiveSubscriberReport", query = "select sph.smartcard,sa.boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.package_id join subscriber_mst as sm on sm.id=sa.sub_id where  sph.created_date<=:date and sph.expiry_date>=:date and  pm.type=1 and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@NamedNativeQuery(name = "SmartcardPackage.getReceptionOperatorActiveSubscriberReport", query = "select sph.smartcard,sa.boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.package_id join subscriber_mst as sm on sm.id=sa.sub_id where  sph.created_date<=:date and sph.expiry_date>=:date and  pm.type=1 and sm.operator_id=:operatorid and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@NamedNativeQuery(name = "SmartcardPackage.getReceptionAllOperatorDectiveSubscriberReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.package_id join subscriber_mst as sm on sm.id=sa.sub_id where  sph.created_date<=:date and sph.expiry_date<:date and pm.type=1 and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@NamedNativeQuery(name = "SmartcardPackage.getReceptionOperatorDectiveSubscriberReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.package_id join subscriber_mst as sm on sm.id=sa.sub_id where  sph.created_date<=:date and sph.expiry_date<:date and pm.type=1 and sm.operator_id=:operatorid and sa.isblock_box=0;", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@NamedNativeQuery(name = "SmartcardPackage.getAllOperatorActiveSubscriberReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst sm on sm.id=sa.sub_id  where  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<=:date and sph.expiry_date>=:date  and pm.type=1 and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@NamedNativeQuery(name = "SmartcardPackage.getOperatorActiveSubscriberReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst sm on sm.id=sa.sub_id  where  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<=:date and sph.expiry_date>=:date  and pm.type=1 and sm.operator_id=:operatorid  and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@NamedNativeQuery(name = "SmartcardPackage.getAllOperatorDectiveSubscriberReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst as sm on sm.id=sa.sub_id where  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<:date and sph.expiry_date<:date and pm.type=1 and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@NamedNativeQuery(name = "SmartcardPackage.getOperatorDectiveSubscriberReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid from subscriber_package_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.new_package_id join subscriber_mst as sm on sm.id=sa.sub_id where  sph.id in(select max(id) from subscriber_package_history where created_date<=:date group by smartcard) and sph.created_date<:date and sph.expiry_date<:date and sm.operator_id=:operatorid and pm.type=1 and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsonDateActiveOrDeactiveReport")
@SqlResultSetMapping(name = "Mapping.GetAsonDateActiveOrDeactiveReport", classes = {
		@ConstructorResult(targetClass = AsonDateActiveOrDeactiveSubscriptionDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "orderid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class)

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getAllServiceReportByFromdateTodate", query = "SELECT log_date as logdate,intend_id AS smartcard,'Finger Print' AS activity,CONCAT( 'Type : ', CASE WHEN is_force = TRUE THEN 'Force FP' ELSE 'Normal FP'  END,  ' , font_color : ', CASE  WHEN font_color = '0,128,0' THEN 'Green'  WHEN font_color = '0,0,255' THEN 'Blue' WHEN font_color = '255,255,0' THEN 'Yellow' WHEN font_color = '255,105,180' THEN 'Pink' WHEN font_color = '0,0,0' THEN 'Black'  WHEN font_color = '255,0,0' THEN 'Red' ELSE 'White'  END, ' , BGColor : ',  CASE WHEN bg_color = '0,128,0' THEN 'Green' WHEN bg_color = '0,0,255' THEN 'Blue' WHEN bg_color = '255,255,0' THEN 'Yellow' WHEN bg_color = '255,105,180' THEN 'Pink' WHEN bg_color = '0,0,0' THEN 'Black' WHEN bg_color = '255,0,0' THEN 'Red' ELSE 'White' END, ' , font_size: ', font_size, ' , Position : ', CASE WHEN position = 1 THEN 'Top' WHEN position = 2 THEN 'Bottom'  WHEN position = 3 THEN 'Right'  WHEN position = 4 THEN 'Left' ELSE 'Centre'  END,  ' , Service Id : ', service_id) AS remarks FROM finger_print_log WHERE DATE(log_date) >= :fromdate AND DATE(log_date) <= :todate\n"
		+ "UNION \n"
		+ "SELECT created_date as logdate,intend_id as smartcard,'Scrolling' AS activity,CONCAT( 'Intend To : ', intend_to, ' , Type : ', CASE WHEN is_force = TRUE THEN 'Force Scrolling' ELSE 'Normal Scrolling'     END, ' , Message : ', scroll_msg, ' , Font Size : ', scroll_font_size, ' , font_color : ', CASE  WHEN scroll_color = '0,128,0' THEN 'Green'  WHEN scroll_color = '0,0,255' THEN 'Blue' WHEN scroll_color = '255,255,0' THEN 'Yellow' WHEN scroll_color = '255,105,180' THEN 'Pink' WHEN scroll_color = '0,0,0' THEN 'Black' WHEN scroll_color = '255,0,0' THEN 'Red' ELSE 'White' END, ' , BGColor : ', CASE          WHEN scroll_bg_color = '0,128,0' THEN 'Green' WHEN scroll_bg_color = '0,0,255' THEN 'Blue'  WHEN scroll_bg_color = '255,255,0' THEN 'Yellow' WHEN scroll_bg_color = '255,105,180' THEN 'Pink' WHEN scroll_bg_color = '0,0,0' THEN 'Black' WHEN scroll_bg_color = '255,0,0' THEN 'Red'  ELSE 'White'  END, ' , Position : ',  CASE  WHEN scroll_position = 1 THEN 'Top' ELSE 'Bottom'  END, ' , Repeat For : ', repeat_for) AS remarks FROM  scroll_version WHERE  DATE(created_date) >= :fromdate AND DATE(created_date) <= :todate\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate,intend_id as smartcard,'Mail' AS activity,CONCAT('Intend_to : ', intend_to, ' , Message : ', message) AS remarks FROM mail_log WHERE DATE(log_date) >= :fromdate AND DATE(log_date) <= :todate\n"
		+ "UNION \n"
		+ "SELECT sent_date as logdate,intend_id as smartcard,'OSD Message' AS activity,CONCAT('Intend_to : ', intend_to, ' , Type : ', CASE WHEN force_msg = TRUE THEN 'Force OSD' ELSE 'Normal OSD' END, ' ,Message : ', msg_content, ' , Repeat For : ', no_of_time, ' , Time Gap : ', time_gap, ' , Duration : ', duration) AS remarks FROM  message_log WHERE DATE(sent_date)>=:fromdate AND DATE(sent_date)<= :todate\n"
		+ "UNION \n"
		+ "SELECT  sph.created_date AS logdate,sph.smartcard,IF(DATE(sph.expiry_date) > DATE(sph.created_date), 'Base Added', 'Base Removed') AS activity,CONCAT('PRODUCT ID : ', pm.cas_product_id, ' PRODUCT NAME :', pm.product_name, ' Expiry Date:', sph.expiry_date) AS remarks FROM subscriber_package_history AS sph JOIN package_master AS pm ON pm.id = sph.new_package_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.created_date)>=:fromdate AND DATE(sph.created_date)<=:todate\n"
		+ "UNION \n"
		+ "SELECT sph.prev_date AS logdate,sph.smartcard,IF(DATE(sph.updated_date) > DATE(sph.prev_date), 'Addon Added', 'Addon Removed') AS activity,CONCAT('PRODUCT ID : ', pm.cas_product_id, ' PRODUCT NAME :', pm.product_name, ' Expiry Date :', sph.updated_date) AS remarks FROM subscriber_addonpackage_history AS sph JOIN package_master AS pm ON pm.id = sph.addon_new_package_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.prev_date) >= :fromdate AND DATE(sph.prev_date) <= :todate\n"
		+ "UNION \n"
		+ "SELECT sph.log_date AS logdate,sph.smartcard,IF(DATE(sph.expiry_date) > DATE(sph.log_date), 'Alacarte Added', 'Alacarte Removed') AS activity,CONCAT('PRODUCT ID : ', pm.product_id, ' PRODUCT NAME :', pm.channel_name, ' Expiry Date:', sph.expiry_date) AS remarks FROM alacarte_history AS sph JOIN channel AS pm ON pm.channel_id = sph.new_product_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.log_date) >= :fromdate AND DATE(sph.log_date) <= :todate\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate, smartcard,'BOX ACTIVATION' AS activity, '-' AS remarks FROM  activation_log WHERE  DATE(log_date) >= :fromdate AND DATE(log_date) <= :todate\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate,smartcard,'BOX DEACTIVATION' AS activity,'-' AS remarks FROM  deactivation_log WHERE  DATE(log_date) >= :fromdate AND DATE(log_date) <= :todate\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate, smartcard,'Block' AS activity,remarks1 as remarks FROM  block_history WHERE DATE(log_date) >= :fromdate AND DATE(log_date) <= :todate ORDER BY logdate", resultSetMapping = "Mapping.GetAllServiceReport")
//@NamedNativeQuery(name = "SmartcardPackage.getAllServiceReportBySmartcardFromdateAndTodate", query = "SELECT log_date as logdate,intend_id AS smartcard,'Finger Print' AS activity,coalesce(CONCAT('Type : ', CASE WHEN is_force = TRUE THEN 'Force FP' ELSE 'Normal FP'  END,  ' , font_color : ', CASE  WHEN font_color = '0,128,0' THEN 'Green'  WHEN font_color = '0,0,255' THEN 'Blue' WHEN font_color = '255,255,0' THEN 'Yellow' WHEN font_color = '255,105,180' THEN 'Pink' WHEN font_color = '0,0,0' THEN 'Black'  WHEN font_color = '255,0,0' THEN 'Red' ELSE 'White'  END, ' , BGColor : ',  CASE WHEN bg_color = '0,128,0' THEN 'Green' WHEN bg_color = '0,0,255' THEN 'Blue' WHEN bg_color = '255,255,0' THEN 'Yellow' WHEN bg_color = '255,105,180' THEN 'Pink' WHEN bg_color = '0,0,0' THEN 'Black' WHEN bg_color = '255,0,0' THEN 'Red' ELSE 'White' END, ' , font_size: ', font_size, ' , Position : ', CASE WHEN position = 1 THEN 'Top' WHEN position = 2 THEN 'Bottom'  WHEN position = 3 THEN 'Right'  WHEN position = 4 THEN 'Left' ELSE 'Centre'  END,  ' , Service Id : ', service_id),'-') AS remarks FROM finger_print_log WHERE DATE(log_date) >= :fromdate AND DATE(log_date) <=  :todate and intend_id=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT created_date as logdate,intend_id as smartcard,'Scrolling' AS activity,coalesce(CONCAT('Intend To : ', intend_to, ' , Type : ', CASE WHEN is_force = TRUE THEN 'Force Scrolling' ELSE 'Normal Scrolling'     END, ' , Message : ', scroll_msg, ' , Font Size : ', scroll_font_size, ' , font_color : ', CASE  WHEN scroll_color = '0,128,0' THEN 'Green'  WHEN scroll_color = '0,0,255' THEN 'Blue' WHEN scroll_color = '255,255,0' THEN 'Yellow' WHEN scroll_color = '255,105,180' THEN 'Pink' WHEN scroll_color = '0,0,0' THEN 'Black' WHEN scroll_color = '255,0,0' THEN 'Red' ELSE 'White' END, ' , BGColor : ', CASE          WHEN scroll_bg_color = '0,128,0' THEN 'Green' WHEN scroll_bg_color = '0,0,255' THEN 'Blue'  WHEN scroll_bg_color = '255,255,0' THEN 'Yellow' WHEN scroll_bg_color = '255,105,180' THEN 'Pink' WHEN scroll_bg_color = '0,0,0' THEN 'Black' WHEN scroll_bg_color = '255,0,0' THEN 'Red'  ELSE 'White'  END, ' , Position : ',  CASE  WHEN scroll_position = 1 THEN 'Top' ELSE 'Bottom'  END, ' , Repeat For : ', repeat_for),'-') AS remarks FROM  scroll_version WHERE  DATE(created_date) >=  :fromdate AND DATE(created_date) <=  :todate and intend_id=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT log_date as logdate,intend_id as smartcard,'Mail' AS activity,coalesce(CONCAT('Intend_to : ', intend_to, ' , Message : ', message),'-') AS remarks FROM mail_log WHERE DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and intend_id=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT sent_date as logdate,intend_id as smartcard,'OSD Message' AS activity,coalesce(CONCAT('Intend_to : ', intend_to, ' , Type : ', CASE WHEN force_msg = TRUE THEN 'Force OSD' ELSE 'Normal OSD' END, ' ,Message : ', msg_content, ' , Repeat For : ', no_of_time, ' , Time Gap : ', time_gap, ' , Duration : ', duration),'-') AS remarks FROM  message_log WHERE DATE(sent_date) >=  :fromdate AND DATE(sent_date) <=  :todate and intend_id=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT  sph.created_date AS logdate,sph.smartcard,IF(DATE(sph.expiry_date) > DATE(sph.created_date), 'Base Added', 'Base Removed') AS activity,coalesce(CONCAT('PRODUCT ID : ', pm.cas_product_id, ' PRODUCT NAME :', pm.product_name, ' Expiry Date:', sph.expiry_date),'-') AS remarks FROM subscriber_package_history AS sph JOIN package_master AS pm ON pm.id = sph.new_package_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.created_date) >=  :fromdate AND DATE(sph.created_date) <=  :todate and sph.smartcard=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT sph.prev_date AS logdate,sph.smartcard,IF(DATE(sph.updated_date) > DATE(sph.prev_date), 'Addon Added', 'Addon Removed') AS activity,coalesce(CONCAT('PRODUCT ID : ', pm.cas_product_id, ' PRODUCT NAME :', pm.product_name, ' Expiry Date :', sph.updated_date),'-') AS remarks FROM subscriber_addonpackage_history AS sph JOIN package_master AS pm ON pm.id = sph.addon_new_package_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.prev_date) >=  :fromdate AND DATE(sph.prev_date) <=  :todate and sph.smartcard=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT sph.log_date AS logdate,sph.smartcard,IF(DATE(sph.expiry_date) > DATE(sph.log_date), 'Alacarte Added', 'Alacarte Removed') AS activity,coalesce(CONCAT('PRODUCT ID : ', pm.product_id, ' PRODUCT NAME :', pm.channel_name, ' Expiry Date:', sph.expiry_date),'-') AS remarks FROM alacarte_history AS sph JOIN channel AS pm ON pm.channel_id = sph.new_product_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.log_date) >=  :fromdate AND DATE(sph.log_date) <=  :todate and sph.smartcard=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT log_date as logdate, smartcard,'BOX ACTIVATION' AS activity, '-' AS remarks FROM  activation_log WHERE  DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and smartcard=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT log_date as logdate,smartcard,'BOX DEACTIVATION' AS activity,'-' AS remarks FROM  deactivation_log WHERE  DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and smartcard=:smartcard\n"
//		+ "UNION \n"
//		+ "SELECT log_date as logdate, smartcard,'Block' AS activity,remarks1 as remarks FROM  block_history WHERE DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and smartcard=:smartcard ORDER BY logdate", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")

@NamedNativeQuery(name = "SmartcardPackage.getAllServiceReportBySmartcardFromdateAndTodate", query = "SELECT log_date as logdate,intend_id AS smartcard,'Finger Print' AS activity,coalesce(CONCAT('Type : ', CASE WHEN is_force = TRUE THEN 'Force FP' ELSE 'Normal FP'  END,  ' , font_color : ', CASE  WHEN font_color = '0,128,0' THEN 'Green'  WHEN font_color = '0,0,255' THEN 'Blue' WHEN font_color = '255,255,0' THEN 'Yellow' WHEN font_color = '255,105,180' THEN 'Pink' WHEN font_color = '0,0,0' THEN 'Black'  WHEN font_color = '255,0,0' THEN 'Red' ELSE 'White'  END, ' , BGColor : ',  CASE WHEN bg_color = '0,128,0' THEN 'Green' WHEN bg_color = '0,0,255' THEN 'Blue' WHEN bg_color = '255,255,0' THEN 'Yellow' WHEN bg_color = '255,105,180' THEN 'Pink' WHEN bg_color = '0,0,0' THEN 'Black' WHEN bg_color = '255,0,0' THEN 'Red' ELSE 'White' END, ' , font_size: ', font_size, ' , Position : ', CASE WHEN position = 1 THEN 'Top' WHEN position = 2 THEN 'Bottom'  WHEN position = 3 THEN 'Right'  WHEN position = 4 THEN 'Left' ELSE 'Centre'  END,  ' , Service Id : ', service_id),'-') AS remarks FROM finger_print_log WHERE DATE(log_date) >= :fromdate AND DATE(log_date) <=  :todate and intend_id=:smartcard\n"
		+ "UNION \n"
		+ "SELECT created_date as logdate,intend_id as smartcard,'Scrolling' AS activity,coalesce(CONCAT('Intend To : ', intend_to, ' , Type : ', CASE WHEN is_force = TRUE THEN 'Force Scrolling' ELSE 'Normal Scrolling'     END, ' , Message : ', scroll_msg, ' , Font Size : ', scroll_font_size, ' , font_color : ', CASE  WHEN scroll_color = '0,128,0' THEN 'Green'  WHEN scroll_color = '0,0,255' THEN 'Blue' WHEN scroll_color = '255,255,0' THEN 'Yellow' WHEN scroll_color = '255,105,180' THEN 'Pink' WHEN scroll_color = '0,0,0' THEN 'Black' WHEN scroll_color = '255,0,0' THEN 'Red' ELSE 'White' END, ' , BGColor : ', CASE          WHEN scroll_bg_color = '0,128,0' THEN 'Green' WHEN scroll_bg_color = '0,0,255' THEN 'Blue'  WHEN scroll_bg_color = '255,255,0' THEN 'Yellow' WHEN scroll_bg_color = '255,105,180' THEN 'Pink' WHEN scroll_bg_color = '0,0,0' THEN 'Black' WHEN scroll_bg_color = '255,0,0' THEN 'Red'  ELSE 'White'  END, ' , Position : ',  CASE  WHEN scroll_position = 1 THEN 'Top' ELSE 'Bottom'  END, ' , Repeat For : ', repeat_for),'-') AS remarks FROM  scroll_version WHERE  DATE(created_date) >=  :fromdate AND DATE(created_date) <=  :todate and intend_id=:smartcard\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate,intend_id as smartcard,'Mail' AS activity,coalesce(CONCAT('Intend_to : ', intend_to, ' , Message : ', message),'-') AS remarks FROM mail_log WHERE DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and intend_id=:smartcard\n"
		+ "UNION \n"
		+ "SELECT sent_date as logdate,intend_id as smartcard,'OSD Message' AS activity,coalesce(CONCAT('Intend_to : ', intend_to, ' , Type : ', CASE WHEN force_msg = TRUE THEN 'Force OSD' ELSE 'Normal OSD' END, ' ,Message : ', msg_content, ' , Repeat For : ', no_of_time, ' , Time Gap : ', time_gap, ' , Duration : ', duration),'-') AS remarks FROM  message_log WHERE DATE(sent_date) >=  :fromdate AND DATE(sent_date) <=  :todate and intend_id=:smartcard\n"
		+ "UNION \n"
		+ "SELECT  sph.created_date AS logdate,sph.smartcard,IF(DATE(sph.expiry_date) > DATE(sph.created_date), 'Base Added', 'Base Removed') AS activity,coalesce(CONCAT('PRODUCT ID : ', pm.cas_product_id, ' PRODUCT NAME :', pm.product_name, ' Expiry Date:', sph.expiry_date),'-') AS remarks FROM subscriber_package_history AS sph JOIN package_master AS pm ON pm.id = sph.new_package_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.created_date) >=  :fromdate AND DATE(sph.created_date) <=  :todate and sph.smartcard=:smartcard\n"
		+ "UNION \n"
		+ "SELECT sph.prev_date AS logdate,sph.smartcard,IF(DATE(sph.updated_date) > DATE(sph.prev_date), 'Addon Added', 'Addon Removed') AS activity,coalesce(CONCAT('PRODUCT ID : ', pm.cas_product_id, ' PRODUCT NAME :', pm.product_name, ' Expiry Date :', sph.updated_date),'-') AS remarks FROM subscriber_addonpackage_history AS sph JOIN package_master AS pm ON pm.id = sph.addon_new_package_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.prev_date) >=  :fromdate AND DATE(sph.prev_date) <=  :todate and sph.smartcard=:smartcard\n"
		+ "UNION \n"
		+ "SELECT sph.log_date AS logdate,sph.smartcard,IF(DATE(sph.expiry_date) > DATE(sph.log_date), 'Alacarte Added', 'Alacarte Removed') AS activity,coalesce(CONCAT('PRODUCT ID : ', pm.product_id, ' PRODUCT NAME :', pm.channel_name, ' Expiry Date:', sph.expiry_date),'-') AS remarks FROM alacarte_history AS sph JOIN channel AS pm ON pm.channel_id = sph.new_product_id JOIN smartcard_allocation AS sal ON sal.smartcard = sph.smartcard JOIN cas_master AS cm ON cm.id = sal.castype AND cm.isactive = 1 WHERE  DATE(sph.log_date) >=  :fromdate AND DATE(sph.log_date) <=  :todate and sph.smartcard=:smartcard\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate, smartcard,'BOX ACTIVATION' AS activity, '-' AS remarks FROM  activation_log WHERE  DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and smartcard=:smartcard\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate,smartcard,'BOX DEACTIVATION' AS activity,'-' AS remarks FROM  deactivation_log WHERE  DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and smartcard=:smartcard\n"
		+ "UNION \n"
		+ "SELECT log_date as logdate, smartcard,'Block' AS activity,remarks1 as remarks FROM  block_history WHERE DATE(log_date) >=  :fromdate AND DATE(log_date) <=  :todate and smartcard=:smartcard ORDER BY logdate", resultSetMapping = "Mapping.GetAllServiceReport")

@SqlResultSetMapping(name = "Mapping.GetAllServiceReport", classes = {
		@ConstructorResult(targetClass = AllServiceDTO.class, columns = {
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "activity", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
			
		}) })


@NamedNativeQuery(name = "SmartcardPackage.getCurrentPackages", query = "select id as packageid,product_name as productname,cas_product_id as casproductid,customer_amount as customeramount,mso_amount as lcoamount,reference_id as referenceid,type,case when (type=1) then 'BASE' else  (case when (type=2) then 'ADDON' else 'ALACARTE ' end )  end as producttype  from package_master where id in(:productlist) order by cas_product_id,type", resultSetMapping = "Mapping.getCurrentPackage")
@SqlResultSetMapping(name = "Mapping.getCurrentPackage", classes = {
		@ConstructorResult(targetClass = SmartcardPackageDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class),
				@ColumnResult(name = "lcoamount", type = BigDecimal.class),
				@ColumnResult(name = "referenceid", type = Integer.class),
				@ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "producttype", type = String.class)
		}) })




@Entity
@Data
@NoArgsConstructor
@Table(name = "smartcard_package")
public class SmartcardPackage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private BigInteger id;
	private String smartcard;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "updated_date")
	private String updateddate;
	private boolean isactive = true;
	@Column(name = "package_id")
	private int packageid = 0;
	@Column(name = "expiry_date")
	private String expirydate;
	private int castype = 0;
	@Column(name = "is_recuring")
	private boolean isrecuring = false;
	@Column(name = "transaction_id")
	private String transactionid;
	@Transient
	private int casproductid;
	@Transient
	private int type;
	@Transient
	private String packagetype;
	@Transient
	private int operatorid;

	public SmartcardPackage(String smartcard, boolean isactive, int packageid, String expirydate, int castype,
			boolean isrecuring, String createddate) {
		super();
		this.smartcard = smartcard;
		this.createddate = createddate;
		this.isactive = isactive;
		this.packageid = packageid;
		this.expirydate = expirydate;
		this.castype = castype;
		this.isrecuring = isrecuring;
	}

	public SmartcardPackage(int packageid) {
		super();
		this.packageid = packageid;
	}

	public SmartcardPackage(String smartcard, int casproductid, String expirydate, int type, String packagetype) {
		super();
		this.smartcard = smartcard;
		this.casproductid = casproductid;
		this.expirydate = expirydate;
		this.type = type;
		this.packagetype = packagetype;
	}

	public SmartcardPackage(String smartcard, int operatorid,int packageid) {
		super();
		this.smartcard = smartcard;
		this.operatorid = operatorid;
		this.packageid=packageid;
		}
	public SmartcardPackage(String smartcard, int operatorid) {
		super();
		this.smartcard = smartcard;
		this.operatorid = operatorid;
	
		}
}
