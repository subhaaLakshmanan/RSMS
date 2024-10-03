package com.ridsys.rsms.models;

import java.math.BigInteger;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageDate;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberPackageDTO;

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

@NamedNativeQuery(name = "SmartcardPackage.getSmartcardPackDate", query = "SELECT smartcard,:logdate AS logdate,DATE(:logdate) AS updateddate,DATE(new_expiry_date) AS expirydate,MONTH(:logdate) AS monthup,YEAR(:log_date) AS yearup,DAY(:logdate) AS dayup,MONTH(new_expiry_date) AS monthexp,YEAR(new_expiry_date) AS yearexp,DAY(new_expiry_date) AS dayexp FROM smartcard_recharge WHERE  smartcard =:smartcard ORDER BY id DESC LIMIT 1", resultSetMapping = "Mapping.GetSmartcardPackDetails")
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

@NamedNativeQuery(name="SmartcardPackage.getallactivepackdetails",query = "SELECT pm.cas_product_id AS casproductid, sp.smartcard, sp.expiry_date as expirydate,pm.type as type, 'BASE' AS packagetype FROM smartcard_package AS sp JOIN package_master AS pm ON pm.id = sp.package_id WHERE sp.smartcard = :smartcard AND sp.expiry_date > NOW() AND pm.type = 1 AND pm.cas_type = :castype UNION ALL SELECT pm.cas_product_id AS casproductid, am.smartcard, am.expiry_date as expirydate,pm.type, 'ADDON' AS packagetype FROM addonpackage_mst AS am JOIN package_master AS pm ON pm.id = am.package_id WHERE am.smartcard = :smartcard AND am.expiry_date > NOW() AND pm.type = 2 AND pm.cas_type = :castype UNION ALL SELECT pm.cas_product_id AS casproductid, al.smartcard, al.expiry_date as expirydate,pm.type, 'ALACARTE' AS packagetype FROM alacarte AS al JOIN package_master AS pm ON al.channel_id = pm.reference_id WHERE al.smartcard = :smartcard AND al.expiry_date > NOW() AND pm.type = 3 AND pm.cas_type = :castype",resultSetMapping = "Mapping.getallactivepackdetails")
@NamedNativeQuery(name="SmartcardPackage.remove_listbysmartcard",query = "SELECT pm.cas_product_id AS casproductid, sp.smartcard, sp.expiry_date as expirydate,pm.type as type, 'BASE' AS packagetype FROM smartcard_package AS sp JOIN package_master AS pm ON pm.id = sp.package_id WHERE sp.smartcard = :smartcard AND sp.expiry_date > NOW() AND pm.type = 1 AND pm.cas_type = :castype UNION ALL SELECT pm.cas_product_id AS package_id, am.smartcard, am.expiry_date,pm.type, 'ADDON' AS package_type FROM addonpackage_mst AS am JOIN package_master AS pm ON pm.id = am.package_id WHERE am.smartcard = :smartcard AND am.expiry_date > NOW() AND pm.type = 2 AND pm.cas_type = :castype UNION ALL SELECT pm.cas_product_id AS channel_id, al.smartcard, al.expiry_date,pm.type, 'ALACARTE' AS package_type FROM alacarte AS al JOIN package_master AS pm ON al.channel_id = pm.reference_id WHERE al.smartcard = :smartcard AND al.expiry_date > NOW() AND pm.type = 3 AND pm.cas_type = :castype",resultSetMapping = "Mapping.getallactivepackdetails")
@SqlResultSetMapping(name = "Mapping.getallactivepackdetails",classes = {
		@ConstructorResult(targetClass = SmartcardPackage.class,columns = {
				@ColumnResult(name="smartcard",type=String.class),
				@ColumnResult(name="casproductid",type=Integer.class),
				@ColumnResult(name="expirydate",type=String.class),
				@ColumnResult(name="type",type=Integer.class),
				@ColumnResult(name="packagetype",type=String.class),
				
				
								
		})
})
@NamedNativeQuery(name = "SmartcardPackage.getSubscriberCurrentPackageDetails", query = "SELECT pm.product_name as packagename,DATE_FORMAT(sp.expiry_date, '%d-%m-%Y %H:%i:%s') AS expirydate, DATE_FORMAT(sp.updated_date, '%d-%m-%Y %H:%i:%s') AS startdate FROM   smartcard_package sp JOIN package_master pm ON pm.id = sp.package_id WHERE  sp.smartcard = :smartcard", resultSetMapping = "Mapping.Mappinggetsubscriberpackagedetails")
@NamedNativeQuery(name = "SmartcardPackage.getSubscriberCurrentAddonPackageDetails", query = "SELECT pm.product_name as packagename,DATE_FORMAT(ad.expiry_date, '%d-%m-%Y %H:%i:%s') AS expirydate,DATE_FORMAT(ad.created_at, '%d-%m-%Y %H:%i:%s') AS startdate FROM package_master pm JOIN addonpackage_mst ad ON pm.id = ad.package_id WHERE  ad.smartcard = :smartcard AND ad.expiry_date >= CURDATE() ORDER BY pm.product_name ASC", resultSetMapping = "Mapping.Mappinggetsubscriberpackagedetails")
@NamedNativeQuery(name = "SmartcardPackage.getSubscriberCurrentAlacartePackageDetails", query = "SELECT  c.channel_name as packagename, DATE_FORMAT(a.expiry_date, '%d-%m-%Y %H:%i:%s') AS expirydate,DATE_FORMAT(a.created_at, '%d-%m-%Y %H:%i:%s') AS startdate FROM alacarte a JOIN channel c ON c.channel_id = a.channel_id WHERE a.smartcard = :smartcard  AND a.expiry_date >= CURDATE() ORDER BY c.channel_name ASC", resultSetMapping = "Mapping.Mappinggetsubscriberpackagedetails")
@SqlResultSetMapping(name = "Mapping.Mappinggetsubscriberpackagedetails", classes = {
		@ConstructorResult(targetClass = SubscriberPackageDTO.class, columns = {
				
				@ColumnResult(name="packagename",type = String.class),
				@ColumnResult(name="expirydate",type = String.class),
				@ColumnResult(name="startdate",type = String.class)

		}) })

