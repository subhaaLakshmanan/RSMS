package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SmartDTO;
import com.ridsys.rsms.DTO.SmartcardDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;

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
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "SubscriberAccounts.getBySmartcard", query = "select id,coalesce(customerid,0) as customerid,smartcard,boxid,status,case when status=1 then 'Active' when status=0 then 'New' when status=2 and isblock_box then 'Blocked' else 'Deactive' end as statusdisplay,created_date as createddate,activation_date as activationdate,deactivation_date as deactivationdate,reactivation_date as reactivationdate,isactive,sub_id as subid,castype,isblock_box as isblockbox,coalesce(pin,'0',pin) as pin,if(status=1,0,1) as boxstate,suspend_status as suspendstatus,if(suspend_status,1,0) as suspendstate,updated_date as updateddate,coalesce(bill_balance,0) as billbalance,androidid from subscriber_accounts where smartcard=:smartcard", resultSetMapping = "Mapping.GetSubId")
@NamedNativeQuery(name = "SubscriberAccounts.getByBoxid", query = " select id,coalesce(customerid,0) as customerid,smartcard,boxid,status,case when status=1 then 'Active' when status=0 then 'New' when status=2 and isblock_box then 'Blocked' else 'Deactive' end as statusdisplay,created_date as createddate,activation_date as activationdate,deactivation_date as deactivationdate,reactivation_date as reactivationdate,isactive,sub_id as subid,castype,isblock_box as isblockbox,coalesce(pin,'0',pin) as pin,if(status=1,0,1) as boxstate,suspend_status as suspendstatus,if(suspend_status,1,0) as suspendstate,updated_date as updateddate,coalesce(bill_balance,0) as billbalance,androidid from subscriber_accounts where boxid=:boxid", resultSetMapping = "Mapping.GetSubId")
@SqlResultSetMapping(name = "Mapping.GetSubId", classes = {
		@ConstructorResult(targetClass = SubscriberAccounts.class, columns = {
				@ColumnResult(name = "id", type = Long.class), @ColumnResult(name = "customerid", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "status", type = Integer.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "activationdate", type = String.class),
				@ColumnResult(name = "deactivationdate", type = String.class),
				@ColumnResult(name = "reactivationdate", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "isblockbox", type = Boolean.class),
				@ColumnResult(name = "pin", type = String.class),
				@ColumnResult(name = "boxstate", type = Integer.class),
				@ColumnResult(name = "suspendstatus", type = Boolean.class),
				@ColumnResult(name = "suspendstate", type = Integer.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "billbalance", type = BigDecimal.class),
				@ColumnResult(name = "androidid", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberAccounts.getCardDetailNewStatus", query = "select B.operator_id as opid,A.sub_id as subid,ucase(B.customer_name) as cusname,A.castype as castype,ucase(O.contact_number1) as lcocontact,O.operator_name as opname,B.address as address,A.status as status,B.mobile_no as mobile,A.smartcard as smartcard,A.boxid  as boxid,O.lco_group_id as lcogroupid,A.bill_balance as billbalance,0 as packageId,A.created_date as updatedDate,A.created_date as expiryDate,A.isblock_box as isBlockBox,E.cas_name as casName,A.customer_no as customerno,COALESCE(NULLIF(customerid, ''), '0') AS customerid  from cas_master as E,subscriber_accounts as  A,subscriber_mst as B,operator as O where A.isblock_box=false and B.id=A.sub_id and A.smartcard=:smartcard and A.castype=E.id and B.operator_id=O.operator_id", resultSetMapping = "Mapping.SubscriberAccountsDTO")
@NamedNativeQuery(name = "SubscriberAccounts.getCardDetailStatus", query = "select B.operator_id as opid,A.sub_id as subid,ucase(B.customer_name) as cusname,A.castype as castype,ucase(O.contact_number1) as lcocontact,O.operator_name as opname,B.address as address,A.status as status,B.mobile_no as mobile,A.smartcard as smartcard,A.boxid,O.lco_group_id as lcogroupid,A.bill_balance as billbalance,sp.package_id as packageId,if(sp.updated_date is null,sp.created_date,sp.updated_date) as updatedDate,sp.expiry_date as expiryDate,A.isblock_box as isBlockBox,E.cas_name as casName,A.customer_no as customerno,COALESCE(NULLIF(customerid, ''), '0') AS customerid  from cas_master as E,subscriber_accounts as  A,subscriber_mst as B,operator as O,smartcard_package as sp  where B.id=A.sub_id and A.smartcard=:smartcard  and A.castype=E.id and B.operator_id=O.operator_id and sp.smartcard=A.smartcard", resultSetMapping = "Mapping.SubscriberAccountsDTO")
@SqlResultSetMapping(name = "Mapping.SubscriberAccountsDTO", classes = {
		@ConstructorResult(targetClass = SubscriberAccountsDTO.class, columns = {
				@ColumnResult(name = "opid", type = Integer.class), @ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "cusname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "lcocontact", type = String.class),
				@ColumnResult(name = "opname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "status", type = Integer.class),
				@ColumnResult(name = "mobile", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "billbalance", type = double.class),
				@ColumnResult(name = "packageId", type = Integer.class), // Specific to one query
				@ColumnResult(name = "updatedDate", type = String.class), // Specific to one query
				@ColumnResult(name = "expiryDate", type = String.class), // Specific to one query
				@ColumnResult(name = "isBlockBox", type = boolean.class), // Specific to one query
				@ColumnResult(name = "casName", type = String.class), // Specific to one query
				@ColumnResult(name = "customerno", type = Integer.class),
				@ColumnResult(name = "customerid", type = String.class)

		}) })

//@NamedNativeQuery(name = "SubscriberAccounts.getSmartcardListBySubId", query = "SELECT A.cas_name as casname,SA.status,SA.sub_id as subid,  CASE WHEN SA.status = 0 THEN 'New' WHEN SA.status = 1 THEN 'Active' WHEN SA.status = 2 AND SA.isblock_box THEN 'Blocked' ELSE 'Deactive' END AS statusdisplay,SA.isblock_box AS isblockbox,IF(SA.smartcard IS NULL, 0, SA.smartcard) AS smartcard,IF(SA.boxid IS NULL, 0, SA.boxid) AS boxid,pm.product_name AS packagename,sp.expiry_date AS expirydate,IF(sp.expiry_date > NOW(), 'Not Expired', 'Expired') AS boxstatus,0 as cardbalance FROM subscriber_accounts AS SA JOIN cas_master AS A ON A.id = SA.castype JOIN smartcard_package sp ON sp.smartcard = SA.smartcard JOIN package_master pm ON pm.id = sp.package_id WHERE SA.sub_id = :subid", resultSetMapping = "Mapping.GetSmartcardList")
@NamedNativeQuery(name = "SubscriberAccounts.getSmartcardListForNewSubBySubId", query = "SELECT CA.cas_name as casname,coalesce(SA.status,0) as status,SA.sub_id as subid,  CASE WHEN SA.status = 0 THEN 'New' WHEN SA.status = 1 THEN 'Active' WHEN SA.status = 2 AND SA.isblock_box THEN 'Blocked' ELSE 'Deactive' END AS statusdisplay,SA.isblock_box AS isblockbox,IF(SA.smartcard IS NULL, '', SA.smartcard) AS smartcard,IF(SA.boxid IS NULL, '', SA.boxid) AS boxid,SA.castype from subscriber_accounts as SA join cas_master as CA on SA.castype=CA.id where SA.sub_id=:subid", resultSetMapping = "Mapping.GetSmartcardList")
@SqlResultSetMapping(name = "Mapping.GetSmartcardList", classes = {
		@ConstructorResult(targetClass = SmartcardDTO.class, columns = {
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "status", type = Integer.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "isblockbox", type = Boolean.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class)
//				@ColumnResult(name = "packagename", type = String.class),
//				@ColumnResult(name = "expirydate", type = String.class),
//				@ColumnResult(name = "boxstatus", type = String.class),
//				@ColumnResult(name = "cardbalance", type = Double.class)

		}) })

@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForAll", query = "SELECT sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,COALESCE(sm.casform_id, '--') as casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id left JOIN smartcard_allocation AS sal ON  sa.boxid=sal.box_id JOIN cas_master AS ca ON ca.id = sal.castype WHERE  sa.isactive = TRUE AND ca.isactive=true and (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR COALESCE(sm.casform_id, '') LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
//@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForAllOperator", query = "SELECT sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,COALESCE(sm.casform_id, '--') as casformid FROM subscriber_accounts AS sa left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id left JOIN smartcard_allocation AS sal ON  sa.boxid=sal.box_id JOIN cas_master AS ca ON ca.id = sal.castype WHERE  sa.isactive = TRUE AND ca.isactive=true and sm.operator_id=:operatorid and (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR COALESCE(sm.casform_id, '') LIKE :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForAllOperatorDis", query = "SELECT sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,COALESCE(sm.casform_id, '--') as casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id left JOIN smartcard_allocation AS sal ON  sa.boxid=sal.box_id JOIN cas_master AS ca ON ca.id = sal.castype WHERE  sa.isactive = TRUE  and find_in_set(sm.operator_id,:operatorid) and (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR COALESCE(sm.casform_id, '') LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForReception", query = "SELECT sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,COALESCE(sm.casform_id, '--') as casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id left JOIN smartcard_allocation AS sal ON sa.boxid=sal.box_id left JOIN cas_master AS ca ON ca.id = sal.castype WHERE sa.isactive = TRUE AND (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR COALESCE(sm.casform_id, '') LIKE :searchname or sm.hybrid_id like :searchname) union SELECT sa.id AS id, sa.sub_id AS subid, sa.smartcard AS smartcard, sa.boxid AS boxid, sm.customer_name AS cusname, sm.mobile_no AS mobile, sm.casform_id AS casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.boxid = sal.box_id JOIN cas_master AS ca ON ca.id = sal.castype left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE sa.isactive = true  AND (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForAll1", query = "SELECT  sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,sm.casform_id AS casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard left JOIN cas_master AS ca ON ca.id = sal.castype left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE  sa.isactive = true and ca.isactive = true  AND ( sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
//@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForOperator", query = " SELECT  sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,sm.casform_id AS casformid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard left JOIN cas_master AS ca ON ca.id = sal.castype left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE  sa.isactive = true and ca.isactive = true and sm.operator_id=:operatorid AND ( sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForOperatorDis", query = "SELECT  sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,sm.casform_id AS casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard left JOIN cas_master AS ca ON ca.id = sal.castype left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE  sa.isactive = true  and find_in_set(sm.operator_id,:operatorid) AND ( sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
//@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForReception1", query = "SELECT sa.id AS id, sa.sub_id AS subid, sa.smartcard AS smartcard, sa.boxid AS boxid,sm.customer_name AS cusname, sm.mobile_no AS mobile, sm.casform_id AS casformid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sal.smartcard = sa.smartcard left JOIN cas_master AS ca ON ca.id = sal.castype  left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE sa.isactive = true AND (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname) UNION SELECT sa.id AS id, sa.sub_id AS subid, sa.smartcard AS smartcard, sa.boxid AS boxid, sm.customer_name AS cusname, sm.mobile_no AS mobile, sm.casform_id AS casformid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard left JOIN cas_master AS ca ON ca.id = sal.castype left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE sa.isactive = true and ca.id = 8  AND (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForReception1", query = "SELECT  sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,sm.casform_id AS casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard  left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE  sa.isactive = true  AND ( sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname Or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForSublco", query = "SELECT  sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,sm.casform_id AS casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard left JOIN cas_master AS ca ON ca.id = sal.castype left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id join area_mst am on am.id=sm.area_id WHERE  sa.isactive = true  and sm.area_id in :areaid and sm.operator_id=:operatorid  AND ( sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForAllSublco", query = "SELECT sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,COALESCE(sm.casform_id, '--') as casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id left JOIN smartcard_allocation AS sal ON  sa.boxid=sal.box_id JOIN cas_master AS ca ON ca.id = sal.castype WHERE  sa.isactive = TRUE  and  sm.area_id in :areaid and sm.operator_id=:operatorid and (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR COALESCE(sm.casform_id, '') LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForSubscriber", query = "SELECT  sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,sm.casform_id AS casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard left JOIN cas_master AS ca ON ca.id = sal.castype left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id join area_mst am on am.id=sm.area_id WHERE  sa.isactive = true  and sm.operator_id=:operatorid and sm.id=:subid  AND ( sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR sm.casform_id LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@NamedNativeQuery(name = "SubscriberAccounts.getSearchDetailsForAllSubscriber", query = "SELECT sa.id AS id,sa.sub_id AS subid,sa.smartcard AS smartcard,sa.boxid AS boxid,sm.customer_name AS cusname,sm.mobile_no AS mobile,COALESCE(sm.casform_id, '--') as casformid,sm.hybrid_id as hybridid FROM subscriber_accounts AS sa left JOIN subscriber_mst AS sm ON sm.id = sa.sub_id left JOIN smartcard_allocation AS sal ON  sa.boxid=sal.box_id JOIN cas_master AS ca ON ca.id = sal.castype WHERE  sa.isactive = TRUE and  sm.id=:subid and sm.operator_id=:operatorid and (sa.smartcard LIKE :searchname OR sa.boxid LIKE :searchname OR sm.mobile_no LIKE :searchname OR sm.customer_name LIKE :searchname OR COALESCE(sm.casform_id, '') LIKE :searchname or sm.hybrid_id like :searchname) LIMIT 25", resultSetMapping = "Mapping.GetsearchDetails")
@SqlResultSetMapping(name = "Mapping.GetsearchDetails", classes = {
		@ConstructorResult(targetClass = SubscriberAccountsDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class), @ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "cusname", type = String.class),
				@ColumnResult(name = "mobile", type = String.class),
				@ColumnResult(name = "casformid", type = String.class),
				@ColumnResult(name="hybridid",type = Long.class)

		}) })

@NamedNativeQuery(name = "SubscriberAccounts.getDummyAreaBySmartcard", query = "SELECT CASE WHEN dummy_area = 0 THEN 0 ELSE dummy_area END AS dummyarea, CASE WHEN customer_no = 0 THEN 0 ELSE customer_no END AS customerno, CASE WHEN dummy_area = 0 AND customer_no = 0 THEN FALSE ELSE TRUE END AS iscollected FROM subscriber_accounts WHERE smartcard = :smartcard", resultSetMapping = "Mapping.GetDummydetails")
@SqlResultSetMapping(name = "Mapping.GetDummydetails", classes = {
		@ConstructorResult(targetClass = SubscriberAccounts.class, columns = {
				@ColumnResult(name = "dummyarea", type = Integer.class),
				@ColumnResult(name = "customerno", type = Integer.class),
				@ColumnResult(name = "iscollected", type = Boolean.class),

		}) })
@NamedNativeQuery(name = "SubscriberAccounts.getSubaccountsDetailsBySubid", query = "select id,smartcard,boxid from subscriber_accounts where isblock_box=false and sub_id =:subid", resultSetMapping = "Mapping.getsmartcardList")
@SqlResultSetMapping(name = "Mapping.getsmartcardList", classes = {
		@ConstructorResult(targetClass = SubscriberAccounts.class, columns = {
				@ColumnResult(name = "id", type = Long.class), @ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),

		}) })

@NamedNativeQuery(name = "SubscriberAccounts.getSmartListBySubid", query = "SELECT IF(SA.smartcard IS NULL, '', SA.smartcard) as smartcard,IF(SA.boxid IS NULL, '', SA.boxid) as boxid from subscriber_accounts as SA  where SA.sub_id=:subid", resultSetMapping = "Mapping.GetSmartBoxList")
@SqlResultSetMapping(name = "Mapping.GetSmartBoxList", classes = {
		@ConstructorResult(targetClass = SmartDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				
		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "subscriber_accounts")
public class SubscriberAccounts {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String customerid;
	@Column(name = "smartcard", unique = true)
	private String smartcard;
	private String boxid;
	private Integer status = 0;
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "activation_date")
	private String activationdate;
	@Column(name = "deactivation_date")
	private String deactivationdate;
	@Column(name = "reactivation_date")
	private String reactivationdate;

	private Boolean isactive = true;

	private Integer castype = 0;

	@Column(name = "sub_id")
	private Integer subid = 0;

	@Column(name = "isblock_box")
	private Boolean isblockbox = false;

	private String pin;

	@Column(name = "updated_date")
	private String updateddate;

	@Column(name = "is_recuring")
	private Boolean isrecurring = false;

	@Column(name = "last_recharge_date")
	private String lastrechargedate;

	@Column(name = "card_balance")
	private double cardbalance = 0.00;

	@Column(name = "expiry_date")
	private String expirydate;

	@Column(name = "day_per_view")
	private BigDecimal dayperview = BigDecimal.ZERO;

	@Lob
	@Column(name = "current_product_list")
	private String currentproductList;

	@Column(name = "last_recharge_amount")
	private double lastrechargeamount = 0.00;

	@Column(name = "suspend_date")
	private String suspenddate;

	@Column(name = "resume_date")
	private String resumedate;

	@Column(name = "suspend_status")
	private Boolean suspendstatus = false;

	@Column(name = "bill_balance")
	private BigDecimal billbalance = BigDecimal.ZERO;

	@Column(name = "pre_plan")
	private Integer preplan = 0;

	@Column(name = "triggered_date")
	private String triggereddate;

	@Column(name = "customer_no")
	private Integer customerno = 0;

	@Column(name = "dummy_area")
	private Integer dummyarea = 0;

	@Transient
	private String statusdisplay;
	@Transient
	private int boxstate;
	@Transient
	private int suspendstate;
	@Transient
	private boolean pvrstatus;
	@Transient
	private boolean iscollected;
	
	
	private String androidid;


	public SubscriberAccounts(String smartcard, String customerid, String boxid, Integer castype, Integer subid,
			String pin, Boolean isblockbox, String createddate, BigDecimal dayperview, boolean isactive, int status,
			int customerno, boolean suspendstatus, boolean isrecurring, int dummyarea, String triggereddate) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.castype = castype;
		this.subid = subid;
		this.isblockbox = isblockbox;
		this.pin = pin;
		this.customerid = customerid;
		this.createddate = createddate;
		this.dayperview = dayperview;
		this.isactive = isactive;
		this.status = status;
		this.customerno = customerno;
		this.suspendstatus = suspendstatus;
		this.isrecurring = isrecurring;
		this.dummyarea = dummyarea;
		this.triggereddate = triggereddate;
	}

	public SubscriberAccounts(Long id, String customerid, String smartcard, String boxid, Integer status,
			String statusdisplay, String createddate, String activationdate, String deactivationdate,
			String reactivationdate, Boolean isactive, Integer subid, Integer castype, Boolean isblockbox, String pin,
			int boxstate, Boolean suspendstatus, int suspendstate, String updateddate, BigDecimal billbalance,String androidid) {
		super();
		this.id = id;
		this.customerid = customerid;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.status = status;
		this.createddate = createddate;
		this.activationdate = activationdate;
		this.deactivationdate = deactivationdate;
		this.reactivationdate = reactivationdate;
		this.isactive = isactive;
		this.castype = castype;
		this.subid = subid;
		this.isblockbox = isblockbox;
		this.pin = pin;
		this.updateddate = updateddate;
		this.suspendstatus = suspendstatus;
		this.statusdisplay = statusdisplay;
		this.boxstate = boxstate;
		this.suspendstate = suspendstate;
		this.billbalance=billbalance;
		this.androidid=androidid;
	}

	public SubscriberAccounts(Integer dummyarea, Integer customerno, boolean iscollected) {
		super();
		this.customerno = customerno;
		this.dummyarea = dummyarea;
		this.iscollected = iscollected;
	}

	public SubscriberAccounts(Long id, String smartcard, String boxid) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
	}

}
