package com.ridsys.rsms.models;

import java.math.BigInteger;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;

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
	@Column(name = "updateddate")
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

}