@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListActive", query = "SELECT sp.smartcard AS smartcard,op.operator_id as operatorid  FROM smartcard_package AS sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard join operator op on sp.operator_id=op.operator_id WHERE sp.expiry_date > NOW()", resultSetMapping = "Mapping.getSmartcardList")
@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListDeactive", query = "SELECT sp.smartcard AS smartcard,op.operator_id as operatorid  FROM smartcard_package AS sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard join operator op on sp.operator_id=op.operator_id  WHERE sp.expiry_date < NOW()", resultSetMapping = "Mapping.getSmartcardList")
@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListByOperatorIdActive", query = "select sp.smartcard as smartcard,:operatorid as operatorid from smartcard_package as sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard where sa.operator_id=:operatorid and  sp.smartcard=sa.smartcard and sp.expiry_date>now()", resultSetMapping = "Mapping.getSmartcardList")
@NamedNativeQuery(name = "SmartcardPackage.getSmartcardListByOperatorIdDeactive", query = "select sp.smartcard as smartcard,:operatorid as operatorid from smartcard_package as sp JOIN smartcard_allocation AS sa ON sp.smartcard = sa.smartcard where sa.operator_id=:operatorid and  sp.smartcard=sa.smartcard and sp.expiry_date<now()", resultSetMapping = "Mapping.getSmartcardList")
@SqlResultSetMapping(name = "Mapping.getSmartcardList", classes = {
		@ConstructorResult(targetClass = SmartcardPackage.class, columns = {
				
				@ColumnResult(name="smartcard",type = String.class),
				@ColumnResult(name="operatorid",type = Integer.class)
				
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
	private boolean isactive;
	@Column(name = "package_id")
	private int packageid;
	@Column(name = "expiry_date")
	private String expirydate;
	private int castype;
	@Column(name = "is_recuring")
	private boolean isrecuring;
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
	public SmartcardPackage(String smartcard, int casproductid,String expirydate,
			int type,String packagetype) {
		super();
		this.smartcard = smartcard;
		this.casproductid = casproductid;
		this.expirydate = expirydate;
		this.type = type;
		this.packagetype = packagetype;
	}

	public SmartcardPackage(String smartcard,int operatorid) {
		super();
		this.smartcard = smartcard;
		this.operatorid=operatorid;
	}
	
}
